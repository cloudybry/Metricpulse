# MetricPulse 

MetricPulse is a cloud-native backend API for ingesting, querying, and exporting metrics — built with Spring Boot and simulated AWS S3 via local file storage.

##  Features

- `POST /metrics` — Ingest metrics with tags and values
- `GET /metrics` — Query all metrics or filter by type/source
- `POST /metrics/export` — Export metrics to local JSON file (simulated S3)
- Swagger UI for live testing and documentation

##  Tech Stack

- Java 17 + Spring Boot
- H2 in-memory database
- Simulated S3 export via local file system
- Swagger (OpenAPI 3)
- Maven

## Sample Export

```json
exports/
  metrics-1696100000000.json
```
## How To Run

mvn spring-boot:run

Then Visit http://localhost:8080/swagger-ui/index.html

## Author

Bryan John Berzabal

BSIT Fresh Graduate | Philippine Christian University

Philippines

Aspiring Junior Software Developer

## License

This project is licensed under the [MIT License](LICENSE).

