CREATE TABLE comments (
    id          BIGSERIAL PRIMARY KEY,
    author_name VARCHAR(100) NOT NULL,
    content     TEXT NOT NULL,
    article_id  BIGINT NOT NULL REFERENCES articles(id) ON DELETE CASCADE,
    created_at  TIMESTAMP NOT NULL DEFAULT NOW()
);
