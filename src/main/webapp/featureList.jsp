<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.*, com.example.weboh.sentiment.entity.SentimentFeature" %>
<!DOCTYPE html>
<html>
<head>
  <title>Features</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container py-4">
  <div class="d-flex justify-content-between align-items-center mb-3">
    <h2>Features for Feedback #<%= request.getAttribute("feedbackId") %></h2>
    <a href="features?action=new&feedbackId=<%= request.getAttribute("feedbackId") %>" class="btn btn-primary">Add Feature</a>
  </div>
  <table class="table table-striped table-hover">
    <thead><tr><th>ID</th><th>Category</th><th>Score</th><th>Keywords</th><th>Actions</th></tr></thead>
    <tbody>
      <%
        List<SentimentFeature> list = (List<SentimentFeature>) request.getAttribute("featureList");
        if (list != null) {
          for (SentimentFeature sf : list) {
      %>
      <tr>
        <td><%= sf.getId() %></td>
        <td><%= sf.getSentimentCategory() %></td>
        <td><%= sf.getSentimentScore() %></td>
        <td><%= sf.getKeywords() %></td>
        <td>
          <a class="btn btn-sm btn-secondary" href="features?action=edit&id=<%=sf.getId()%>&feedbackId=<%= request.getAttribute("feedbackId") %>">Edit</a>
          <a class="btn btn-sm btn-danger" href="features?action=delete&id=<%=sf.getId()%>&feedbackId=<%= request.getAttribute("feedbackId") %>" onclick="return confirm('Delete this feature?');">Delete</a>
        </td>
      </tr>
      <% } } %>
    </tbody>
  </table>
  <a class="btn btn-outline-secondary" href="feedback">Back</a>
</div>
</body>
</html>
