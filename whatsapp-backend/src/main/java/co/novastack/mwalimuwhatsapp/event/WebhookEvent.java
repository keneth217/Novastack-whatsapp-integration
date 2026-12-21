package co.novastack.mwalimuwhatsapp.event;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "whatsapp_webhook_events",
       indexes = {@Index(name = "idx_wa_event_status_received", columnList = "processing_status,received_at")})
public class WebhookEvent {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "payload_hash", nullable = false, unique = true, length = 64)
    private String payloadHash;

    @Lob @Column(nullable = false, columnDefinition = "LONGTEXT")
    private String payload;

    @Column(name = "processing_status", nullable = false, length = 24)
    private String processingStatus = "RECEIVED";

    @Column(name = "attempt_count", nullable = false)
    private int attemptCount = 0;

    @Column(name = "last_error", length = 1000)
    private String lastError;

    @Column(name = "received_at", nullable = false)
    private Instant receivedAt = Instant.now();

    @Column(name = "processed_at")
    private Instant processedAt;

    protected WebhookEvent() {}

    public WebhookEvent(String payloadHash, String payload) {
        this.payloadHash = payloadHash;
        this.payload = payload;
    }

    public Long getId() { return id; }
    public String getPayloadHash() { return payloadHash; }
    public String getPayload() { return payload; }
    public String getProcessingStatus() { return processingStatus; }
    public int getAttemptCount() { return attemptCount; }
    public void markProcessed() {
        this.processingStatus = "PROCESSED";
        this.processedAt = Instant.now();
        this.lastError = null;
    }
    public void markFailed(String error) {
        this.processingStatus = "FAILED";
        this.attemptCount++;
        this.lastError = error == null ? "Unknown processing error" : error.substring(0, Math.min(1000, error.length()));
    }
    public void markProcessing() { this.processingStatus = "PROCESSING"; }
}
