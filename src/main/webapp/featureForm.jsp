<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.example.weboh.sentiment.entity.SentimentFeature" %>
<!DOCTYPE html>
<html>
<head>
  <title>Feature Form</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container py-4">
  <h2>Feature</h2>
  <%
    SentimentFeature sf = (SentimentFeature) request.getAttribute("feature");
    boolean edit = sf != null && sf.getId() != null;
    Object fid = request.getAttribute("feedbackId");
  %>
  <form method="post" action="features">
    <input type="hidden" name="id" value="<%= edit ? sf.getId() : "" %>"/>
    <input type="hidden" name="feedbackId" value="<%= edit ? sf.getFeedback().getId() : (fid==null?"":fid) %>"/>
    <div class="mb-3">
      <label class="form-label">Category</label>
      <select class="form-select" name="sentimentCategory" required>
        <option value="Positive" <%= edit && "Positive".equals(sf.getSentimentCategory()) ? "selected": "" %>>Positive</option>
        <option value="Negative" <%= edit && "Negative".equals(sf.getSentimentCategory()) ? "selected": "" %>>Negative</option>
        <option value="Neutral"  <%= edit && "Neutral".equals(sf.getSentimentCategory()) ? "selected": "" %>>Neutral</option>
      </select>
    </div>
    <div class="mb-3">
      <label class="form-label">Score (0..1)</label>
      <input class="form-control" name="sentimentScore" type="number" min="0" max="1" step="0.01" value="<%= edit ? sf.getSentimentScore() : "0.50" %>" required/>
    </div>
    <div class="mb-3">
      <label class="form-label">Keywords (comma separated)</label>
      <textarea class="form-control" rows="3" name="keywords"><%= edit ? sf.getKeywords() : "" %></textarea>
    </div>
    <button class="btn btn-primary">Save</button>
    <a class="btn btn-secondary" href="features?feedbackId=<%= edit ? sf.getFeedback().getId() : fid %>">Cancel</a>
  </form>
</div>
</body>
</html>
