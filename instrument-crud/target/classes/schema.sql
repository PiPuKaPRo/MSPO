CREATE TABLE IF NOT EXISTS instrument (
  id SERIAL PRIMARY KEY,
  name VARCHAR(255) NOT NULL,
  type VARCHAR(100),
  brand VARCHAR(100),
  condition_status VARCHAR(100),
  price NUMERIC(10,2)
);
