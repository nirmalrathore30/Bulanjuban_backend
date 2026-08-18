#!/usr/bin/env bash
set -euo pipefail

ROOT="$(cd "$(dirname "$0")/.." && pwd)"
cd "$ROOT"

echo "=== Starting PostgreSQL ==="
docker compose -f docker-compose.postgres.yml up -d
sleep 3

if [ ! -f gradle.properties ] || grep -q "gradle-truststore" gradle.properties 2>/dev/null; then
  echo "=== Using Ubuntu gradle.properties ==="
  cp gradle.properties.ubuntu gradle.properties
fi

echo ""
echo "=== Start API in a new terminal ==="
echo "  cd $ROOT && chmod +x gradlew && ./gradlew bootRun"
echo ""
echo "=== Start frontend in another terminal ==="
echo "  cd $ROOT/frontend && npm install && npm run dev"
echo ""
echo "PostgreSQL: localhost:5432 (user: postgres, password: postgres, db: bulandjuban)"
echo "API:        http://localhost:8080"
echo "Frontend:   http://localhost:5173"
echo "Swagger:    http://localhost:8080/swagger-ui.html"
