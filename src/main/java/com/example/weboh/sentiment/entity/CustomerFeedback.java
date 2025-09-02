package com.example.weboh.sentiment.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "customer_feedback",
       indexes = {
         @Index(name="idx_feedback_customer", columnList="customer_id"),
         @Index(name="idx_feedback_product", columnList="product_id"),
         @Index(name="idx_feedback_date", columnList="submission_date")
       }
)
public class CustomerFeedback {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="customer_id", nullable=false)
    private Long customerId;

    @Column(name="product_id", nullable=false)
    private Long productId;

    @Column(name="review_text", columnDefinition="TEXT", nullable=false)
    private String reviewText;

    @Column(name="submission_date", nullable=false)
    private LocalDateTime submissionDate = LocalDateTime.now();

    @OneToMany(mappedBy = "feedback", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<SentimentFeature> features = new ArrayList<>();

    public CustomerFeedback() {}

    public CustomerFeedback(Long customerId, Long productId, String reviewText) {
        this.customerId = customerId;
        this.productId = productId;
        this.reviewText = reviewText;
    }

    // helpers
    public void addFeature(SentimentFeature f) {
        features.add(f);
        f.setFeedback(this);
    }
    public void removeFeature(SentimentFeature f) {
        features.remove(f);
        f.setFeedback(null);
    }

    // getters/setters
    public Long getId() { return id; }
    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }
    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }
    public String getReviewText() { return reviewText; }
    public void setReviewText(String reviewText) { this.reviewText = reviewText; }
    public LocalDateTime getSubmissionDate() { return submissionDate; }
    public void setSubmissionDate(LocalDateTime submissionDate) { this.submissionDate = submissionDate; }
    public List<SentimentFeature> getFeatures() { return features; }
    public void setFeatures(List<SentimentFeature> features) { this.features = features; }
}
