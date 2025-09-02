package com.example.weboh.sentiment.dao;

import com.example.weboh.sentiment.entity.CustomerFeedback;
import com.example.weboh.sentiment.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class CustomerFeedbackDao {

    public Long save(CustomerFeedback feedback) {
        Transaction tx = null;
        Long id = null;
        try (Session session = HibernateUtil.openSession()) {
            tx = session.beginTransaction();
            id = (Long) session.save(feedback);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
        return id;
    }

    public void update(CustomerFeedback feedback) {
        Transaction tx = null;
        try (Session session = HibernateUtil.openSession()) {
            tx = session.beginTransaction();
            session.update(feedback);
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
            CustomerFeedback f = session.get(CustomerFeedback.class, id);
            if (f != null) session.delete(f);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    public CustomerFeedback findById(Long id) {
        try (Session session = HibernateUtil.openSession()) {
            return session.get(CustomerFeedback.class, id);
        }
    }

    @SuppressWarnings("unchecked")
    public List<CustomerFeedback> findAll() {
        try (Session session = HibernateUtil.openSession()) {
            return session.createQuery("from CustomerFeedback cf order by cf.submissionDate desc").list();
        }
    }
}
