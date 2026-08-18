# Bulandjuban — Beginner Guide

A simple guide to understand this project. Read this first, then explore the code.

---

## What is this?

**Bulandjuban** is a **blog backend API**. It stores and serves:

- **Categories** — e.g. Technology, Sports  
- **Authors** — people who write articles  
- **Articles** — blog posts (draft → published)  
- **Comments** — readers can comment on articles  
- **Users** — editors/admins who log in to manage content  

There is no website UI here — only REST APIs (JSON over HTTP).

---

## How the code is organized

Think of it like a restaurant:

```
Client (Postman / Swagger / frontend)
        ↓
Controller     →  takes orders (HTTP requests)
        ↓
Service        →  kitchen logic (rules, business)
        ↓
Repository     →  gets/saves data in database
        ↓
Entity         →  one database table = one Java class
```

**DTO** = the JSON shape sent to or from the API (not the database directly).

**Folder map:**

| Folder | Job |
|--------|-----|
| `controller/` | API URLs (`GET`, `POST`, etc.) |
| `service/` | Main logic |
| `repository/` | Database access |
| `entity/` | Database tables as Java classes |
| `dto/` | Request/response JSON objects |
| `security/` | Login + JWT token |
| `config/` | Security rules, Swagger |
| `db/migration/` | SQL that creates tables |

---

## Database (simple view)

```
Category ──→ Article ←── Author
                ↓
             Comment

User  (for login only — separate from Author)
```

- Article starts as **DRAFT**, then you **publish** it.
- Public users only see **PUBLISHED** articles.
- Comments belong to an article.

---

## Who can call which API?

**No login needed (public):**

- Read articles, categories, authors  
- Add/read comments  
- Register / login  
- Health check  

**Login needed (send JWT token):**

- Create/update/delete articles  
- Create categories and authors  
- Delete comments  

**How login works:**

1. `POST /api/v1/auth/register` or `/login` → you get a **token**  
2. Send it on every protected request:  
   `Authorization: Bearer <your-token>`

---

## Main API endpoints

Base URL: `http://localhost:8080`

| What | Method | URL |
|------|--------|-----|
| Health | GET | `/api/v1/health` |
| Register | POST | `/api/v1/auth/register` |
| Login | POST | `/api/v1/auth/login` |
| List categories | GET | `/api/v1/categories` |
| List authors | GET | `/api/v1/authors` |
| List published articles | GET | `/api/v1/articles` |
| Get one article | GET | `/api/v1/articles/{slug}` |
| Create article 🔒 | POST | `/api/v1/articles` |
| Publish article 🔒 | PATCH | `/api/v1/articles/{id}/publish` |
| Add comment | POST | `/api/v1/articles/{articleId}/comments` |

🔒 = needs JWT token

Full interactive docs: **http://localhost:8080/swagger-ui.html**

---

## How to run

```bash
# 1. Start database
docker compose up -d

# 2. Start app
./gradlew bootRun
```

App runs on port **8080**. Flyway creates tables automatically on first start.

---

## Try it in 5 steps (Swagger is easiest)

1. Open **http://localhost:8080/swagger-ui.html**
2. **Register** under Auth → copy the `token`
3. Click **Authorize** (top right) → paste `Bearer <token>`
4. Create a **category**, then an **author**
5. Create an **article**, then **publish** it  
6. Call **GET /articles** without token — you should see it

---

## 5 files to read first

Read in this order — one feature end to end:

1. `controller/CategoryController.java` — how URLs work  
2. `service/CategoryService.java` — business logic  
3. `repository/CategoryRepository.java` — database  
4. `entity/Category.java` — table mapping  
5. `dto/CategoryRequest.java` — input validation  

Then repeat the same pattern for `Article*`.

---

## Small glossary

| Word | Meaning |
|------|---------|
| **REST API** | URLs that return JSON |
| **JWT** | Login token you send in headers |
| **Entity** | Java class = database table |
| **DTO** | JSON object for API |
| **Slug** | URL-friendly name (`my-first-post`) |
| **Flyway** | Runs SQL files to create/update DB |

---

## Tech used (one line each)

- **Spring Boot** — runs the server  
- **PostgreSQL** — stores data  
- **JPA** — Java talks to DB without writing SQL everywhere  
- **Spring Security + JWT** — protects endpoints  
- **Lombok** — less boilerplate code (`@Getter`, `@Builder`)  

---

## Learning tip

Pick **one endpoint** (e.g. create category).  
Follow the code: **Controller → Service → Repository → Entity**.  
Do that once and the whole project will make sense.
