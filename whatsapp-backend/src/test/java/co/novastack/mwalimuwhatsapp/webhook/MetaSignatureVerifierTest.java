package co.novastack.mwalimuwhatsapp.webhook;

import co.novastack.mwalimuwhatsapp.config.MetaWhatsAppProperties;
import org.junit.jupiter.api.Test;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.HexFormat;
import static org.junit.jupiter.api.Assertions.*;

class MetaSignatureVerifierTest {
    @Test
    void acceptsValidSignatureAndRejectsInvalidSignature() throws Exception {
        String secret = "test-secret";
        byte[] body = "{\"object\":\"whatsapp_business_account\"}".getBytes(StandardCharsets.UTF_8);
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
        String signature = "sha256=" + HexFormat.of().formatHex(mac.doFinal(body));

        MetaSignatureVerifier verifier = new MetaSignatureVerifier(
            new MetaWhatsAppProperties("verify-token", secret));

        assertTrue(verifier.isValid(body, signature));
        assertFalse(verifier.isValid(body, "sha256=" + "0".repeat(64)));
        assertFalse(verifier.isValid(body, null));
    }
}
