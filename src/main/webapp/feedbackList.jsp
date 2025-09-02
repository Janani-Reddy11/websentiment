<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.*, com.example.weboh.sentiment.entity.CustomerFeedback" %>
<!DOCTYPE html>
<html>
<head>
  <title>Feedback List</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container py-4">
  <div class="d-flex justify-content-between align-items-center mb-3">
    <h2>Customer Feedback</h2>
    <a href="feedback?action=new" class="btn btn-primary">New Feedback</a>
  </div>
  <table class="table table-striped table-hover">
    <thead><tr><th>ID</th><th>Customer</th><th>Product</th><th>Submitted</th><th>Actions</th></tr></thead>
    <tbody>
      <%
        List<CustomerFeedback> list = (List<CustomerFeedback>) request.getAttribute("feedbackList");
        if (list != null) {
          for (CustomerFeedback f : list) {
      %>
      <tr>
        <td><%= f.getId() %></td>
        <td><%= f.getCustomerId() %></td>
        <td><%= f.getProductId() %></td>
        <td><%= f.getSubmissionDate() %></td>
        <td>
          <a class="btn btn-sm btn-secondary" href="feedback?action=edit&id=<%=f.getId()%>">Edit</a>
          <a class="btn btn-sm btn-danger" href="feedback?action=delete&id=<%=f.getId()%>" onclick="return confirm('Delete feedback and its features?');">Delete</a>
          <a class="btn btn-sm btn-info" href="features?feedbackId=<%=f.getId()%>">Features</a>
        </td>
      </tr>
      <% } } %>
    </tbody>
  </table>
</div>
</body>
</html>
