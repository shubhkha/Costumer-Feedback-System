<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<html>
<head>
    <title>Edit Feedback</title>
    <style>
        body {
            font-family: Arial;
            background-color: #f2f2f2;
        }
        .container {
            width: 500px;
            margin: 100px auto;
            background: white;
            padding: 20px;
            border-radius: 10px;
        }
        textarea {
            width: 100%;
            height: 100px;
        }
        button {
            padding: 8px 15px;
            background-color: green;
            color: white;
            border: none;
        }
    </style>
</head>
<body>

<div class="container">
    <h2>Edit Feedback</h2>

    <form action="/admin/update" method="post">
        <input type="hidden" name="id" value="${feedback.id}" />

        <textarea name="content">${feedback.content}</textarea><br><br>

        <button type="submit">Update</button>
    </form>
</div>

</body>
</html>