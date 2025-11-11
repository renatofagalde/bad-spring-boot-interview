# Bad Spring Boot Interview Project (Java 11)

> **Propósito:** Projeto _intencionalmente_ problemático para entrevista técnica (30–45 min).
> O candidato deve identificar e corrigir problemas em **Controller**, **Service** e **JPA**.

## Como rodar
```bash
mvn spring-boot:run
# POST de exemplo
curl -sS -X POST http://localhost:8080/orders -H "Content-Type: application/json" -d '{
  "items":[{"sku":"A1","unitPrice": 50.00, "quantity": 2}]
}'
```