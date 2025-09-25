<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h3 >Login</h3>
      <form action="Login" method="post">
       <label for="name" >Enter your name</label>
          <input type="text" id="name" name="name" placeholder="Enter name here">
          <br>
          <label for="email" >Enter Email id</label>
          <input type="text" id="email" name="email" placeholder="Enter email id ">
          <br>
          <label for="password" >Password</label>
          <input type="password"  id="password" name="password" placeholder="Enter password">
          <br>
          <button type="submit" >Submit</button>
</body>
</html>