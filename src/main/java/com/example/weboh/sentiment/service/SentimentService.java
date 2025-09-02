package com.example.weboh.sentiment.service;

import com.example.weboh.sentiment.dao.CustomerFeedbackDao;
import com.example.weboh.sentiment.dao.SentimentFeatureDao;
import com.example.weboh.sentiment.entity.CustomerFeedback;
import com.example.weboh.sentiment.entity.SentimentFeature;
import java.util.List;

public class SentimentService {

    private final CustomerFeedbackDao feedbackDao = new CustomerFeedbackDao();
    private final SentimentFeatureDao featureDao = new SentimentFeatureDao();

    public Long createFeedbackWithFeatures(CustomerFeedback feedback, List<SentimentFeature> features) {
        for (SentimentFeature f : features) {
            feedback.addFeature(f);
        }
        return feedbackDao.save(feedback);
    }

    public List<SentimentFeature> featuresByCustomerAndCategory(Long customerId, String cat) {
        return featureDao.findByCustomerAndCategory(customerId, cat);
    }

    public List<SentimentFeature> featuresByProductAndScoreRange(Long productId, double min, double max) {
        return featureDao.findByProductAndScoreRange(productId, min, max);
    }
}
