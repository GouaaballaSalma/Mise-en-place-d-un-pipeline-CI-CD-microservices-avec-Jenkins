# =====================================================
# DÉPLOIEMENT KUBERNETES - TP JENKINS CI/CD
# =====================================================

## Prérequis

- kubectl installé
- Minikube ou cluster Kubernetes
- Docker images buildées

## Étapes de déploiement

### 1. Démarrer Minikube (si local)

```bash
minikube start
```

### 2. Build des images Docker

```bash
# Pointer vers le registry Minikube
eval $(minikube docker-env)

# Build des images
cd car && docker build -t tp32/car-service:latest . && cd ..
cd client && docker build -t tp32/client-service:latest . && cd ..
cd gateway && docker build -t tp32/gateway:latest . && cd ..
cd server_eureka && docker build -t tp32/eureka-server:latest . && cd ..
```

### 3. Appliquer les manifests Kubernetes

```bash
# Ordre important : Eureka d'abord
kubectl apply -f k8s/eureka-server.yaml

# Attendre que Eureka soit prêt
kubectl wait --for=condition=ready pod -l app=eureka-server -n microservices --timeout=120s

# Déployer les autres services
kubectl apply -f k8s/car-service.yaml
kubectl apply -f k8s/client-service.yaml
kubectl apply -f k8s/gateway.yaml
```

### 4. Vérifier le déploiement

```bash
# Voir tous les pods
kubectl get pods -n microservices

# Voir les services
kubectl get services -n microservices

# Voir les logs d'un pod
kubectl logs -f deployment/car-service -n microservices
```

### 5. Accéder au Gateway

```bash
# Avec Minikube
minikube service gateway -n microservices

# Ou port-forward
kubectl port-forward svc/gateway 8888:8888 -n microservices
```

### 6. Tester les APIs

```bash
curl http://localhost:8888/cars
curl http://localhost:8888/clients
```

## Commandes utiles

```bash
# Supprimer tout
kubectl delete namespace microservices

# Redémarrer un déploiement
kubectl rollout restart deployment/car-service -n microservices

# Scaler
kubectl scale deployment/car-service --replicas=3 -n microservices

# Voir les événements
kubectl get events -n microservices --sort-by='.lastTimestamp'
```

## Architecture K8s

```
                    ┌─────────────────┐
                    │   LoadBalancer  │
                    │    (Gateway)    │
                    └────────┬────────┘
                             │
              ┌──────────────┼──────────────┐
              │              │              │
              ▼              ▼              ▼
         ┌─────────┐   ┌─────────┐   ┌─────────┐
         │   Car   │   │ Client  │   │ Eureka  │
         │Service  │   │Service  │   │ Server  │
         │(2 pods) │   │(2 pods) │   │(1 pod)  │
         └─────────┘   └─────────┘   └─────────┘
```
