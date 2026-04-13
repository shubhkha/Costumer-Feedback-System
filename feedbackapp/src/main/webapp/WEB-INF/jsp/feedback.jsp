<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Feedback</title>
    <style>
        body {
            font-family: Arial;
            background-color: #f2f2f2;
        }
        .container {
            width: 600px;
            margin: 50px auto;
            background: white;
            padding: 20px;
            border-radius: 10px;
        }
        textarea {
            width: 100%;
            height: 80px;
        }
        button {
            margin-top: 10px;
            padding: 8px 15px;
            background-color: #007bff;
            color: white;
            border: none;
            cursor: pointer;
        }
        .feedback-box {
            background: #eee;
            padding: 10px;
            margin-top: 10px;
            border-radius: 5px;
        }
    </style>
</head>
<body>

<div class="container">

<h2>Your Feedback</h2>

<form action="/feedback/save" method="post">
    <textarea name="content" placeholder="Write your feedback" required></textarea>
    <button type="submit">Submit</button>
</form>

<hr>

<c:forEach var="fb" items="${feedbackList}">
    <div class="feedback-box">
        ${fb.content} <br>
        <a href="/feedback/delete/${fb.id}">Delete</a>
        
    </div>
</c:forEach>

<br>
<a href="/logout">Logout</a>

</div>

</body>
</html>