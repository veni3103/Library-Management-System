<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import ="java.sql.*,dbconnection.DBconnection" %>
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
<form action="RemoveStudent" method="post">
<%
Connection connect; 
try{
connect=DBconnection.getConnection() ;
 Statement state=connect.createStatement();
 ResultSet rs=state.executeQuery("select * from studentlist");
 out.println("<table>");
 out.println("<tr><th>Select</th><th>ID</th><th>Name</th><th>Departemnt</th><th>Year</th><th>Genter</th></tr>");
 while(rs.next()){
	 int id = rs.getInt("idnumber");
     String name = rs.getString("name");
     String dept = rs.getString("dept");
     int year = rs.getInt("year");
     String genter = rs.getString("genter");
     out.println("<tr>");
     out.println("<td><input type='checkbox' name='selectedIds' value='" + id + "'></td>");
     out.println("<td>" + id + "</td>");
     out.println("<td>" + name + "</td>");
     out.println("<td>" + dept + "</td>");
     out.println("<td>" + year + "</td>");
     out.println("<td>" + genter + "</td>");
     out.println("</tr>");
 }
 out.println("</table>");
}
catch (Exception e){
	
	    e.printStackTrace(); 
	
}

 %>
 <a href="Admin.jsp">Home</a>
 <br>
 <br>
 <button type="submit">Submit</button>
</form>
</body>
</html>