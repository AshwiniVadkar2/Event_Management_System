<%@ page language="java"
contentType="text/html"%>

<html>

<head>

<title>Login</title>

<link rel="stylesheet"
href="/style.css">

</head>

<body>

<div class="container">

<h2>User Login</h2>

<form action="/login"
method="post">

<input type="text"
name="username"
placeholder="Username">

<input type="password"
name="password"
placeholder="Password">

<button type="submit">
Login
</button>

</form>

<br>

<a href="/register">
Register
</a>

<br><br>

<a href="/adminLogin">
Admin Login
</a>

<h3>${error}</h3>

</div>

</body>

</html>