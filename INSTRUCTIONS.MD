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
