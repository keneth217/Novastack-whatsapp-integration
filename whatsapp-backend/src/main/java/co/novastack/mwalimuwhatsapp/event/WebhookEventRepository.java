package co.novastack.mwalimuwhatsapp.event;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface WebhookEventRepository extends JpaRepository<WebhookEvent, Long> {
    boolean existsByPayloadHash(String payloadHash);
    List<WebhookEvent> findTop100ByProcessingStatusOrderByReceivedAtAsc(String status);
}
