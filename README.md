
# Banking Customer Engagement API

A Java Spring Boot REST application built as part of a
DevOps CI/CD and GitOps project.

## Technology Stack

- Java 17
- Spring Boot
- Maven
- REST API

## API Endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| GET | /api/health | Application health |
| GET | /api/message | Application information |

## Build

```bash
mvn clean package
```

## Run

```bash
java -jar target/devops-java-app-1.0.0.jar
```

## Project Goal

Automate application building, code analysis,
Docker image creation and Kubernetes deployment
using Jenkins and Argo CD.
