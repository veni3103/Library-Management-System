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
<form action="ReceiveBook" method="post">
<% 
int Id=Integer.parseInt(request.getParameter("idnumber"));
Connection con;
try{
	//System.out.println("hi");
	con=DBconnection.getConnection();
	Statement state=con.createStatement();
	ResultSet rs=state.executeQuery("select * from entrybook where studentid="+Id+";");
	out.println("<table>");
	out.println("<tr><th>Select</th><th>BookID</th><th>StudentID</th><th>Date</th></tr>");
	while(rs.next()){
		int bookid=rs.getInt("bookid");
		int studentid=rs.getInt("studentid");
		Date date=rs.getDate("dates");
		out.println("<tr>");
		out.println("<td><input type='checkbox' name='select' value='"+bookid+"'></td>");
		out.println("<td>"+bookid+"</td>");
		out.println("<td>"+studentid+"</td>");
		out.println("<td>"+date+"</td>");
		out.println("</tr>");
	}
	out.println("</table>");
	
}
catch(Exception e){
	e.printStackTrace(); 
}
%>
<input type="hidden" name="studentId" value="<%=Id%>">
<button type="submit">submit</button>
<br>
<br>
<a href="Admin.jsp">Home</a>
</form>
</body>
</html>