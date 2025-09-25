<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<form action="AddBook" method="post">
    <label for="bookname">Book Name</label>
	<input type="text" id="bookname" name="bookname" placeholder="Enter Bookname" required>
	<br>
	<label for="authorname">Author name</label>
	<input type="text" id="authorname" name="authorname" placeholder="Ente Authorname" required>
	<br>
	<label for="bookcount">Book count</label>
	<input type="number" id="bookcount" name="bookcount" placeholder="Enter BookTotalcount" required> 
	<br>
	<label for="lang">language</label>
	<input type="text" id="lang" name="lang" placeholder="Enter Book Language" required>
	<br>
	<label for="availablebook">Available Book</label>
	<input type="number" id="availablebook" name="availablebook" placeholder="Enter Availabke Book count" required>
	<br>
	<button type="submit" >Submit</button>
	<br>
	<a href="Admin.jsp">Home</a>
	</form>
</body>
</html>