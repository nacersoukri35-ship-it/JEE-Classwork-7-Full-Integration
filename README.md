# Classwork 7: Full Integration - JEE Bank Microservices

## Complete Microservices Application

This project combines all activities into a complete microservices-based banking application.

## Architecture Overview
```
â”Œâ”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”
â”‚                      Angular Frontend                         â”‚
â”‚                        Port: 4200                             â”‚
â””â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”¬â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”˜
                               â”‚
â”Œâ”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â–¼â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”
â”‚                      API Gateway                              â”‚
â”‚                       Port: 8888                              â”‚
â””â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”¬â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”˜
                               â”‚
â”Œâ”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â–¼â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”
â”‚                    Discovery Service                          â”‚
â”‚                      (Eureka) 8761                            â”‚
â””â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”¬â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”˜
                               â”‚
    â”Œâ”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”¬â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”¼â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”¬â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”
    â”‚              â”‚           â”‚           â”‚              â”‚
â”Œâ”€â”€â”€â–¼â”€â”€â”€â”    â”Œâ”€â”€â”€â”€â”€â–¼â”€â”€â”€â”€â”€â” â”Œâ”€â”€â”€â–¼â”€â”€â”€â”  â”Œâ”€â”€â”€â”€â–¼â”€â”€â”€â”€â”   â”Œâ”€â”€â”€â”€â”€â–¼â”€â”€â”€â”€â”€â”
â”‚Customerâ”‚    â”‚ Inventory â”‚ â”‚Billingâ”‚  â”‚ Chatbot â”‚   â”‚  Config   â”‚
â”‚ :8081  â”‚    â”‚   :8082   â”‚ â”‚ :8083 â”‚  â”‚  :8084  â”‚   â”‚   :8889   â”‚
â””â”€â”€â”€â”€â”€â”€â”€â”€â”˜    â””â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”˜ â””â”€â”€â”€â”€â”€â”€â”€â”˜  â””â”€â”€â”€â”€â”€â”€â”€â”€â”€â”˜   â””â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”€â”˜
```
![architecture micro servicees](screenshots/architecture micro ervicees.jpg)
## Services Included
| Service | Port | Description |
|---------|------|-------------|
| discovery-service | 8761 | Eureka Service Registry |
| config-service | 8889 | Centralized Config |
| gateway-service | 8888 | Spring Cloud Gateway |
| customer-service | 8081 | Customer CRUD + GraphQL |
| inventory-service | 8082 | Product Management |
| billing-service | 8083 | Order Processing with Feign |
| chatbot-service | 8084 | AI Chatbot (Spring AI) |
| angular-client | 4200 | Angular Frontend |

## Quick Start
```powershell
# Run all services
.\run-all-services.ps1
```

Or start individually in order:
1. discovery-service
2. config-service
3. gateway-service
4. Other services (customer, inventory, billing, chatbot)
5. angular-client

## Docker Support
```bash
docker-compose up -d
```

## Technologies
- Spring Boot 3.2+
- Spring Cloud 2023.0
- Angular 17+
- Spring AI (OpenAI)
- H2 / PostgreSQL
- Eureka, Feign, Gateway

## Author
Youssef soukri - EMSI 2025

---

## Proof Screenshots

### Microservices Architecture
**Service Registry**
![Eureka Dashboard](screenshots/service-registry.png)

**Gateway Routing**
![Gateway Routing](screenshots/gateway-routes.png)

### Frontend
**Angular UI**
![Angular UI](screenshots/frontend-overview.png)

### Security
**Security Integration**
![Keycloak Login](screenshots/sso-login.png)

### Backend Services
**Customer Service H2 Console**
![H2 Console](screenshots/h2-database-console.png)


**Customer API**
![REST API](screenshots/customer-api-response.png)

**Inventory API**
![Inventory API](screenshots/inventory-api-response.png)
