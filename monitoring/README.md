# =====================================================
# MONITORING - PROMETHEUS & GRAFANA
# =====================================================

## Démarrage

```bash
cd monitoring
docker compose up -d
```

## Accès

- **Prometheus**: http://localhost:9090
- **Grafana**: http://localhost:3000 (admin/admin)

## Configuration Grafana

### 1. Ajouter Prometheus comme Data Source

1. Aller dans Configuration → Data Sources
2. Add data source → Prometheus
3. URL: http://prometheus:9090
4. Save & Test

### 2. Importer un Dashboard

1. Aller dans Create → Import
2. Utiliser l'ID du dashboard:
   - **4701** - JVM (Micrometer)
   - **11378** - Spring Boot Statistics
3. Sélectionner Prometheus comme data source

## Prérequis pour les métriques

Ajouter dans chaque service `pom.xml`:

```xml
<dependency>
    <groupId>io.micrometer</groupId>
    <artifactId>micrometer-registry-prometheus</artifactId>
</dependency>
```

Et dans `application.yml`:

```yaml
management:
  endpoints:
    web:
      exposure:
        include: health,info,metrics,prometheus
  metrics:
    export:
      prometheus:
        enabled: true
```

## Métriques disponibles

- `jvm_memory_used_bytes` - Mémoire JVM
- `http_server_requests_seconds` - Latence HTTP
- `system_cpu_usage` - Utilisation CPU
- `hikaricp_connections` - Connexions DB

## Alertes (exemple)

Dans Prometheus, ajouter des règles d'alerte:

```yaml
groups:
  - name: microservices
    rules:
      - alert: ServiceDown
        expr: up == 0
        for: 1m
        labels:
          severity: critical
        annotations:
          summary: "Service {{ $labels.job }} is down"
```
