<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Register</title>
<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #f5f5f5;
        display: flex;
        justify-content: center;
        align-items: center;
        height: 100vh;
    }
    form {
        background-color: #fff;
        padding: 30px 40px;
        border-radius: 10px;
        box-shadow: 0 4px 10px rgba(0,0,0,0.1);
        width: 350px;
    }
    input[type="number"], input[type="text"], input[type="password"] {
        width: 100%;
        padding: 10px;
        margin: 8px 0 15px 0;
        border: 1px solid #ccc;
        border-radius: 5px;
        box-sizing: border-box;
    }
    input[type="submit"] {
        width: 100%;
        padding: 12px;
        background-color: #28a745;
        color: #fff;
        border: none;
        border-radius: 5px;
        cursor: pointer;
        font-size: 16px;
    }
    input[type="submit"]:hover {
        background-color: #218838;
    }
    a {
        display: block;
        text-align: center;
        margin-top: 15px;
        color: #007bff;
        text-decoration: none;
    }
    a:hover {
        text-decoration: underline;
    }
    p {
        text-align: center;
        font-weight: bold;
    }
    p[style*="green"] {
        color: green;
    }
    p[style*="red"] {
        color: red;
    }
</style>
</head>
<body>

<c:if test="${not empty message}">
    <p style="color:red;">${message}</p>
</c:if>

<form action="/save" method="post">
	<label>Name</label>
    <input type="text" name="Name"><br>
    <label>Email</label>
    <input type="text" name="email"><br>
    <label>Password</label>
    <input type="text" name="password"><br>
    <input type="submit" value="register">
    <a href="/">login</a>
    
</form>

</body>
    
</html>