<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<form action="Bookentry" method="post">
<label for="bookid">Book Id</label>
	<input type="number" id="bookid" name="bookid" placeholder="Enter Book ID" required>
	<br>
	<label for="Studentid">Student ID</label>
	<input type="number" id="Studentid" name="Studentid" placeholder="Enter student id" required>
	<br>
	<label for="date">Date</label>
	<input type="date" id="date" name="date" placeholder="date" required>
	<br>
	<button type="submit">submit</button>
	<a href="Admin.jsp">Home</a>
</form>
</body>
</html>