<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Admin Dashboard</title>
    <style>
        body {
            font-family: Arial;
            background-color: #f2f2f2;
        }
        .container {
            width: 700px;
            margin: 50px auto;
            background: white;
            padding: 20px;
            border-radius: 10px;
        }
        .box {
            background: #eee;
            padding: 10px;
            margin-top: 10px;
            border-radius: 5px;
        }
        button {
            background: red;
            color: white;
            border: none;
            padding: 5px 10px;
        }
    </style>
</head>
<body>

<div class="container">

<h2>Admin Dashboard</h2>

<c:forEach var="fb" items="${feedbackList}">
    <div class="box">
        <b>User:</b> ${fb.user.username} <br>
        <b>Feedback:</b> ${fb.content} <br>
        <b>Date: </b> ${fb.createdAt} <br><br>
        <a href="/admin/edit/${fb.id}">Edit</a> |
		<a href="/admin/delete/${fb.id}">Delete</a>
    </div>
</c:forEach>

<br>
<a href="/logout">Logout</a>

</div>

</body>
</html>