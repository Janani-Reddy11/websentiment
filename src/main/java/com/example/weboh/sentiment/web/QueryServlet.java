package com.example.weboh.sentiment.web;

import com.example.weboh.sentiment.dao.SentimentFeatureDao;
import com.example.weboh.sentiment.entity.SentimentFeature;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet(name="QueryServlet", urlPatterns={"/query"})
public class QueryServlet extends HttpServlet {

    private final SentimentFeatureDao featureDao = new SentimentFeatureDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/query.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String mode = req.getParameter("mode");
        if ("customer".equals(mode)) {
            Long customerId = Long.valueOf(req.getParameter("customerId"));
            String category = req.getParameter("category");
            List<SentimentFeature> results = featureDao.findByCustomerAndCategory(customerId, category);
            req.setAttribute("results", results);
        } else if ("product".equals(mode)) {
            Long productId = Long.valueOf(req.getParameter("productId"));
            double min = Double.parseDouble(req.getParameter("minScore"));
            double max = Double.parseDouble(req.getParameter("maxScore"));
            List<SentimentFeature> results = featureDao.findByProductAndScoreRange(productId, min, max);
            req.setAttribute("results", results);
        }
        req.getRequestDispatcher("/query.jsp").forward(req, resp);
    }
}
