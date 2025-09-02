-- Optional explicit schema (if not using hbm2ddl)
CREATE TABLE customer_feedback (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  customer_id BIGINT NOT NULL,
  product_id  BIGINT NOT NULL,
  review_text TEXT NOT NULL,
  submission_date DATETIME NOT NULL,
  INDEX idx_feedback_customer (customer_id),
  INDEX idx_feedback_product (product_id),
  INDEX idx_feedback_date (submission_date)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE sentiment_feature (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  feedback_id BIGINT NOT NULL,
  sentiment_category VARCHAR(16) NOT NULL,
  sentiment_score DOUBLE NOT NULL,
  keywords TEXT,
  CONSTRAINT fk_feature_feedback FOREIGN KEY (feedback_id) REFERENCES customer_feedback(id) ON DELETE CASCADE,
  INDEX idx_feature_feedback (feedback_id),
  INDEX idx_feature_category (sentiment_category),
  INDEX idx_feature_score (sentiment_score)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
