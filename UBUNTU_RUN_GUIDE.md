# How to Run Bulandjuban on Ubuntu

Step-by-step guide to run this project on **Ubuntu** (22.04 / 24.04).

---

## What you need

| Tool | Version | Why |
|------|---------|-----|
| **Java JDK** | 21 | Spring Boot app |
| **Docker + Docker Compose** | Latest | Runs PostgreSQL database |
| **Git** | Optional | Only if cloning from a repo |

You do **not** need to install PostgreSQL manually — Docker handles it.

---

## Step 1 — Update system

Open **Terminal** and run:

```bash
sudo apt update
sudo apt upgrade -y
```

---

## Step 2 — Install Java 21

```bash
sudo apt install -y openjdk-21-jdk
```

Check it worked:

```bash
java -version
```

You should see something like `openjdk version "21.x.x"`.

Set `JAVA_HOME` (add to `~/.bashrc` so it persists):

```bash
echo 'export JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64' >> ~/.bashrc
echo 'export PATH=$JAVA_HOME/bin:$PATH' >> ~/.bashrc
source ~/.bashrc
```

> On ARM Ubuntu (some laptops), path may be `java-21-openjdk-arm64` instead of `amd64`.

---

## Step 3 — Install Docker

```bash
sudo apt install -y docker.io docker-compose-v2
```

Start Docker and enable on boot:

```bash
sudo systemctl start docker
sudo systemctl enable docker
```

Add your user to the `docker` group (so you don't need `sudo` every time):

```bash
sudo usermod -aG docker $USER
```

**Log out and log back in** (or reboot) for the group change to apply.

Verify:

```bash
docker --version
docker compose version
```

---

## Step 4 — Get the project

### Option A — Already on your machine

```bash
cd ~/path/to/Bulandjuban
```

### Option B — Clone from Git

```bash
cd ~
git clone <your-repo-url> Bulandjuban
cd Bulandjuban
```

---

## Step 5 — Start PostgreSQL (database)

From the project folder:

```bash
docker compose up -d
```

Check database is running:

```bash
docker ps
```

You should see container `bulandjuban-db` on port `5432`.

**Stop database later:**

```bash
docker compose down
```

**Stop and delete all data:**

```bash
docker compose down -v
```

---

## Step 6 — Run the Spring Boot app

Make the Gradle script executable (first time only):

```bash
chmod +x gradlew
```

Start the app:

```bash
./gradlew bootRun
```

First run downloads dependencies — it may take a few minutes.

When you see something like:

```
Started BulandjubanApplication in X seconds
```

The app is ready at **http://localhost:8080**

---

## Step 7 — Test that it works

### Health check (in a new terminal)

```bash
curl http://localhost:8080/api/v1/health
```

### Swagger UI (browser)

Open:

```
http://localhost:8080/swagger-ui.html
```

Try **Register** → **Authorize** with token → create category/author/article.

---

## Quick command summary

```bash
# Terminal 1 — database
cd Bulandjuban
docker compose up -d

# Terminal 2 — app
cd Bulandjuban
chmod +x gradlew    # first time only
./gradlew bootRun
```

Stop app: press `Ctrl + C` in the app terminal.

Stop database:

```bash
docker compose down
```

---

## Common problems on Ubuntu

### 1. `Permission denied` on `./gradlew`

```bash
chmod +x gradlew
```

### 2. Docker: `permission denied` / `Cannot connect to Docker daemon`

You forgot to add user to docker group, or didn't log out after:

```bash
sudo usermod -aG docker $USER
# then log out and log back in
```

Or run once with sudo (not recommended long term):

```bash
sudo docker compose up -d
```

### 3. Port 5432 already in use

Another PostgreSQL is running on Ubuntu.

```bash
sudo ss -tlnp | grep 5432
```

Stop local Postgres if installed:

```bash
sudo systemctl stop postgresql
```

Or change port in `docker-compose.yml` (e.g. `"5433:5432"`) and update `application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5433/bulandjuban
```

### 4. Port 8080 already in use

```bash
sudo ss -tlnp | grep 8080
```

Kill the process or change port in `application.properties`:

```properties
server.port=8081
```

### 5. `Connection refused` to database

Database not started yet:

```bash
docker compose up -d
docker ps
```

Wait a few seconds after `docker compose up` before running the app.

### 6. Java version wrong

Project needs **Java 21**:

```bash
java -version
sudo apt install -y openjdk-21-jdk
```

### 7. Build fails — out of memory

Give Gradle more memory:

```bash
export GRADLE_OPTS="-Xmx1024m"
./gradlew bootRun
```

---

## Run app in background (optional)

```bash
nohup ./gradlew bootRun > app.log 2>&1 &
```

View logs:

```bash
tail -f app.log
```

Stop background app:

```bash
pkill -f BulandjubanApplication
```

---

## Run tests (optional)

```bash
./gradlew test
```

Tests use H2 in-memory DB — Docker is not required for tests.

---

## Default configuration

| Setting | Value |
|---------|-------|
| App URL | http://localhost:8080 |
| Swagger | http://localhost:8080/swagger-ui.html |
| Database | `bulandjuban` |
| DB user | `postgres` |
| DB password | `postgres` |
| DB port | `5432` |

These match `application.properties` and `docker-compose.yml`.

---

## Checklist

- [ ] Java 21 installed (`java -version`)
- [ ] Docker running (`docker ps`)
- [ ] In project folder
- [ ] `docker compose up -d` succeeded
- [ ] `./gradlew bootRun` started without errors
- [ ] `curl http://localhost:8080/api/v1/health` works
- [ ] Swagger opens in browser

Done! For what the project does, see **LEARNING_GUIDE.md**.
