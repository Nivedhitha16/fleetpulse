# FleetPulse API Specification

## Base URL

/api/v1

## Vehicle APIs

### Register Vehicle

POST /vehicles

### Get All Vehicles

GET /vehicles

### Get Vehicle By ID

GET /vehicles/{id}

## Telemetry APIs

### Submit Telemetry

POST /vehicles/{id}/telemetry

## Alert APIs

### Get Alerts

GET /alerts

## Health

GET /actuator/health
