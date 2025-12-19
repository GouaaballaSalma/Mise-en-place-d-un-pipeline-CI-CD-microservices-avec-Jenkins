# =====================================================
# ARCHITECTURE MICROSERVICES - TP JENKINS CI/CD
# =====================================================

## Vue d'ensemble

```
                    ┌─────────────────────┐
                    │      GitHub         │
                    │   (Dépôt Source)    │
                    └──────────┬──────────┘
                               │ Webhook
                               ▼
                    ┌─────────────────────┐
                    │      Jenkins        │
                    │   (CI/CD Server)    │
                    └──────────┬──────────┘
                               │
              ┌────────────────┼────────────────┐
              │                │                │
              ▼                ▼                ▼
         ┌─────────┐     ┌─────────┐     ┌─────────┐
         │  Build  │     │  Build  │     │  Build  │
         │   Car   │     │ Client  │     │ Gateway │
         └────┬────┘     └────┬────┘     └────┬────┘
              │                │                │
              ▼                ▼                │
         ┌─────────┐     ┌─────────┐           │
         │SonarQube│     │SonarQube│           │
         │   Car   │     │ Client  │           │
         └────┬────┘     └────┬────┘           │
              │                │                │
              └────────────────┼────────────────┘
                               │
                               ▼
                    ┌─────────────────────┐
                    │   Docker Compose    │
                    │    Deployment       │
                    └─────────────────────┘
```

## Architecture des Services

```
                         ┌─────────────────┐
                         │   Client HTTP   │
                         └────────┬────────┘
                                  │
                                  ▼
                         ┌─────────────────┐
                         │     Gateway     │
                         │   (Port 8888)   │
                         └────────┬────────┘
                                  │
                    ┌─────────────┴─────────────┐
                    │                           │
                    ▼                           ▼
           ┌─────────────────┐        ┌─────────────────┐
           │   Car Service   │◄──────►│ Client Service  │
           │   (Port 8081)   │ Feign  │   (Port 8082)   │
           └────────┬────────┘        └────────┬────────┘
                    │                           │
                    └───────────┬───────────────┘
                                │
                                ▼
                       ┌─────────────────┐
                       │  Eureka Server  │
                       │   (Port 8761)   │
                       └─────────────────┘
```

## Flux CI/CD

```
┌──────────────────────────────────────────────────────────────────┐
│                        PIPELINE JENKINS                          │
├──────────────────────────────────────────────────────────────────┤
│                                                                  │
│  ┌─────────┐    ┌──────────────────────────────────────────┐    │
│  │  Clone  │───►│            Build Parallèle              │    │
│  │  GitHub │    │  ┌─────┐ ┌──────┐ ┌───────┐ ┌──────┐   │    │
│  └─────────┘    │  │ Car │ │Client│ │Gateway│ │Eureka│   │    │
│                 │  └──┬──┘ └──┬───┘ └───────┘ └──────┘   │    │
│                 │     │       │                           │    │
│                 │     ▼       ▼                           │    │
│                 │  ┌─────┐ ┌─────┐                       │    │
│                 │  │Sonar│ │Sonar│ (Analyse Qualité)     │    │
│                 │  │ Car │ │Client│                       │    │
│                 │  └─────┘ └─────┘                       │    │
│                 └──────────────────────────────────────────┘    │
│                              │                                   │
│                              ▼                                   │
│                 ┌──────────────────────────────────────────┐    │
│                 │         Docker Compose Deploy            │    │
│                 │  docker-compose up -d --build            │    │
│                 └──────────────────────────────────────────┘    │
│                                                                  │
└──────────────────────────────────────────────────────────────────┘
```

## Ports Utilisés

| Service        | Port  | Description                    |
|----------------|-------|--------------------------------|
| Eureka Server  | 8761  | Service Discovery              |
| Gateway        | 8888  | API Gateway / Load Balancer    |
| Car Service    | 8081  | Gestion des voitures           |
| Client Service | 8082  | Gestion des clients            |
| SonarQube      | 9999  | Analyse qualité code           |
| Jenkins        | 8080  | CI/CD Server                   |

## Technologies

- **Backend**: Spring Boot 3.2.0, Spring Cloud 2023.0.0
- **Service Discovery**: Netflix Eureka
- **API Gateway**: Spring Cloud Gateway
- **Inter-service**: OpenFeign
- **Build**: Maven 3.x
- **Containerisation**: Docker, Docker Compose
- **CI/CD**: Jenkins, GitHub Actions
- **Qualité**: SonarQube
