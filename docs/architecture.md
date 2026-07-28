# FleetPulse Architecture

## High-Level Flow

Vehicle Simulator
        │
        ▼
Spring Boot REST API
        │
        ▼
Business Layer
        │
        ▼
Database
        │
        ├── Vehicle Data
        ├── Telemetry Data
        └── Alerts

## Future Infrastructure

GitHub
   │
GitHub Actions
   │
Docker
   │
Amazon ECR
   │
Amazon EKS
   │
FleetPulse Application
   │
PostgreSQL
   │
Prometheus
   │
Grafana
