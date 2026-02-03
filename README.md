# Loan Application System Microservices

Services:
- eureka-server (service registry)
- api-gateway (entry point)
- loan-application-service (CRUD + Cibil check)
- cibil-score-service (score provider)

Ports:
- 8761 Eureka
- 8080 Gateway
- 8081 Loan Application
- 8082 Cibil Score
