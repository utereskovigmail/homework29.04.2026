<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>JSP - Hello World</title>
</head>
<body>
<h1><%= "Homework 29.04.2026" %>
</h1>
<br/>
<a href="quote-servlet">Show the quote</a>

<h2>Enter three numbers:</h2>
<form action="maximum-servlet" method="get" style="display: flex; width: 600px; border: 1px solid black; padding: 10px; border-radius: 5px; justify-content: space-around;">
    <input type="number" name="number1" required>
    <input type="number" name="number2" required>
    <input type="number" name="number3" required>
    <button type="submit">Show the maximum</button>
</form>

</body>
</html>