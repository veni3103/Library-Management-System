<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.sql.*,dbconnection.DBconnection"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<style>
table {
	border-collapse: collapse;
	width: 70%;
	margin: 30px auto;
}

th, td {
	border: 1px solid #ccc;
	padding: 10px;
	text-align: center;
}

th {
	background-color: #f0f0f0;
}

h2 {
	text-align: center;
	margin-top: 40px;
}
</style>
</head>
<body>
	<form action="RemoveBook" method="post">
<%
Connection con;
try{
   con=DBconnection.getConnection();
   Statement state=con.createStatement();
   ResultSet rs=state.executeQuery("select * from bookdetails");
   out.println("<table>");
   out.println("<tr><th>Select</th><th>ID</th><th>Name</th><th>Author</th><th>Language</th><th>Bookcount</th><th>AvailableBook</th></tr>");
   while(rs.next()){
	   int id=rs.getInt("bookid");
	   String name=rs.getString("name");
	   String author=rs.getString("author");
	   String lang=rs.getString("language");
	   int bookcount=rs.getInt("bookcount");
	   int available=rs.getInt("availablecount");
	      out.println("<tr>");
	     out.println("<td><input type='checkbox' name='selectedIds' value='" + id + "'></td>");
	     out.println("<td>" + id + "</td>");
	     out.println("<td>" + name + "</td>");
	     out.println("<td>" + author + "</td>");
	     out.println("<td>" + lang + "</td>");
	     out.println("<td>" + bookcount + "</td>");
	     out.println("<td>" +available + "</td>");
	     out.println("</tr>");
	 }
   out.println("</table>");
}
catch(Exception e){
	e.printStackTrace();
}

%>
<a href="Admin.jsp">Home</a> 
<br>
 <br>
	</form>
	<button type="submit">Submit</button>
</body>
</html>