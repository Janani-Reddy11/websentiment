<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.*, com.example.weboh.sentiment.entity.SentimentFeature" %>
<!DOCTYPE html>
<html>
<head>
  <title>Query Sentiment Features</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container py-4">
  <h2>Query Sentiment Features</h2>
  <div class="row g-4">
    <div class="col-md-6">
      <form method="post" action="query" class="card card-body">
        <input type="hidden" name="mode" value="customer"/>
        <h5>By Customer and Category</h5>
        <div class="mb-2"><label>Customer ID</label><input class="form-control" name="customerId" required/></div>
        <div class="mb-2">
          <label>Category</label>
          <select class="form-select" name="category">
            <option>Positive</option><option>Negative</option><option>Neutral</option>
          </select>
        </div>
        <button class="btn btn-primary">Run</button>
      </form>
    </div>
    <div class="col-md-6">
      <form method="post" action="query" class="card card-body">
        <input type="hidden" name="mode" value="product"/>
        <h5>By Product and Score Range</h5>
        <div class="mb-2"><label>Product ID</label><input class="form-control" name="productId" required/></div>
        <div class="mb-2"><label>Min Score</label><input class="form-control" type="number" name="minScore" min="0" max="1" step="0.01" value="0.0"/></div>
        <div class="mb-2"><label>Max Score</label><input class="form-control" type="number" name="maxScore" min="0" max="1" step="0.01" value="1.0"/></div>
        <button class="btn btn-primary">Run</button>
      </form>
    </div>
  </div>

  <hr/>
  <h4>Results</h4>
  <table class="table table-striped">
    <thead><tr><th>ID</th><th>FeedbackId</th><th>Category</th><th>Score</th><th>Keywords</th></tr></thead>
    <tbody>
    <%
      List<SentimentFeature> results = (List<SentimentFeature>) request.getAttribute("results");
      if (results != null) {
        for (SentimentFeature sf : results) {
    %>
      <tr>
        <td><%= sf.getId() %></td>
        <td><%= sf.getFeedback().getId() %></td>
        <td><%= sf.getSentimentCategory() %></td>
        <td><%= sf.getSentimentScore() %></td>
        <td><%= sf.getKeywords() %></td>
      </tr>
    <% } } %>
    </tbody>
  </table>
  <a class="btn btn-outline-secondary" href="index.jsp">Home</a>
</div>
</body>
</html>
