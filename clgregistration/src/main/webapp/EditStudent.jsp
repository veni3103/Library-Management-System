<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<form action="EditStudent" method="post">
	<label for="name">Student Name</label>
	<input type="text" id="name" name="name" placeholder="Enter name">
	<br>
	<label for="dept">Department</label>
	<input type="text" id="dept" name="dept" placeholder="Ente department">
	<br>
	<label for="year">Year Of study</label>
	<input type="number" id="year" name="year" placeholder="Enter Year of Study">
	<br>
	<label for="idnumber">Id Number</label>
	<input type="number" id="idnumber" name="idnumber" placeholder="Enter Id Cart Number" required>
	<button>submit</button>
	<br>
	<a href="Admin.jsp">Home</a>

</body>
</html>