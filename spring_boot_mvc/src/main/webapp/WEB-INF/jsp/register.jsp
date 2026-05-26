<%@ page language="java"
contentType="text/html"%>

<html>

<head>

<title>Register</title>

<link rel="stylesheet"
href="/style.css">

</head>

<body>

<div class="container">

<h2>User Register</h2>

<form action="/saveUser"
method="post">

<input type="text"
name="username"
placeholder="Username">

<input type="email"
name="email"
placeholder="Email">

<input type="password"
name="password"
placeholder="Password">

<button type="submit">
Register
</button>

</form>

</div>

</body>

</html>