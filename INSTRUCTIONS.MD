# NOVASTACK WHATSAPP– MASTER PROJECT DEVELOPMENT SPECIFICATION

## Project identity

Project: NOVASTACK WHATSAPP  
Organization: NovaStack  
Product: Multi-tenant WhatsApp Business Automation and API SaaS  
Backend: Spring Boot 3, Java 21  
Frontend: Vue 3, TypeScript, Tailwind CSS  
Database: MySQL 8  
Migration: Flyway  
Queue: Redis Streams  
Payments: Safaricom M-PESA Daraja

## Architecture

Build a modular monolith with independently deployable background workers. Implement strict tenant isolation using tenant\_id and centralized authorization.

## Core modules

1. Identity and authenticationp
2. Multi-tenant organizations
3. User roles and permissions
4. WhatsApp connection management
5. Meta Cloud API adapter
6. Isolated QR connection adapter
7. Messaging engine
8. Incoming and outgoing webhooks
9. Shared inbox and team management
10. Contact management
11. Automation workflow engine
12. Campaign management
13. Developer REST API
14. API key management
15. Subscription and billing
16. M-PESA integration
17. Analytics and reporting
18. Platform administration
19. Audit logging

## Development rules

- Use layered Spring Boot architecture.
- Use DTOs and request validation.
- Use Flyway for all database migrations.
- Use tenant-aware repositories and authorization.
- Never expose provider credentials.
- Encrypt sensitive credentials at rest.
- Implement idempotency for messages and payments.
- Process messaging and webhooks asynchronously.
- Implement retry and dead-letter handling.
- Document APIs using OpenAPI.
- Use typed Vue services and Pinia stores.
- Maintain automated backend and frontend tests.
- Do not hardcode tenant IDs, phone numbers, API credentials or subscription prices.
- Use environment-based configuration.
- Implement structured logging and monitoring.

## Initial milestone

Develop authentication, organization management, multi-tenancy, user roles, database migrations, customer dashboard and super admin dashboard.

## Completion criteria

A customer can register, log in, create an organization, invite users, switch authorized workspaces and manage their organization independently. The platform administrator can view and manage all organizations.

Do not start all modules simultaneously. Complete each milestone, run tests, verify tenant isolation and obtain approval before proceeding to the next milestone.
# NOVAWA – COMPLETE MASTER SOFTWARE DEVELOPMENT PROMPT

## 1. PROJECT IDENTITY

Project Name: NovaWA  
Company: NovaStack  
Product Type: Multi-Tenant WhatsApp Business Automation, Messaging API and SaaS Platform  
Target Market: Kenya, Africa and International Markets  
Architecture: Multi-Tenant Modular Monolith with Independently Deployable Workers

### Technology Stack

Backend:
- Java 21
- Spring Boot 3.x
- Spring Security
- Spring Data JPA
- Hibernate
- Maven
- JWT authentication
- Bean Validation
- Spring WebSocket
- Spring Actuator

Frontend:
- Vue 3
- TypeScript
- Vite
- Tailwind CSS
- Pinia
- Vue Router
- Axios
- Reusable component architecture

Database and Infrastructure:
- MySQL 8
- Redis Streams
- Flyway
- Nginx
- Ubuntu Linux
- Systemd
- Cloudflare DNS
- HTTPS/SSL

Integrations:
- Official Meta WhatsApp Cloud API
- Meta Embedded Signup
- Isolated QR-based WhatsApp provider adapter
- Safaricom M-PESA Daraja
- External REST APIs
- Customer-configured webhooks

Documentation:
- OpenAPI 3
- Swagger UI
- Developer API documentation

Testing:
- JUnit 5
- Mockito
- Spring Boot Test
- Testcontainers
- Vitest
- Vue Test Utils
- Playwright

---

# 2. PRODUCT VISION

Build NovaWA as a commercial-grade WhatsApp Business SaaS platform that allows organizations, businesses, agencies and software developers to connect WhatsApp accounts, send and receive messages, manage conversations, automate customer communication and integrate WhatsApp into their own applications.

NovaWA must operate as an independent product under NovaStack.

The platform must support:

1. Multiple organizations.
2. Multiple users per organization.
3. Multiple WhatsApp connections per organization.
4. Official Meta Cloud API connections.
5. A separate QR-based provider adapter.
6. Shared team inbox.
7. Contact management.
8. Bulk messaging campaigns.
9. Scheduled messaging.
10. Visual automation workflows.
11. Public REST API.
12. API key management.
13. Customer webhooks.
14. Subscription plans.
15. M-PESA subscription payments.
16. Usage-based quotas.
17. International customer support.
18. Platform administration.
19. Analytics and reporting.
20. White-label and agency capabilities.

Do not build a static demonstration. Implement working backend endpoints, database persistence, validation, authentication, provider integrations and frontend workflows.

Do not use mock data as a substitute for production functionality. Where external credentials or Meta approvals are unavailable, implement the integration, configuration, test doubles and documented setup process, and clearly indicate what remains to be enabled.

---

# 3. SYSTEM ARCHITECTURE

Implement a modular monolith using Spring Boot with independently runnable background worker processes.

The initial application must be straightforward to deploy and maintain on an Ubuntu VPS.

Separate the application into the following modules:

1. Identity and authentication
2. Tenant management
3. User management
4. Role and permission management
5. WhatsApp connection management
6. Meta Cloud API provider
7. QR provider adapter
8. Messaging engine
9. Webhook processing
10. Shared inbox
11. Contact management
12. Team management
13. Campaign management
14. Automation engine
15. Developer API
16. API key management
17. Subscription management
18. M-PESA integration
19. Usage and quota management
20. Analytics
21. Platform administration
22. Audit logging
23. Notification management

Use clear separation between controllers, services, repositories, entities, DTOs, integrations and configuration.

External provider integrations must be implemented behind interfaces so that adding another WhatsApp provider does not require rewriting the messaging engine.

---

# 4. MULTI-TENANT ARCHITECTURE

Implement shared-database, tenant-isolated architecture.

Every organization must have an independent workspace.

Core requirements:

- Every customer-owned entity must contain tenant_id.
- Resolve tenant identity from authenticated membership.
- Never trust a tenant ID supplied by a frontend request without authorization.
- Enforce tenant ownership in service and repository layers.
- Prevent cross-tenant access to messages, contacts, connections, invoices and API keys.
- Support multiple users per tenant.
- Support invitations.
- Support organization switching.
- Support multiple workspaces per user.
- Support tenant-level configuration.
- Support tenant-level usage and subscription restrictions.

Create a centralized TenantContext and tenant authorization service.

Implement automated tests proving that one tenant cannot access another tenant's records, even when guessing database IDs or changing request parameters.

---

# 5. AUTHENTICATION AND AUTHORIZATION

Implement:

- User registration.
- Login.
- Logout.
- JWT access tokens.
- Refresh tokens.
- Password reset.
- Email verification.
- Account activation.
- Account suspension.
- Session management.
- Optional multi-factor authentication.
- Login history.
- Password hashing using BCrypt or Argon2.
- Rate limiting for authentication endpoints.

Implement role-based access control.

Default roles:

SUPER_ADMIN
TENANT_OWNER
TENANT_ADMIN
MANAGER
SUPPORT_AGENT
DEVELOPER
BILLING_ADMIN
VIEWER

Allow organization administrators to assign granular permissions.

Prevent a tenant user from accessing platform administration.

---

# 6. WHATSAPP CONNECTION MANAGEMENT

Create a unified WhatsApp provider abstraction.

Implement:

WhatsAppProvider interface
- MetaCloudApiProvider
- QrSessionProvider

The messaging engine must interact with the interface rather than directly calling provider-specific code.

## 6.1 Meta Cloud API

Implement:

- Meta application configuration.
- Embedded Signup frontend integration.
- OAuth callback handling.
- Authorization code exchange.
- WABA identification.
- Phone number identification.
- Business account identification.
- Phone number registration where required.
- Webhook subscription.
- Token storage and encryption.
- Token expiry management.
- Connection health checks.
- Disconnection.
- Reconnection and recovery.
- Template retrieval and synchronization.
- Media upload and retrieval.
- Provider error handling.

Use the current Meta Graph API version configured through environment variables.

Support customer-owned WhatsApp Business Accounts.

Never request customers' Meta passwords.

Use the official Meta onboarding flow.

Document the Meta permissions, business verification, app review and Tech Provider onboarding requirements.

Do not claim that NovaWA has Meta approval until it is actually obtained.

## 6.2 QR CONNECTION ADAPTER

Implement an independent QR provider adapter.

Requirements:

- Generate QR pairing information.
- Display pairing status.
- Store session metadata securely.
- Detect connection status.
- Handle disconnections.
- Support session recovery where the provider permits it.
- Allow customer disconnection.
- Isolate session storage and worker processes.
- Provide provider health monitoring.

Do not mix QR connection status with official Meta connection status.

Do not represent unofficial QR sessions as official Meta Cloud API connections.

Keep this adapter disabled unless an approved and compliant provider implementation is configured.

---

# 7. MESSAGING ENGINE

Implement a central messaging engine.

Support:

- Text messages.
- Images.
- Documents.
- Audio.
- Video.
- Locations.
- Contacts.
- Interactive messages.
- Approved message templates.

All supported message types must be validated against the selected provider's capabilities.

Message lifecycle:

QUEUED
PROCESSING
ACCEPTED
SENT
DELIVERED
READ
FAILED
CANCELLED

Persist:

- Internal message ID.
- Tenant ID.
- Connection ID.
- Sender.
- Recipient.
- Message type.
- Message content.
- Media reference.
- Provider message ID.
- Provider response.
- Status.
- Failure reason.
- Created time.
- Sent time.
- Delivered time.
- Read time.

Implement:

- Redis Streams message queues.
- Background workers.
- Retry handling.
- Idempotency.
- Duplicate prevention.
- Rate limiting.
- Provider-specific error mapping.
- Per-tenant usage tracking.
- Message search.
- Pagination.
- Message history.

Use provider message IDs as unique identifiers within the provider/account scope.

Never mark a message delivered merely because a send request returned successfully.

---

# 8. SHARED TEAM INBOX

Build a fully functional shared inbox.

Interface requirements:

Three-column layout.

LEFT:
- All conversations.
- Unassigned.
- Assigned to me.
- Team conversations.
- Unread.
- Archived.
- Search.

CENTER:
- Customer conversation.
- Message history.
- Text composer.
- Media attachments.
- Message status indicators.
- Reply controls.

RIGHT:
- Customer profile.
- Contact details.
- Tags.
- Internal notes.
- Assigned agent.
- Conversation metadata.

Features:

- Real-time message updates.
- Agent assignment.
- Conversation reassignment.
- Team management.
- Internal notes.
- Contact tags.
- Search and filtering.
- Unread tracking.
- Archive and reopen.
- Conversation resolution.
- Agent availability.
- Typing indicators where supported.
- Attachment preview.
- Conversation history.

Use Spring WebSocket for real-time updates.

Ensure tenant and conversation permissions are enforced on every WebSocket subscription and message action.

---

# 9. CONTACT MANAGEMENT

Implement:

- Contact creation.
- Contact editing.
- Contact deletion subject to retention rules.
- Contact import from CSV.
- Contact export.
- Contact groups.
- Contact tags.
- Contact search.
- Contact deduplication.
- Custom contact fields.
- Communication preferences.
- Consent and opt-in records.
- Suppression and unsubscribe lists.
- Contact activity history.

Normalize telephone numbers using international numbering standards.

Never automatically assume that possessing a phone number constitutes permission to send marketing messages.

---

# 10. CAMPAIGN MANAGEMENT

Create a campaign management module.

Features:

- Create campaign.
- Campaign name.
- Select WhatsApp connection.
- Select audience.
- Import CSV contacts.
- Select approved template.
- Configure message variables.
- Preview message.
- Schedule campaign.
- Send campaign.
- Pause campaign.
- Resume campaign.
- Cancel campaign.
- Retry eligible failed recipients.
- Track delivery results.
- Export campaign report.

Campaign statuses:

DRAFT
SCHEDULED
QUEUED
RUNNING
PAUSED
COMPLETED
CANCELLED
FAILED

Implement recipient-level status tracking.

Enforce:

- Opt-in verification.
- Suppression lists.
- Meta template requirements.
- Applicable messaging windows.
- Provider rate limits.
- Subscription quotas.
- Duplicate recipient prevention.
- Per-tenant campaign limits.

Do not implement uncontrolled or unsolicited bulk messaging.

---

# 11. AUTOMATION WORKFLOW ENGINE

Build a visual automation builder.

Frontend must support drag-and-drop workflow nodes and connection edges.

Workflow components:

TRIGGERS:
- Incoming WhatsApp message.
- New conversation.
- Keyword received.
- Payment received.
- Scheduled trigger.
- External webhook.

CONDITIONS:
- Contains keyword.
- Contact tag.
- Contact field.
- Conversation status.
- Time and date.
- Custom business condition.

ACTIONS:
- Send text message.
- Send approved template.
- Assign agent.
- Add contact tag.
- Remove contact tag.
- Create internal note.
- Call external HTTP API.
- Delay execution.
- Update contact.
- End workflow.

Implement:

- Workflow creation.
- Workflow editing.
- Workflow validation.
- Workflow publishing.
- Workflow versioning.
- Workflow activation/deactivation.
- Execution history.
- Error logs.
- Retry policies.
- Loop prevention.
- Execution timeout.
- Idempotency.

Store workflow definitions as validated versioned JSON.

Execute workflows asynchronously.

Prevent recursive message-trigger loops and duplicate execution.

Provide a visual execution history showing the successful and failed nodes.

---

# 12. DEVELOPER API PLATFORM

Create a secure public REST API under:

/api/v1/

Required endpoints:

POST /messages/send
POST /messages/template
GET /messages
GET /messages/{id}

GET /contacts
POST /contacts
GET /contacts/{id}
PUT /contacts/{id}

GET /connections
GET /connections/{id}

GET /templates

POST /campaigns
GET /campaigns
GET /campaigns/{id}

GET /usage
GET /subscription

POST /webhooks
GET /webhooks
PUT /webhooks/{id}
DELETE /webhooks/{id}

Implement:

- API key generation.
- API key hashing.
- API key revocation.
- Scoped permissions.
- API request logging.
- Rate limiting.
- Idempotency keys.
- Request validation.
- Standard error responses.
- Pagination.
- OpenAPI documentation.

API authentication must resolve the associated tenant and enforce the associated permissions.

Never expose raw API keys again after their initial generation.

Provide a developer portal with:

- API key management.
- Documentation.
- Example requests.
- API testing.
- Request history.
- Webhook configuration.
- Webhook testing.
- Usage statistics.

---

# 13. WEBHOOK INFRASTRUCTURE

Implement two webhook directions.

INBOUND:
Receive events from Meta and configured QR providers.

OUTBOUND:
Send NovaWA events to customer applications.

Inbound endpoint:

POST /api/webhooks/whatsapp/meta
GET /api/webhooks/whatsapp/meta

Also implement provider-specific webhook routes where required.

Verify Meta webhook challenge and request signatures using the current Meta specification.

Persist webhook events before asynchronous processing.

Return appropriate HTTP responses quickly.

Prevent duplicate event processing.

Outbound event names:

message.queued
message.sent
message.delivered
message.read
message.failed
message.received
conversation.created
conversation.assigned
connection.connected
connection.disconnected
campaign.completed
payment.success
subscription.expired

Implement:

- HMAC webhook signatures.
- Retry policies.
- Exponential backoff.
- Delivery logs.
- HTTP response tracking.
- Dead-letter handling.
- Manual retry.
- Webhook secret rotation.

Protect customer-configured webhook URLs against SSRF and private-network access.

---

# 14. SUBSCRIPTION AND BILLING SYSTEM

Implement a complete SaaS subscription module.

Default plans:

STARTER
GROWTH
BUSINESS
ENTERPRISE

Plan features must be configurable from the admin dashboard.

Configurable limits:

- Number of connections.
- Number of team members.
- Monthly message allowance.
- Campaign limits.
- Automation limits.
- API request limits.
- Storage allowance.
- Webhook limits.

Support:

- Monthly subscriptions.
- Annual subscriptions.
- Trial periods.
- Subscription upgrades.
- Subscription downgrades.
- Renewals.
- Grace periods.
- Expiry.
- Suspension.
- Reactivation.
- Invoice generation.
- Payment history.
- Customer credit.
- Usage tracking.

Do not hardcode plan prices or quotas into business logic.

Support KES and other currencies.

Use integer minor units or a suitable decimal representation for financial values.

Maintain an auditable billing ledger.

---

# 15. M-PESA DARAJA INTEGRATION

Implement Safaricom Daraja.

Components:

MpesaAccessTokenService
MpesaStkPushService
MpesaCallbackService
MpesaC2BService
MpesaReconciliationService

Endpoints:

POST /api/billing/mpesa/stk/initiate
POST /api/webhooks/mpesa/stk
POST /api/webhooks/mpesa/c2b/validation
POST /api/webhooks/mpesa/c2b/confirmation

Features:

- OAuth access token.
- STK Push.
- STK callback.
- C2B registration.
- C2B validation.
- C2B confirmation.
- Transaction reconciliation.
- Receipt verification.
- Payment allocation.
- Invoice settlement.
- Customer credit.
- Payment audit trail.

Use environment configuration:

MPESA_ENVIRONMENT
MPESA_CONSUMER_KEY
MPESA_CONSUMER_SECRET
MPESA_SHORTCODE
MPESA_PASSKEY
MPESA_CALLBACK_URL
MPESA_INITIATOR_NAME
MPESA_SECURITY_CREDENTIAL

Keep optional credentials disabled when not configured.

Security requirements:

- Never expose Daraja secrets to Vue.
- Never activate subscriptions based on an STK initiation acknowledgement.
- Process successful callbacks idempotently.
- Verify transaction consistency.
- Reject duplicate receipts.
- Record unmatched transactions for reconciliation.
- Never silently discard payment callbacks.

Implement sandbox and production profiles.

---

# 16. ANALYTICS AND REPORTING

Customer dashboard:

- Total messages.
- Messages sent.
- Messages received.
- Delivered messages.
- Read messages.
- Failed messages.
- Active connections.
- Active conversations.
- Unread conversations.
- Campaign performance.
- Automation performance.
- API usage.
- Subscription status.

Platform administration:

- Total organizations.
- Active organizations.
- Suspended organizations.
- Total users.
- Active WhatsApp connections.
- Messages processed.
- Failed messages.
- Platform revenue.
- Outstanding invoices.
- Payment reports.
- Provider health.
- Queue health.
- API traffic.

Support date filters, tenant filters, exports and timezone-aware reporting.

Do not calculate analytics by repeatedly loading all message records into memory. Use appropriate aggregation queries and summary tables.

---

# 17. FRONTEND APPLICATION

Build a premium, responsive Vue 3 application.

Design direction:

- Professional SaaS dashboard.
- Clean navigation.
- Responsive layouts.
- Consistent spacing.
- Accessible controls.
- Reusable components.
- Dark and light themes.
- Loading states.
- Empty states.
- Error states.
- Toast notifications.
- Confirmation dialogs.
- Form validation.

Create the following pages.

PUBLIC:
- Landing page.
- Features.
- Pricing.
- Documentation.
- Contact.
- Login.
- Registration.
- Password recovery.

CUSTOMER DASHBOARD:
- Overview.
- Inbox.
- Contacts.
- WhatsApp connections.
- Templates.
- Campaigns.
- Automation builder.
- Workflow execution history.
- API keys.
- API documentation.
- Webhooks.
- API logs.
- Usage.
- Subscription.
- Invoices.
- Payments.
- Organization settings.
- Team management.
- User profile.

SUPER ADMIN:
- Overview.
- Organizations.
- Customers.
- Users.
- Connections.
- Subscriptions.
- Plans.
- Invoices.
- Payments.
- Revenue.
- Usage.
- Provider monitoring.
- System settings.
- Audit logs.

DEVELOPER PORTAL:
- API overview.
- API keys.
- API reference.
- Request examples.
- Webhook management.
- Event history.
- Usage and rate limits.

Create separate route guards for platform administrators and tenant users.

Use Pinia for application state and Axios interceptors for authentication and API error handling.

Use typed API interfaces.

---

# 18. DATABASE DESIGN

Use MySQL 8 and Flyway.

Create normalized database tables for:

IDENTITY:
users
user_sessions
password_reset_tokens
email_verification_tokens

TENANCY:
tenants
tenant_members
tenant_invitations
roles
permissions
role_permissions

WHATSAPP:
whatsapp_accounts
whatsapp_connections
whatsapp_phone_numbers
whatsapp_credentials
provider_sessions
connection_events

MESSAGING:
contacts
contact_tags
contact_groups
conversations
conversation_messages
conversation_assignments
conversation_notes
messages
message_events
media_attachments

CAMPAIGNS:
campaigns
campaign_recipients
campaign_schedules

AUTOMATION:
automation_workflows
automation_versions
automation_nodes
automation_edges
automation_executions
automation_execution_logs

DEVELOPERS:
api_keys
api_request_logs
webhook_endpoints
webhook_deliveries

BILLING:
subscription_plans
plan_features
subscriptions
invoices
invoice_items
payments
mpesa_stk_requests
mpesa_transactions
usage_records
usage_balances
billing_ledger

PLATFORM:
notifications
audit_logs
system_settings
provider_health_logs

Create indexed columns, unique constraints and foreign keys.

Use Flyway migrations for every schema change.

Do not rely on Hibernate automatic schema creation in production.

Keep secrets outside ordinary application tables where possible and encrypt sensitive credentials at rest.

---

# 19. SECURITY AND COMPLIANCE

Implement:

- Tenant isolation.
- Role-based authorization.
- Secure password storage.
- HTTPS.
- Secure cookies where applicable.
- JWT rotation.
- API key hashing.
- Encrypted provider credentials.
- Webhook signature verification.
- Rate limiting.
- Request validation.
- SQL injection protection.
- XSS protection.
- CSRF protection where applicable.
- SSRF protection.
- File upload validation.
- Audit logs.
- Data retention.
- Customer data export and deletion workflows.
- Backup and restoration.

Implement WhatsApp opt-in and consent management.

Respect Meta's messaging policies, template requirements and customer communication windows.

Support applicable data protection laws in Kenya and the international markets served.

Do not store unnecessary personal information.

---

# 20. BACKGROUND WORKERS AND QUEUES

Implement separate worker responsibilities.

Messaging worker:
- Send messages.
- Process provider responses.
- Retry eligible failures.

Webhook worker:
- Process inbound events.
- Send outbound events.
- Retry failed deliveries.

Campaign worker:
- Process recipients.
- Enforce quotas.
- Schedule campaigns.

Automation worker:
- Execute workflow nodes.
- Handle delays.
- Track executions.

QR worker:
- Manage isolated QR sessions.
- Handle session events.

Use Redis Streams consumer groups, acknowledgements, pending-message recovery and dead-letter handling.

Design jobs to be idempotent.

Do not depend on an in-memory queue for production-critical work.

---

# 21. DEPLOYMENT AND DEVOPS

Prepare NovaWA for Ubuntu VPS deployment.

Recommended domains:

novawa.novastack.co.ke
app.novawa.novastack.co.ke
api.novawa.novastack.co.ke
admin.novawa.novastack.co.ke
docs.novawa.novastack.co.ke
hooks.novawa.novastack.co.ke

Prepare:

- Nginx configuration.
- SSL configuration.
- Spring Boot production profile.
- Vue production build.
- MySQL configuration.
- Redis configuration.
- Systemd service files.
- Deployment scripts.
- Database backup scripts.
- Restore scripts.
- Log rotation.
- Health checks.
- Monitoring configuration.

Suggested services:

novawa-api.service
novawa-messaging-worker.service
novawa-webhook-worker.service
novawa-campaign-worker.service
novawa-automation-worker.service
novawa-qr-worker.service

Use environment variables for production configuration.

Do not commit credentials or .env files to Git.

Support graceful shutdown and worker recovery.

---

# 22. ENVIRONMENT CONFIGURATION

Create an .env.example containing placeholders only.

Include:

SPRING_PROFILES_ACTIVE
SERVER_PORT

DB_HOST
DB_PORT
DB_NAME
DB_USERNAME
DB_PASSWORD

REDIS_HOST
REDIS_PORT
REDIS_PASSWORD

JWT_SECRET
ENCRYPTION_KEY

META_APP_ID
META_APP_SECRET
META_GRAPH_API_VERSION
META_WEBHOOK_VERIFY_TOKEN
META_REDIRECT_URI

MPESA_ENVIRONMENT
MPESA_CONSUMER_KEY
MPESA_CONSUMER_SECRET
MPESA_SHORTCODE
MPESA_PASSKEY
MPESA_CALLBACK_URL

STORAGE_ENDPOINT
STORAGE_ACCESS_KEY
STORAGE_SECRET_KEY

PUBLIC_APP_URL
PUBLIC_API_URL
PUBLIC_WEBHOOK_URL

All production secrets must be supplied through a secure configuration mechanism.

---

# 23. TESTING REQUIREMENTS

Backend:

- Unit tests.
- Repository tests.
- Integration tests.
- Authentication tests.
- Tenant isolation tests.
- API authorization tests.
- Provider adapter tests.
- Webhook signature tests.
- Duplicate event tests.
- Payment callback tests.
- Subscription tests.
- Queue recovery tests.

Frontend:

- Component tests.
- Authentication tests.
- Route guard tests.
- Form validation tests.
- API error handling tests.
- Inbox interaction tests.
- Automation builder tests.

End-to-end:

1. Register an organization.
2. Log in.
3. Create a workspace.
4. Invite another user.
5. Connect a Meta test account.
6. Send a test message.
7. Receive a webhook.
8. Display the conversation in the inbox.
9. Assign the conversation to an agent.
10. Execute an automation.
11. Create an invoice.
12. Process a simulated successful M-PESA callback.
13. Activate the subscription.
14. Verify tenant isolation.

Do not mark a module complete until its tests pass.

---

# 24. IMPLEMENTATION MILESTONES

Develop in the following order.

MILESTONE 1:
Project setup, database, authentication, tenant management, roles, dashboard foundation.

MILESTONE 2:
Meta Cloud API, Embedded Signup, QR provider interface, WhatsApp connections and webhook verification.

MILESTONE 3:
Messaging engine, queues, inbound and outbound messaging, media and message status.

MILESTONE 4:
Shared inbox, contacts, teams, agent assignments and real-time communication.

MILESTONE 5:
Developer API, API keys, documentation and outbound customer webhooks.

MILESTONE 6:
Campaign management, contact imports, scheduling and reports.

MILESTONE 7:
Automation engine and visual workflow builder.

MILESTONE 8:
Subscription management, invoices, M-PESA and usage quotas.

MILESTONE 9:
Super admin, analytics, monitoring, auditing and operational management.

MILESTONE 10:
Security audit, performance testing, deployment and production launch.

Each milestone must be independently tested and documented.

Do not skip unfinished work and do not claim a feature is complete if only its frontend has been created.

---

# 25. REQUIRED DELIVERABLES

Produce the following:

1. Complete backend Maven project.
2. Complete Vue 3 frontend.
3. Complete MySQL database migrations.
4. Redis configuration.
5. Meta Cloud API integration.
6. QR provider adapter boundary and documented implementation.
7. Messaging engine.
8. Shared inbox.
9. Automation engine.
10. Campaign manager.
11. Developer REST API.
12. Subscription system.
13. M-PESA integration.
14. Super admin dashboard.
15. Customer dashboard.
16. Developer portal.
17. OpenAPI documentation.
18. Automated tests.
19. .env.example.
20. Nginx configuration.
21. Systemd service files.
22. Deployment scripts.
23. Database backup and restoration scripts.
24. Installation guide.
25. Production configuration guide.
26. Meta onboarding guide.
27. M-PESA configuration guide.
28. API integration guide.
29. Architecture documentation.
30. Troubleshooting guide.

Package the complete project in a ZIP archive named:

NovaWA-Complete-Source.zip

Include a README with installation and startup instructions.

---

# 26. FINAL QUALITY REQUIREMENTS

The result must be a real, maintainable software product.

Strict requirements:

- No hardcoded credentials.
- No hardcoded tenant IDs.
- No fake production payment processing.
- No fake WhatsApp delivery confirmations.
- No empty service implementations presented as complete features.
- No cross-tenant data access.
- No missing database migrations.
- No frontend-only integrations.
- No unprotected admin endpoints.
- No unhandled duplicate callbacks.
- No uncontrolled bulk messaging.
- No undocumented production dependencies.

Use clean code, meaningful names, structured logs, clear error responses and comprehensive documentation.

When external approvals or credentials are required, provide complete integration code and explicit activation instructions rather than pretending those approvals exist.

At the end of each milestone, provide:

1. What was implemented.
2. Files created or changed.
3. Database migrations added.
4. API endpoints completed.
5. Tests executed and results.
6. Outstanding dependencies.
7. Deployment instructions.
8. Next milestone.

FINAL OBJECTIVE:

Deliver NovaWA as a production-oriented, commercially deployable, multi-tenant WhatsApp Business Automation and API SaaS platform under NovaStack, capable of serving Kenyan, African and international customers.

Start with the project foundation, establish a working application, and progressively implement every module until the complete product is operational.
# MASTER DEVELOPMENT PROMPT: INTEGRATE NOVASMS INTO NOVAWA

## 1. Project Overview

Extend the existing **NovaWA – NovaStack WhatsApp Business Automation Platform** by integrating **NovaSMS**, NovaStack's existing SMS messaging platform.

The objective is to create a unified multichannel communication platform where customers can send, receive, schedule, automate, monitor and manage both SMS and WhatsApp messages from one dashboard.

**Important:** NovaSMS already exists as an independent Spring Boot application. Do not rebuild, replace or duplicate its SMS gateway. Integrate with its existing APIs and services.

## 2. Existing Technology Stack

### NovaWA
- Backend: Java 21, Spring Boot 3
- Frontend: Vue 3, TypeScript, Tailwind CSS
- Database: MySQL 8
- Queue: Redis Streams
- Authentication: Spring Security and JWT
- Real-time communication: WebSocket
- Database migrations: Flyway
- Deployment: Ubuntu VPS, Nginx, Systemd

### NovaSMS
- Existing independent Spring Boot application.
- Existing SMS sending infrastructure.
- Existing organization and tenant management.
- Existing sender ID configuration.
- Existing SMS credit and billing mechanisms.
- Existing message history and delivery tracking.
- Existing bulk, single, scheduled and resend functionality.
- Existing SMS delivery provider integration.

Reuse existing NovaSMS functionality through authenticated APIs.

## 3. Integration Architecture

Implement a modular multichannel messaging architecture.

Supported channels:

1. WhatsApp – Meta Cloud API.
2. WhatsApp – optional QR adapter, isolated from the official Meta integration.
3. SMS – existing NovaSMS backend.

Create a common messaging abstraction:

- MessagingChannel
- MessagingProvider
- MessagingRequest
- MessagingResponse
- MessagingStatus
- MessagingRouter
- MessagingService

Create dedicated provider implementations:

- MetaWhatsAppProvider
- QRWhatsAppProvider
- NovaSmsProvider

All channels must implement a common interface while preserving their provider-specific capabilities.

## 4. NovaSMS API Integration

Create:

integrations/novasms/

Required classes:

- NovaSmsClient
- NovaSmsConfig
- NovaSmsProvider
- NovaSmsService
- NovaSmsWebhookController
- NovaSmsRequest
- NovaSmsResponse
- NovaSmsDeliveryReport

Requirements:

1. Connect to the existing NovaSMS backend using its actual REST API.
2. Support secure API authentication.
3. Configure the NovaSMS base URL through environment variables.
4. Support connection and read timeouts.
5. Handle HTTP errors and provider failures.
6. Implement retry with exponential backoff for transient failures.
7. Use idempotency keys to prevent duplicate SMS submissions.
8. Log requests without exposing API keys or sensitive message content.
9. Preserve NovaSMS message references and delivery identifiers.
10. Never simulate successful SMS delivery.

Do not invent NovaSMS API endpoints or request fields. Inspect the existing NovaSMS source code, controllers, DTOs, security configuration and API documentation. Implement the client against the actual interface. If API details are unavailable, create a clearly documented adapter contract and mark integration as pending configuration.

## 5. Unified Messaging API

Create:

POST /api/v1/messages/send

Support:

- SMS
- WHATSAPP

Example SMS request:

{
  "channel": "SMS",
  "recipient": "2547XXXXXXXX",
  "message": "Your account has been successfully activated.",
  "senderId": "TALK-SASA",
  "reference": "ORDER-1001"
}

Example WhatsApp request:

{
  "channel": "WHATSAPP",
  "recipient": "2547XXXXXXXX",
  "messageType": "TEMPLATE",
  "templateName": "account_activation",
  "language": "en",
  "parameters": {
    "name": "Customer"
  },
  "reference": "ORDER-1002"
}

Create additional endpoints:

POST /api/v1/messages/bulk
POST /api/v1/messages/schedule
POST /api/v1/messages/{id}/resend
GET /api/v1/messages
GET /api/v1/messages/{id}
GET /api/v1/messages/statistics
GET /api/v1/messages/{id}/status

Implement validation, authorization, tenant isolation, rate limiting and request idempotency.

## 6. Unified Dashboard

Extend the existing NovaWA Vue dashboard.

Create these pages:

### Messaging Dashboard
- Total SMS sent.
- Total WhatsApp messages sent.
- Delivered messages.
- Failed messages.
- Pending messages.
- SMS credits where available.
- WhatsApp usage.
- Messaging costs.
- Daily and monthly messaging statistics.

### Compose Message
Provide a channel selector:

- SMS
- WhatsApp

SMS fields:
- Recipient or contact group.
- Message content.
- Sender ID.
- Character count.
- SMS segment estimate.
- Schedule option.

WhatsApp fields:
- Recipient or contact group.
- Approved template selector.
- Template variables.
- Media attachments where supported.
- Schedule option.

### Message History

Display:
- Recipient.
- Channel.
- Message preview.
- Provider.
- Submission date.
- Delivery status.
- Provider reference.
- Cost where available.

Add filters for channel, status, tenant, date and recipient.

## 7. Unified Contacts

Use one contact management system for both channels.

A contact should support:

- Name.
- Phone number in international format.
- Email address.
- Tags.
- Groups.
- SMS consent.
- WhatsApp consent.
- Opt-out status.
- Custom fields.

Do not automatically assume SMS consent means WhatsApp consent or vice versa.

Support importing contacts through CSV and Excel where supported.

Prevent messaging recipients who have opted out or are suppressed for the relevant channel.

## 8. Multichannel Campaigns

Extend NovaWA campaigns to support:

- SMS campaigns.
- WhatsApp campaigns.
- Combined SMS and WhatsApp campaigns.

Campaign configuration:

- Campaign name.
- Target audience.
- Selected channel.
- Message content or approved template.
- Schedule.
- Sender ID for SMS.
- WhatsApp template for WhatsApp.
- Delivery statistics.
- Campaign cost.

Support recipient-level delivery tracking.

Prevent accidental duplicate campaign execution.

## 9. Automation Builder

Extend the visual automation builder to support SMS and WhatsApp actions.

Triggers:
- New contact.
- Incoming WhatsApp message.
- New SMS event, if NovaSMS exposes an inbound integration.
- Payment received.
- Subscription activated.
- Scheduled event.
- Webhook received.

Actions:
- Send SMS.
- Send WhatsApp template.
- Send WhatsApp session message where permitted.
- Add contact tag.
- Assign conversation.
- Wait.
- Evaluate condition.
- Call webhook.

Allow workflows such as:

1. Customer registers.
2. Send welcome SMS.
3. Send WhatsApp onboarding template.
4. Wait for customer response.
5. Update customer status.

Support versioning, execution history, retry controls and loop prevention.

## 10. Unified Inbox

Extend the existing shared inbox to support WhatsApp conversations and SMS conversations.

Display:
- Contact details.
- Channel indicator.
- Message history.
- Agent assignment.
- Team assignment.
- Internal notes.
- Tags.
- Conversation status.

Do not assume SMS supports inbound replies. Enable two-way SMS conversations only when the configured NovaSMS provider and existing application support inbound SMS.

## 11. Delivery Webhooks

Integrate NovaSMS delivery reports into NovaWA.

Create a secure endpoint:

POST /api/webhooks/novasms/delivery

Requirements:

- Verify webhook signatures using the actual NovaSMS webhook contract.
- Match delivery reports using provider message IDs and stored references.
- Support delivered, failed, pending and other provider-defined statuses.
- Handle duplicate callbacks idempotently.
- Persist webhook events before asynchronous processing.
- Maintain an audit trail.
- Never convert an accepted message into delivered without a verified delivery event.

If NovaSMS has no delivery webhook, implement a configurable status polling adapter using its actual status endpoint.

## 12. Database Design

Create Flyway migrations for NovaWA's messaging infrastructure.

Suggested tables:

- messaging_provider
- messaging_channel
- messaging_message
- messaging_delivery_event
- messaging_campaign
- messaging_campaign_recipient
- messaging_template
- messaging_contact
- messaging_contact_group
- messaging_contact_tag
- messaging_consent
- messaging_suppression
- messaging_usage
- messaging_webhook_event

Every tenant-owned record must include tenant_id.

Store:
- Internal message ID.
- Tenant ID.
- Channel.
- Provider.
- Recipient.
- Message reference.
- Provider message ID.
- Message status.
- Submission timestamp.
- Delivery timestamp.
- Failure reason.
- Usage and cost where available.

Use appropriate indexes and unique constraints.

Do not duplicate NovaSMS customer wallet balances or financial ledgers in NovaWA. Fetch or synchronize billing information through a clearly defined integration contract.

## 13. Billing and Usage Management

Integrate SMS and WhatsApp usage into NovaWA subscription and billing management.

SMS:
- Track SMS submissions.
- Track segments.
- Retrieve actual costs or debits from NovaSMS.
- Display available credits if the existing NovaSMS API exposes them.
- Preserve NovaSMS as the source of truth for SMS billing.

WhatsApp:
- Track message usage.
- Track applicable Meta charges where available.
- Separate provider costs from NovaWA subscription charges.

Never charge twice for the same message.

Do not assume an SMS has one segment. Calculate segments using the actual encoding and provider rules, and reconcile with NovaSMS billing records.

## 14. Developer API

Expose unified messaging endpoints through the NovaWA developer API.

Implement:
- Tenant-scoped API keys.
- Hashed API key storage.
- Permissions and scopes.
- Rate limits.
- Idempotency.
- OpenAPI documentation.
- API usage reporting.

A customer should be able to integrate SMS and WhatsApp through one NovaWA API without directly connecting to separate providers.

## 15. Security and Multi-Tenancy

Ensure:

- Strict tenant isolation.
- Authenticated internal NovaSMS communication.
- Secure API key storage.
- Encrypted provider credentials.
- Webhook signature validation.
- Role-based access control.
- Rate limiting.
- Audit logs.
- Consent management.
- Data retention controls.

Never trust tenant IDs supplied by clients without validating the authenticated tenant context.

Never expose NovaSMS credentials to the Vue frontend.

## 16. Failure Handling

Implement:

- Connection timeout handling.
- Provider unavailable handling.
- Invalid recipient handling.
- Insufficient SMS credit handling.
- Invalid sender ID handling.
- WhatsApp template rejection handling.
- Duplicate request protection.
- Retry scheduling.
- Dead-letter handling.

Maintain distinct statuses for queued, processing, accepted, sent, delivered, read, failed and cancelled where supported.

Do not retry permanent failures automatically.

## 17. Testing Requirements

Create integration and unit tests covering:

- NovaSMS authentication.
- SMS sending.
- Bulk SMS.
- Scheduled SMS.
- SMS provider errors.
- Delivery callbacks.
- Duplicate callbacks.
- Message status synchronization.
- Tenant isolation.
- SMS segment tracking.
- WhatsApp sending.
- Unified message history.
- Campaign execution.
- Billing reconciliation.
- Automation workflows.

Use mocked NovaSMS responses for automated tests and a configurable sandbox for real integration tests.

## 18. Deployment

Prepare environment variables:

NOVASMS_BASE_URL=
NOVASMS_API_KEY=
NOVASMS_WEBHOOK_SECRET=
NOVASMS_CONNECT_TIMEOUT=5000
NOVASMS_READ_TIMEOUT=15000

Use environment variables or secret management for all credentials.

Update Nginx, SSL, Systemd and application configuration as required.

Do not disrupt the independently running NovaSMS service.

## 19. Required Deliverables

Provide:

1. Complete updated NovaWA Spring Boot source code.
2. Complete updated Vue 3 frontend.
3. NovaSMS API integration module.
4. Unified SMS and WhatsApp messaging service.
5. Database migrations.
6. Delivery webhook integration.
7. Unified campaigns.
8. Unified inbox.
9. Automation actions for SMS and WhatsApp.
10. Billing and usage integration.
11. Developer API documentation.
12. OpenAPI specification.
13. Unit and integration tests.
14. Environment configuration example.
15. Nginx configuration.
16. Systemd service configuration.
17. Deployment documentation.
18. README with setup instructions.
19. Production security checklist.
20. Complete ZIP containing the source code and deployment files.

## 20. Implementation Instructions

Work from the existing NovaWA project and inspect the existing NovaSMS implementation before writing integration code.

Do not replace existing working features.

Do not create a second SMS gateway.

Do not hardcode API credentials, base URLs, sender IDs or tenant identifiers.

Do not use fake delivery reports or mock production responses.

Keep NovaSMS independently deployable and ensure failure of NovaSMS does not bring down WhatsApp messaging.

Implement the integration incrementally, run tests, fix compilation errors and verify API contracts.

**Final objective:** NovaWA becomes a unified communication SaaS platform powered by Meta WhatsApp integration and NovaSMS, allowing organisations to manage SMS and WhatsApp messaging, campaigns, contacts, automation, conversations, analytics and billing from one NovaStack platform.
