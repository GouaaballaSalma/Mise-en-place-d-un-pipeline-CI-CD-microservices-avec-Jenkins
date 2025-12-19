# TP Jenkins CI/CD - Microservices

Ce projet contient une architecture microservices avec intégration continue Jenkins et analyse SonarQube.

## Structure du projet

```
tp32/
├── car/                      # Microservice Car
│   ├── pom.xml
│   ├── Dockerfile
│   └── src/main/...
├── client/                   # Microservice Client
│   ├── pom.xml
│   ├── Dockerfile
│   └── src/main/...
├── gateway/                  # API Gateway
│   ├── pom.xml
│   ├── Dockerfile
│   └── src/main/...
├── server_eureka/            # Eureka Discovery Server
│   ├── pom.xml
│   ├── Dockerfile
│   └── src/main/...
├── deploy/                   # Docker Compose déploiement
│   └── docker-compose.yml
├── sonarqube-compose.yml     # Docker Compose SonarQube
├── Jenkinsfile               # Pipeline Jenkins
└── README.md
```

## Prérequis

- JDK 17
- Maven 3.x
- Docker & Docker Compose
- Jenkins installé
- Ngrok (pour webhook GitHub)

## Étapes de configuration

### 1. Démarrer SonarQube

```bash
docker compose -f sonarqube-compose.yml up -d
```

Accès : http://localhost:9999 (admin/admin)

### 2. Configurer Jenkins

1. **Tools** : Ajouter Maven (nom: `maven`)
2. **SonarQube Scanner** : Installer dans Tools
3. **SonarQube Servers** : 
   - `SonarQube-Car` → http://localhost:9999 + token car
   - `SonarQube-Client` → http://localhost:9999 + token client

### 3. Configurer Ngrok

```bash
ngrok config add-authtoken <votre-token>
ngrok http http://localhost:8080
```

### 4. Configurer Webhook GitHub

- URL : `https://<ngrok-url>/github-webhook/`
- Events : Push

### 5. Créer le Job Jenkins

1. Nouveau Item → Pipeline
2. GitHub project → URL du dépôt
3. Build Triggers → GitHub hook trigger
4. Pipeline script → Coller le contenu du Jenkinsfile

## Tests de vérification

```bash
# Vérifier les conteneurs
docker ps

# Tester les services
curl http://localhost:8761/actuator/health  # Eureka
curl http://localhost:8888/actuator/health  # Gateway
curl http://localhost:8081/actuator/health  # Car
curl http://localhost:8082/actuator/health  # Client
```

## Ports

| Service | Port |
|---------|------|
| Eureka Server | 8761 |
| Gateway | 8888 |
| Car Service | 8081 |
| Client Service | 8082 |
| SonarQube | 9999 |
| Jenkins | 8080 |
