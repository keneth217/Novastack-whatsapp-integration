package co.novastack.mwalimuwhatsapp.processing;

import co.novastack.mwalimuwhatsapp.event.WebhookEvent;
import co.novastack.mwalimuwhatsapp.event.WebhookEventRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class WebhookProcessingService {
    private static final Logger log = LoggerFactory.getLogger(WebhookProcessingService.class);
    private final WebhookEventRepository repository;
    private final ObjectMapper mapper;

    public WebhookProcessingService(WebhookEventRepository repository, ObjectMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    // Durable DB-backed polling means a restart does not lose accepted events.
    @Scheduled(fixedDelayString = "${app.webhook.poll-delay-ms:2000}")
    public void poll() {
        for (WebhookEvent event : repository.findTop100ByProcessingStatusOrderByReceivedAtAsc("RECEIVED")) {
            process(event.getId());
        }
        for (WebhookEvent event : repository.findTop100ByProcessingStatusOrderByReceivedAtAsc("FAILED")) {
            if (event.getAttemptCount() < 5) process(event.getId());
        }
    }

    @Transactional
    public void process(Long id) {
        WebhookEvent event = repository.findById(id).orElse(null);
        if (event == null || "PROCESSED".equals(event.getProcessingStatus()) ||
            "PROCESSING".equals(event.getProcessingStatus())) return;

        try {
            event.markProcessing();
            JsonNode payload = mapper.readTree(event.getPayload());
            JsonNode entries = payload.path("entry");
            for (JsonNode entry : entries) {
                String wabaId = entry.path("id").asText(null);
                for (JsonNode change : entry.path("changes")) {
                    JsonNode value = change.path("value");
                    String phoneNumberId = value.path("metadata").path("phone_number_id").asText(null);

                    for (JsonNode message : value.path("messages")) {
                        String messageId = message.path("id").asText(null);
                        String from = message.path("from").asText(null);
                        String type = message.path("type").asText(null);
                        // TODO: persist inbound message and route using phoneNumberId/WABA ID.
                        // Do not send automatic replies here until consent and policy rules are implemented.
                        log.info("WhatsApp inbound event received: wabaIdPresent={}, phoneNumberIdPresent={}, messageIdPresent={}, type={}",
                            wabaId != null, phoneNumberId != null, messageId != null, type);
                    }
                    for (JsonNode status : value.path("statuses")) {
                        String messageId = status.path("id").asText(null);
                        String state = status.path("status").asText(null);
                        // TODO: update outbound message record by messageId.
                        log.info("WhatsApp status event received: messageIdPresent={}, status={}",
                            messageId != null, state);
                    }
                }
            }
            event.markProcessed();
        } catch (Exception ex) {
            event.markFailed(ex.getClass().getSimpleName() + ": " + ex.getMessage());
            log.error("WhatsApp webhook event {} processing failed", id, ex);
        }
    }
}
