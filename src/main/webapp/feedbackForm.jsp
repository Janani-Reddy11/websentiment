<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.example.weboh.sentiment.entity.CustomerFeedback" %>
<!DOCTYPE html>
<html>
<head>
  <title>Feedback Form</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container py-4">
  <h2>Feedback</h2>
  <%
    CustomerFeedback f = (CustomerFeedback) request.getAttribute("feedback");
    boolean edit = f != null && f.getId() != null;
  %>
  <form method="post" action="feedback">
    <input type="hidden" name="id" value="<%= edit ? f.getId() : "" %>"/>
    <div class="mb-3">
      <label class="form-label">Customer ID</label>
      <input class="form-control" name="customerId" value="<%= edit ? f.getCustomerId() : "" %>" required/>
    </div>
    <div class="mb-3">
      <label class="form-label">Product ID</label>
      <input class="form-control" name="productId" value="<%= edit ? f.getProductId() : "" %>" required/>
    </div>
    <div class="mb-3">
      <label class="form-label">Review Text</label>
      <textarea class="form-control" rows="5" name="reviewText" required><%= edit ? f.getReviewText() : "" %></textarea>
    </div>
    <button class="btn btn-primary">Save</button>
    <a class="btn btn-secondary" href="feedback">Cancel</a>
  </form>
</div>
</body>
</html>
