package co.novastack.mwalimuwhatsapp.webhook;

import co.novastack.mwalimuwhatsapp.config.MetaWhatsAppProperties;
import co.novastack.mwalimuwhatsapp.event.WebhookEvent;
import co.novastack.mwalimuwhatsapp.event.WebhookEventService;
import co.novastack.mwalimuwhatsapp.processing.WebhookProcessingService;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.MessageDigest;
import java.nio.charset.StandardCharsets;

@RestController
@RequestMapping("/api/webhooks/whatsapp/meta")
public class MetaWebhookController {
    private final MetaWhatsAppProperties properties;
    private final MetaSignatureVerifier signatureVerifier;
    private final WebhookEventService eventService;
    private final WebhookProcessingService processingService;
    private final ObjectMapper objectMapper;

    public MetaWebhookController(MetaWhatsAppProperties properties,
                                 MetaSignatureVerifier signatureVerifier,
                                 WebhookEventService eventService,
                                 WebhookProcessingService processingService,
                                 ObjectMapper objectMapper) {
        this.properties = properties;
        this.signatureVerifier = signatureVerifier;
        this.eventService = eventService;
        this.processingService = processingService;
        this.objectMapper = objectMapper;
    }

    @GetMapping(produces = MediaType.TEXT_PLAIN_VALUE)
    public ResponseEntity<String> verify(
        @RequestParam(name = "hub.mode", required = false) String mode,
        @RequestParam(name = "hub.verify_token", required = false) String token,
        @RequestParam(name = "hub.challenge", required = false) String challenge) {

        if (!"subscribe".equals(mode) || token == null || challenge == null ||
            !constantTimeEquals(properties.verifyToken(), token)) {
            return ResponseEntity.status(403).body("Webhook verification failed");
        }
        return ResponseEntity.ok(challenge);
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> receive(
        @RequestHeader(value = "X-Hub-Signature-256", required = false) String signature,
        @RequestBody byte[] rawBody) {

        if (!signatureVerifier.isValid(rawBody, signature)) {
            return ResponseEntity.status(401).body("Invalid Meta signature");
        }
        try {
            JsonNode payload = objectMapper.readTree(rawBody);
            if (!"whatsapp_business_account".equals(payload.path("object").asText())) {
                return ResponseEntity.badRequest().body("Unsupported webhook object");
            }
            WebhookEvent event = eventService.saveIfNew(rawBody);
            if (event != null) processingService.process(event.getId());
            return ResponseEntity.ok("EVENT_RECEIVED");
        } catch (Exception ex) {
            // Do not acknowledge an event that could not be durably stored.
            return ResponseEntity.internalServerError().body("Webhook could not be stored");
        }
    }

    private boolean constantTimeEquals(String a, String b) {
        return MessageDigest.isEqual(a.getBytes(StandardCharsets.UTF_8),
                                     b.getBytes(StandardCharsets.UTF_8));
    }
}
