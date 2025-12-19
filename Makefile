# =====================================================
# MAKEFILE - TP JENKINS CI/CD MICROSERVICES
# =====================================================

.PHONY: all build test clean docker-build docker-up docker-down sonar k8s-deploy k8s-delete

# Variables
DOCKER_COMPOSE = docker compose
KUBECTL = kubectl

# =====================================================
# BUILD
# =====================================================

all: build

build:
	@echo "Building all services..."
	cd car && mvn clean package -DskipTests
	cd client && mvn clean package -DskipTests
	cd gateway && mvn clean package -DskipTests
	cd server_eureka && mvn clean package -DskipTests
	@echo "Build complete!"

build-car:
	cd car && mvn clean package -DskipTests

build-client:
	cd client && mvn clean package -DskipTests

build-gateway:
	cd gateway && mvn clean package -DskipTests

build-eureka:
	cd server_eureka && mvn clean package -DskipTests

# =====================================================
# TESTS
# =====================================================

test:
	@echo "Running all tests..."
	cd car && mvn test
	cd client && mvn test
	@echo "Tests complete!"

test-car:
	cd car && mvn test

test-client:
	cd client && mvn test

# =====================================================
# DOCKER
# =====================================================

docker-build: build
	@echo "Building Docker images..."
	cd deploy && $(DOCKER_COMPOSE) build
	@echo "Docker images built!"

docker-up:
	@echo "Starting services..."
	cd deploy && $(DOCKER_COMPOSE) up -d
	@echo "Services started!"

docker-down:
	@echo "Stopping services..."
	cd deploy && $(DOCKER_COMPOSE) down
	@echo "Services stopped!"

docker-logs:
	cd deploy && $(DOCKER_COMPOSE) logs -f

docker-ps:
	cd deploy && $(DOCKER_COMPOSE) ps

# =====================================================
# SONARQUBE
# =====================================================

sonar-up:
	@echo "Starting SonarQube..."
	$(DOCKER_COMPOSE) -f sonarqube-compose.yml up -d
	@echo "SonarQube started on http://localhost:9999"

sonar-down:
	$(DOCKER_COMPOSE) -f sonarqube-compose.yml down

sonar-analyze:
	@echo "Running SonarQube analysis..."
	cd car && mvn sonar:sonar -Dsonar.host.url=http://localhost:9999
	cd client && mvn sonar:sonar -Dsonar.host.url=http://localhost:9999
	@echo "Analysis complete!"

# =====================================================
# KUBERNETES
# =====================================================

k8s-deploy:
	@echo "Deploying to Kubernetes..."
	$(KUBECTL) apply -f k8s/eureka-server.yaml
	@echo "Waiting for Eureka..."
	$(KUBECTL) wait --for=condition=ready pod -l app=eureka-server -n microservices --timeout=120s
	$(KUBECTL) apply -f k8s/car-service.yaml
	$(KUBECTL) apply -f k8s/client-service.yaml
	$(KUBECTL) apply -f k8s/gateway.yaml
	@echo "Deployment complete!"

k8s-delete:
	@echo "Deleting Kubernetes resources..."
	$(KUBECTL) delete namespace microservices --ignore-not-found
	@echo "Resources deleted!"

k8s-status:
	$(KUBECTL) get all -n microservices

# =====================================================
# MONITORING
# =====================================================

monitoring-up:
	@echo "Starting monitoring stack..."
	cd monitoring && $(DOCKER_COMPOSE) up -d
	@echo "Prometheus: http://localhost:9090"
	@echo "Grafana: http://localhost:3000"

monitoring-down:
	cd monitoring && $(DOCKER_COMPOSE) down

# =====================================================
# CLEAN
# =====================================================

clean:
	@echo "Cleaning build artifacts..."
	cd car && mvn clean
	cd client && mvn clean
	cd gateway && mvn clean
	cd server_eureka && mvn clean
	@echo "Clean complete!"

# =====================================================
# HELP
# =====================================================

help:
	@echo "Available targets:"
	@echo "  build          - Build all services"
	@echo "  test           - Run all tests"
	@echo "  clean          - Clean build artifacts"
	@echo "  docker-build   - Build Docker images"
	@echo "  docker-up      - Start Docker containers"
	@echo "  docker-down    - Stop Docker containers"
	@echo "  sonar-up       - Start SonarQube"
	@echo "  sonar-analyze  - Run SonarQube analysis"
	@echo "  k8s-deploy     - Deploy to Kubernetes"
	@echo "  k8s-delete     - Delete Kubernetes resources"
	@echo "  monitoring-up  - Start Prometheus/Grafana"
	@echo "  help           - Show this help"
