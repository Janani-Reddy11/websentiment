# WebHibernate Sentiment App

A JSP/Servlet + Hibernate (ORM) web app for managing customer feedback and extracted sentiment features. 
Designed for e-commerce sentiment analysis pipelines.

## Features
- Entities: `CustomerFeedback` (id, customer_id, product_id, review_text, submission_date) and `SentimentFeature` (id, feedback_id, sentiment_category, sentiment_score, keywords)
- One-to-many: Feedback ⟶ Features (lazy)
- CRUD for both tables
- HQL queries:
  - Features by customer & category
  - Features by product & score range
- MySQL 8, Hibernate 5.6

## Quick Start
1. Create database:
   ```sql
   CREATE DATABASE sentimentdb CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
   ```
2. Edit `src/main/resources/hibernate.cfg.xml` with your MySQL credentials.
3. Build the WAR:
   ```bash
   mvn clean package
   ```
4. Deploy `target/WebHibernate-SentimentApp.war` to Tomcat 9+ (or any Jakarta EE 9+ container).
5. Open: `http://localhost:8080/WebHibernate-SentimentApp/`

## Notes
- `hibernate.hbm2ddl.auto=update` will create tables and indexes automatically. For production, prefer migrations.
- Indexes are defined via JPA @Table(indexes=...). Additionally ensure DB indexes exist if you create tables manually.
- `@ManyToOne(fetch = FetchType.LAZY)` avoids unnecessary joins when listing features.
- Example of storing features programmatically is in `SentimentService#createFeedbackWithFeatures`.

