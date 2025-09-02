package com.example.weboh.sentiment.web;

import com.example.weboh.sentiment.dao.CustomerFeedbackDao;
import com.example.weboh.sentiment.entity.CustomerFeedback;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet(name="FeedbackServlet", urlPatterns={"/feedback"})
public class FeedbackServlet extends HttpServlet {

    private final CustomerFeedbackDao dao = new CustomerFeedbackDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "new":
                req.getRequestDispatcher("/feedbackForm.jsp").forward(req, resp);
                break;
            case "edit":
                Long id = Long.valueOf(req.getParameter("id"));
                CustomerFeedback f = dao.findById(id);
                req.setAttribute("feedback", f);
                req.getRequestDispatcher("/feedbackForm.jsp").forward(req, resp);
                break;
            case "delete":
                Long did = Long.valueOf(req.getParameter("id"));
                dao.delete(did);
                resp.sendRedirect(req.getContextPath() + "/feedback");
                break;
            default: // list
                List<CustomerFeedback> all = dao.findAll();
                req.setAttribute("feedbackList", all);
                req.getRequestDispatcher("/feedbackList.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idStr = req.getParameter("id");
        Long customerId = Long.valueOf(req.getParameter("customerId"));
        Long productId = Long.valueOf(req.getParameter("productId"));
        String reviewText = req.getParameter("reviewText");

        if (idStr == null || idStr.isBlank()) {
            CustomerFeedback f = new CustomerFeedback(customerId, productId, reviewText);
            dao.save(f);
        } else {
            Long id = Long.valueOf(idStr);
            CustomerFeedback f = dao.findById(id);
            f.setCustomerId(customerId);
            f.setProductId(productId);
            f.setReviewText(reviewText);
            dao.update(f);
        }
        resp.sendRedirect(req.getContextPath() + "/feedback");
    }
}
