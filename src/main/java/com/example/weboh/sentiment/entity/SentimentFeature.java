package com.example.weboh.sentiment.entity;

import jakarta.persistence.*;
import org.apache.commons.lang3.StringUtils;

@Entity
@Table(name = "sentiment_feature",
       indexes = {
         @Index(name="idx_feature_feedback", columnList="feedback_id"),
         @Index(name="idx_feature_category", columnList="sentiment_category"),
         @Index(name="idx_feature_score", columnList="sentiment_score")
       }
)
public class SentimentFeature {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional=false)
    @JoinColumn(name="feedback_id", nullable=false)
    private CustomerFeedback feedback;

    @Column(name="sentiment_category", length=16, nullable=false)
    private String sentimentCategory; // Positive, Negative, Neutral

    @Column(name="sentiment_score", nullable=false)
    private Double sentimentScore; // 0..1 or -1..1 depending on pipeline

    @Column(name="keywords", columnDefinition="TEXT")
    private String keywords; // comma-separated words/phrases

    public SentimentFeature(){}

    public SentimentFeature(String category, Double score, String keywords) {
        this.sentimentCategory = category;
        this.sentimentScore = score;
        this.keywords = keywords;
    }

    public String[] keywordsAsArray() {
        if (StringUtils.isBlank(keywords)) return new String[0];
        return keywords.split("\\s*,\\s*");
    }

    // getters/setters
    public Long getId() { return id; }
    public CustomerFeedback getFeedback() { return feedback; }
    public void setFeedback(CustomerFeedback feedback) { this.feedback = feedback; }
    public String getSentimentCategory() { return sentimentCategory; }
    public void setSentimentCategory(String sentimentCategory) { this.sentimentCategory = sentimentCategory; }
    public Double getSentimentScore() { return sentimentScore; }
    public void setSentimentScore(Double sentimentScore) { this.sentimentScore = sentimentScore; }
    public String getKeywords() { return keywords; }
    public void setKeywords(String keywords) { this.keywords = keywords; }
}
