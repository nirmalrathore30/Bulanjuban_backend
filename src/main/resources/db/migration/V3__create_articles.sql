CREATE TYPE article_status AS ENUM ('DRAFT', 'PUBLISHED');

CREATE TABLE articles (
    id           BIGSERIAL PRIMARY KEY,
    title        VARCHAR(255) NOT NULL,
    slug         VARCHAR(255) NOT NULL UNIQUE,
    content      TEXT NOT NULL,
    summary      VARCHAR(500),
    image_url    VARCHAR(500),
    status       article_status NOT NULL DEFAULT 'DRAFT',
    published_at TIMESTAMP,
    category_id  BIGINT NOT NULL REFERENCES categories(id),
    author_id    BIGINT NOT NULL REFERENCES authors(id),
    created_at   TIMESTAMP NOT NULL DEFAULT NOW(),
    updated_at   TIMESTAMP NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_articles_status ON articles(status);
CREATE INDEX idx_articles_category ON articles(category_id);
