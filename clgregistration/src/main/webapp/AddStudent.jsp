<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<meta charset="utf-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <link rel="stylesheet" href="https://maxcdn.bootstrapcdn.com/bootstrap/3.4.1/css/bootstrap.min.css">
  <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
  <script src="https://maxcdn.bootstrapcdn.com/bootstrap/3.4.1/js/bootstrap.min.js"></script>
</head>
<body>
<div class="container">
<form action="AddStudentInfo" method="post">
    <div class="form-group">
	  <label for="name">Student Name</label>
	  <input type="text" id="name" name="name" class="form-control" placeholder="Enter name" required>
	</div>
	<br>
	<div class="form-group">
	  <label for="dept">Department</label>
	  <input type="text" id="dept" name="dept" class="form-control" placeholder="Ente department" required>
	</div>
	<br>
	<div class="form-group">
	  <label for="year">Year Of study</label>
	  <input type="number" id="year" name="year"  class="form-control"placeholder="Enter Year of Study" required>
	</div>
	<br>
	<div class="form-group">
	  <label for="idnumber">Id Number</label>
	  <input type="number" id="idnumber" name="idnumber" class="form-control" placeholder="Enter Id Cart Number" required>
	</div>
	<br>
	<label>Genter:</label>
    <br>
    <input  type="radio" name="genter" id="female" value="female" required>
    <label  for="female">Female</label>
    <br>
    <input  type="radio" name="genter"  id="male" value="male" required>
    <label for="male">Male</label>
    <br>
    <input  type="radio" name="genter" id="other" value="other" required>
    
    <label  for="other">other</label>
	<button class="btn btn-default">submit</button>
	<br>
	<a href="Admin.jsp">Home</a>
</form>
</div>
</body>
</html>