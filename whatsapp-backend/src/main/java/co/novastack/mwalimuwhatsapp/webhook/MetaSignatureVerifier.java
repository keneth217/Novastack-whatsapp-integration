package co.novastack.mwalimuwhatsapp.webhook;

import co.novastack.mwalimuwhatsapp.config.MetaWhatsAppProperties;
import org.springframework.stereotype.Component;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.HexFormat;

@Component
public class MetaSignatureVerifier {
    private final MetaWhatsAppProperties properties;

    public MetaSignatureVerifier(MetaWhatsAppProperties properties) {
        this.properties = properties;
    }

    public boolean isValid(byte[] rawBody, String suppliedSignature) {
        if (suppliedSignature == null || !suppliedSignature.matches("sha256=[0-9a-fA-F]{64}")) {
            return false;
        }
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(
                properties.appSecret().getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
            String expected = "sha256=" + HexFormat.of().formatHex(mac.doFinal(rawBody));
            return MessageDigest.isEqual(
                expected.getBytes(StandardCharsets.US_ASCII),
                suppliedSignature.toLowerCase().getBytes(StandardCharsets.US_ASCII));
        } catch (Exception ex) {
            return false;
        }
    }
}
