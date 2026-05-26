<%@ page language="java"
contentType="text/html"%>

<html>

<head>

<title>Admin Login</title>

<link rel="stylesheet"
href="/style.css">

</head>

<body>

<div class="container">

<h2>Admin Login</h2>

<form action="/adminLogin"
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

<h3>${error}</h3>

</div>

</body>

</html>