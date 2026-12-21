CREATE TABLE whatsapp_webhook_events (
    id BIGINT NOT NULL AUTO_INCREMENT,
    payload_hash CHAR(64) NOT NULL,
    payload LONGTEXT NOT NULL,
    processing_status VARCHAR(24) NOT NULL DEFAULT 'RECEIVED',
    attempt_count INT NOT NULL DEFAULT 0,
    last_error VARCHAR(1000) NULL,
    received_at TIMESTAMP(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
    processed_at TIMESTAMP(6) NULL,
    PRIMARY KEY (id),
    UNIQUE KEY uk_wa_webhook_payload_hash (payload_hash),
    KEY idx_wa_webhook_status_received (processing_status, received_at)
);
