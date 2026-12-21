package co.novastack.mwalimuwhatsapp.event;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.HexFormat;

@Service
public class WebhookEventService {
    private final WebhookEventRepository repository;

    public WebhookEventService(WebhookEventRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public WebhookEvent saveIfNew(byte[] rawBody) {
        try {
            String hash = HexFormat.of().formatHex(
                MessageDigest.getInstance("SHA-256").digest(rawBody));
            if (repository.existsByPayloadHash(hash)) return null;
            return repository.saveAndFlush(
                new WebhookEvent(hash, new String(rawBody, StandardCharsets.UTF_8)));
        } catch (DataIntegrityViolationException duplicate) {
            return null;
        } catch (Exception ex) {
            throw new IllegalStateException("Could not persist webhook event", ex);
        }
    }
}
