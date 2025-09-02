package com.example.weboh.sentiment.dao;

import com.example.weboh.sentiment.entity.SentimentFeature;
import com.example.weboh.sentiment.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class SentimentFeatureDao {

    public Long save(SentimentFeature feature) {
        Transaction tx = null;
        Long id = null;
        try (Session session = HibernateUtil.openSession()) {
            tx = session.beginTransaction();
            id = (Long) session.save(feature);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
        return id;
    }

    public void update(SentimentFeature feature) {
        Transaction tx = null;
        try (Session session = HibernateUtil.openSession()) {
            tx = session.beginTransaction();
            session.update(feature);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    public void delete(Long id) {
        Transaction tx = null;
        try (Session session = HibernateUtil.openSession()) {
            tx = session.beginTransaction();
            SentimentFeature f = session.get(SentimentFeature.class, id);
            if (f != null) session.delete(f);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    public SentimentFeature findById(Long id) {
        try (Session session = HibernateUtil.openSession()) {
            return session.get(SentimentFeature.class, id);
        }
    }

    @SuppressWarnings("unchecked")
    public List<SentimentFeature> findAllForFeedback(Long feedbackId) {
        try (Session session = HibernateUtil.openSession()) {
            return session.createQuery("from SentimentFeature sf where sf.feedback.id = :fid order by sf.id desc")
                    .setParameter("fid", feedbackId)
                    .list();
        }
    }

    // HQL queries for filtering
    @SuppressWarnings("unchecked")
    public List<SentimentFeature> findByCustomerAndCategory(Long customerId, String category) {
        try (Session session = HibernateUtil.openSession()) {
            return session.createQuery(
                "select sf from SentimentFeature sf " +
                "join sf.feedback f " +
                "where f.customerId = :cid and sf.sentimentCategory = :cat")
                .setParameter("cid", customerId)
                .setParameter("cat", category)
                .list();
        }
    }

    @SuppressWarnings("unchecked")
    public List<SentimentFeature> findByProductAndScoreRange(Long productId, double min, double max) {
        try (Session session = HibernateUtil.openSession()) {
            return session.createQuery(
                "select sf from SentimentFeature sf " +
                "join sf.feedback f " +
                "where f.productId = :pid and sf.sentimentScore between :min and :max " +
                "order by sf.sentimentScore desc")
                .setParameter("pid", productId)
                .setParameter("min", min)
                .setParameter("max", max)
                .list();
        }
    }
}
