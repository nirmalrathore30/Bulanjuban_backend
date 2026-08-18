# Bulandjuban — Run on Ubuntu

News website: **Spring Boot API** + **React frontend** + **PostgreSQL**.

## Prerequisites

```bash
sudo apt update
sudo apt install -y openjdk-21-jdk curl unzip docker.io docker-compose-plugin
sudo systemctl start docker
sudo usermod -aG docker $USER
# Log out and back in for docker group
```

**Node.js 20+** (for frontend dev mode):

```bash
curl -fsSL https://deb.nodesource.com/setup_20.x | sudo -E bash -
sudo apt install -y nodejs
```

---

## Quick start (3 terminals)

### 1. PostgreSQL

```bash
cd bulandjuban
docker compose -f docker-compose.postgres.yml up -d
```

### 2. API (port 8080)

```bash
cd bulandjuban
cp gradle.properties.ubuntu gradle.properties   # first time only
chmod +x gradlew
./gradlew bootRun
```

Wait for: `Started BulandjubanApplication`

### 3. Frontend (port 5173)

**Option A — Dev server (recommended for development):**

```bash
cd bulandjuban/frontend
npm install
npm run dev
```

**Option B — Preview pre-built files:**

```bash
cd bulandjuban/frontend
npm install
npm run preview
```

---

## One-command start (after prerequisites)

```bash
chmod +x scripts/ubuntu-start.sh
./scripts/ubuntu-start.sh
```

---

## URLs

| Service | URL |
|---------|-----|
| Public site | http://localhost:5173 |
| Admin login | http://localhost:5173/admin/login |
| API health | http://localhost:8080/api/v1/health |
| Swagger UI | http://localhost:8080/swagger-ui.html |

---

## First admin user

Register via API or Swagger:

```bash
curl -X POST http://localhost:8080/api/v1/auth/register \
  -H "Content-Type: application/json" \
  -d '{"email":"admin@bulandjuban.com","password":"admin123","role":"ADMIN"}'
```

Then login at http://localhost:5173/admin/login

---

## Test API

```bash
chmod +x scripts/test-api.sh
./scripts/test-api.sh
```

---

## Troubleshooting

| Problem | Fix |
|---------|-----|
| `Connection refused :5432` | `docker compose -f docker-compose.postgres.yml up -d` |
| `./gradlew: Permission denied` | `chmod +x gradlew` |
| Port 8080 in use | `sudo lsof -i :8080` and kill process |
| Frontend can't reach API | Ensure API runs on 8080; Vite proxies `/api` to 8080 |
| Gradle download slow | Check internet; first run downloads dependencies |

---

## Project structure

```
bulandjuban/
├── src/                    # Spring Boot API source
├── frontend/               # React + Vite frontend
├── docker-compose.postgres.yml
├── gradlew                 # Build API
├── scripts/ubuntu-start.sh
└── scripts/test-api.sh
```
