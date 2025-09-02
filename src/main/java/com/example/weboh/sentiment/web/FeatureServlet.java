package com.example.weboh.sentiment.web;

import com.example.weboh.sentiment.dao.SentimentFeatureDao;
import com.example.weboh.sentiment.dao.CustomerFeedbackDao;
import com.example.weboh.sentiment.entity.SentimentFeature;
import com.example.weboh.sentiment.entity.CustomerFeedback;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet(name="FeatureServlet", urlPatterns={"/features"})
public class FeatureServlet extends HttpServlet {

    private final SentimentFeatureDao featureDao = new SentimentFeatureDao();
    private final CustomerFeedbackDao feedbackDao = new CustomerFeedbackDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null) action = "list";
        Long feedbackId = req.getParameter("feedbackId") != null ? Long.valueOf(req.getParameter("feedbackId")) : null;

        switch (action) {
            case "new":
                req.setAttribute("feedbackId", feedbackId);
                req.getRequestDispatcher("/featureForm.jsp").forward(req, resp);
                break;
            case "edit":
                Long id = Long.valueOf(req.getParameter("id"));
                SentimentFeature sf = featureDao.findById(id);
                req.setAttribute("feature", sf);
                req.getRequestDispatcher("/featureForm.jsp").forward(req, resp);
                break;
            case "delete":
                Long did = Long.valueOf(req.getParameter("id"));
                featureDao.delete(did);
                if (feedbackId != null) {
                    resp.sendRedirect(req.getContextPath() + "/features?feedbackId=" + feedbackId);
                } else {
                    resp.sendRedirect(req.getContextPath() + "/feedback");
                }
                break;
            default: // list
                if (feedbackId != null) {
                    List<SentimentFeature> list = featureDao.findAllForFeedback(feedbackId);
                    req.setAttribute("featureList", list);
                    req.setAttribute("feedbackId", feedbackId);
                    req.getRequestDispatcher("/featureList.jsp").forward(req, resp);
                } else {
                    resp.sendRedirect(req.getContextPath() + "/feedback");
                }
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idStr = req.getParameter("id");
        Long feedbackId = Long.valueOf(req.getParameter("feedbackId"));
        String category = req.getParameter("sentimentCategory");
        Double score = Double.valueOf(req.getParameter("sentimentScore"));
        String keywords = req.getParameter("keywords");

        CustomerFeedback feedback = feedbackDao.findById(feedbackId);

        if (idStr == null || idStr.isBlank()) {
            SentimentFeature sf = new SentimentFeature(category, score, keywords);
            sf.setFeedback(feedback);
            featureDao.save(sf);
        } else {
            Long id = Long.valueOf(idStr);
            SentimentFeature sf = featureDao.findById(id);
            sf.setSentimentCategory(category);
            sf.setSentimentScore(score);
            sf.setKeywords(keywords);
            featureDao.update(sf);
        }
        resp.sendRedirect(req.getContextPath() + "/features?feedbackId=" + feedbackId);
    }
}
