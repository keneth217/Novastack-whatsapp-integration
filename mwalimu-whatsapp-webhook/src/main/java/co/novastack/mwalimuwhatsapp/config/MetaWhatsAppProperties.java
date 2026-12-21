package co.novastack.mwalimuwhatsapp.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "meta.whatsapp")
public record MetaWhatsAppProperties(String verifyToken, String appSecret) {
    public MetaWhatsAppProperties {
        if (verifyToken == null || verifyToken.isBlank()) {
            throw new IllegalArgumentException("META_WHATSAPP_VERIFY_TOKEN is required");
        }
        if (appSecret == null || appSecret.isBlank()) {
            throw new IllegalArgumentException("META_APP_SECRET is required");
        }
    }
}
