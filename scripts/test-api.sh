#!/usr/bin/env bash
set -euo pipefail

BASE_URL="${BASE_URL:-http://localhost:8080/api/v1}"

echo "=== 1. Health check ==="
curl -s "$BASE_URL/health" | tee /tmp/health.json
echo -e "\n"

echo "=== 2. Register admin ==="
curl -s -X POST "$BASE_URL/auth/register" \
  -H "Content-Type: application/json" \
  -d '{"email":"admin@bulandjuban.com","password":"admin123","role":"ADMIN"}' | tee /tmp/register.json
echo -e "\n"

echo "=== 3. Login ==="
LOGIN_RESPONSE=$(curl -s -X POST "$BASE_URL/auth/login" \
  -H "Content-Type: application/json" \
  -d '{"email":"admin@bulandjuban.com","password":"admin123"}')
echo "$LOGIN_RESPONSE" | tee /tmp/login.json
TOKEN=$(echo "$LOGIN_RESPONSE" | sed -n 's/.*"token":"\([^"]*\)".*/\1/p')
echo "Token: ${TOKEN:0:20}..."
echo

echo "=== 4. Create category ==="
curl -s -X POST "$BASE_URL/categories" \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer $TOKEN" \
  -d '{"name":"Politics"}' | tee /tmp/category.json
echo -e "\n"

echo "=== 5. Create author ==="
curl -s -X POST "$BASE_URL/authors" \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer $TOKEN" \
  -d '{"name":"Rahul Sharma","bio":"Senior reporter"}' | tee /tmp/author.json
echo -e "\n"

echo "=== 6. Create article (draft) ==="
ARTICLE_RESPONSE=$(curl -s -X POST "$BASE_URL/articles" \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer $TOKEN" \
  -d '{"title":"Breaking News Today","content":"Full article body here.","summary":"Short summary","categoryId":1,"authorId":1}')
echo "$ARTICLE_RESPONSE" | tee /tmp/article.json
ARTICLE_ID=$(echo "$ARTICLE_RESPONSE" | sed -n 's/.*"id":\([0-9]*\).*/\1/p')
echo "Article ID: $ARTICLE_ID"
echo

echo "=== 7. Publish article ==="
curl -s -X PATCH "$BASE_URL/articles/$ARTICLE_ID/publish" \
  -H "Authorization: Bearer $TOKEN" | tee /tmp/publish.json
echo -e "\n"

echo "=== 8. List published articles (public) ==="
curl -s "$BASE_URL/articles" | tee /tmp/articles.json
echo -e "\n"

echo "=== 9. Get article by slug (public) ==="
curl -s "$BASE_URL/articles/breaking-news-today" | tee /tmp/article-slug.json
echo -e "\n"

echo "=== 10. Post comment (public) ==="
curl -s -X POST "$BASE_URL/articles/$ARTICLE_ID/comments" \
  -H "Content-Type: application/json" \
  -d '{"authorName":"Reader","content":"Great article!"}' | tee /tmp/comment.json
echo -e "\n"

echo "=== 11. List comments ==="
curl -s "$BASE_URL/articles/$ARTICLE_ID/comments" | tee /tmp/comments.json
echo -e "\n"

echo "=== All tests completed ==="
