<%@ page language="java"
contentType="text/html"%>

<html>

<head>

<title>Admin Dashboard</title>

<link rel="stylesheet"
href="/style.css">

</head>

<body>

<div class="container">

<h2>Create Event</h2>

<form action="/saveEvent"
method="post">

<input type="text"
name="eventName"
placeholder="Event Name">

<input type="text"
name="eventDate"
placeholder="Event Date">

<input type="text"
name="location"
placeholder="Location">

<textarea name="details"
placeholder="Details">
</textarea>

<button type="submit">
Create Event
</button>

</form>

</div>

</body>

</html>