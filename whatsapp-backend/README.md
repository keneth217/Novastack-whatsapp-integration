# Mwalimu Scheme WhatsApp Webhook

Spring Boot 3 / Java 21 starter for the Meta WhatsApp Cloud API webhook at:

`https://whatsapp.novastack.co.ke/api/webhooks/whatsapp/meta`

## Included

- Meta GET webhook verification (`hub.mode`, `hub.verify_token`, `hub.challenge`)
- POST HMAC-SHA256 validation using the Meta App Secret and `X-Hub-Signature-256`
- MySQL persistence before HTTP acknowledgement
- Flyway schema migration
- Duplicate raw-payload delivery suppression
- DB-backed polling/retry processing
- Incoming message and delivery-status event parsing hooks
- Spring Security webhook access rules
- Nginx and systemd deployment examples
- Health endpoint at `/actuator/health`

## Important scope

This is a runnable webhook service starter, not a complete multi-school messaging SaaS. It receives and stores webhook events. The `TODO` locations in `WebhookProcessingService` must be implemented to persist message content, resolve each `phone_number_id` to a school tenant, update outbound message records, and trigger inbox/automation workflows. Add an outbound Cloud API client, token vault/encryption, Embedded Signup, tenant authorization, approved-template management, media handling, and operational monitoring before offering the platform to schools.

The current event deduplication is by SHA-256 of the complete raw webhook payload. For production multi-tenant processing, also add message-level idempotency using Meta message IDs and status-event keys. Review retention and encryption requirements before storing message bodies.

## Requirements

- JDK 21
- Maven 3.9+
- MySQL 8+
- Public DNS and valid HTTPS certificate for `whatsapp.novastack.co.ke`

## Configure

Copy `.env.example` to a secure environment file. Do not commit secrets.

Generate the Meta verify token:

```bash
openssl rand -hex 32
```

Set:
- `META_WHATSAPP_VERIFY_TOKEN`: generated value, entered identically in Meta Webhooks configuration
- `META_APP_SECRET`: App Secret from Meta Developers > App Settings > Basic
- `DB_URL`, `DB_USERNAME`, `DB_PASSWORD`: MySQL connection details

The App Secret is not the WhatsApp access token. Never put either secret in source control.

Create the database and user (adapt passwords and grants to your environment):

```sql
CREATE DATABASE mwalimu_whatsapp CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
CREATE USER 'mwalimu_whatsapp'@'localhost' IDENTIFIED BY 'REPLACE_WITH_STRONG_PASSWORD';
GRANT SELECT, INSERT, UPDATE, DELETE, CREATE, ALTER, INDEX, REFERENCES
ON mwalimu_whatsapp.* TO 'mwalimu_whatsapp'@'localhost';
FLUSH PRIVILEGES;
```

## Build and run

```bash
mvn clean test
mvn clean package
```

Run locally:

```bash
export $(grep -v '^#' .env | xargs)
java -jar target/mwalimu-whatsapp-webhook-1.0.0.jar
```

For a real deployment, use a systemd environment file with restrictive permissions rather than shell-exporting secrets.

## Test GET verification

```bash
curl -i -G 'https://whatsapp.novastack.co.ke/api/webhooks/whatsapp/meta' \
  --data-urlencode 'hub.mode=subscribe' \
  --data-urlencode 'hub.verify_token=YOUR_VERIFY_TOKEN' \
  --data-urlencode 'hub.challenge=123456789'
```

Expected response: HTTP 200 with plain text `123456789`.

## Meta configuration

In the Meta Developer App:
- Callback URL: `https://whatsapp.novastack.co.ke/api/webhooks/whatsapp/meta`
- Verify token: exactly the value of `META_WHATSAPP_VERIFY_TOKEN`
- Subscribe to the `messages` webhook field.

Meta POSTs must carry a valid `X-Hub-Signature-256` header. Do not disable signature validation in production.

## Nginx and systemd

Review and adapt:
- `deploy/nginx-whatsapp.conf`
- `deploy/whatsapp-webhook.service`

The systemd example expects:
- Linux user/group `whatsapp`
- JAR at `/opt/mwalimu-whatsapp/mwalimu-whatsapp-webhook-1.0.0.jar`
- Environment file `/etc/mwalimu-whatsapp.env`

Example deployment commands (review paths and service name first):

```bash
sudo install -d -o whatsapp -g whatsapp /opt/mwalimu-whatsapp
sudo install -m 0640 target/mwalimu-whatsapp-webhook-1.0.0.jar /opt/mwalimu-whatsapp/
sudo install -m 0644 deploy/whatsapp-webhook.service /etc/systemd/system/
sudo systemctl daemon-reload
sudo systemctl enable --now whatsapp-webhook
sudo systemctl status whatsapp-webhook
```

Do not overwrite an existing Nginx site blindly. Merge the location/proxy settings into the correct virtual host, then run:

```bash
sudo nginx -t
sudo systemctl reload nginx
```

## Production hardening still required

1. Implement tenant mapping by WABA ID and `phone_number_id`.
2. Store message-level idempotency keys and status transitions.
3. Encrypt access tokens at rest; use a secrets manager or protected KMS-backed key.
4. Add outbound Cloud API client with timeouts, retries, rate limits and template validation.
5. Add bounded processing concurrency and dead-letter/admin replay controls.
6. Add privacy-aware retention, access controls, audit logs and data deletion workflows.
7. Add monitoring, alerting, backups and load/security tests.
8. Publish the Meta app and complete required Tech Provider/App Review/permissions before production customer traffic.

## API behavior

- `GET /api/webhooks/whatsapp/meta`: verifies Meta subscription.
- `POST /api/webhooks/whatsapp/meta`: validates signature, stores the payload, then acknowledges with `EVENT_RECEIVED`.
- `GET /actuator/health`: health check.

Unauthenticated access is limited to the webhook GET/POST and health endpoint. Other paths are denied by Spring Security.
