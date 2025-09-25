package clgregistration;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.Date;
import java.sql.ResultSet;
import java.sql.Statement;

import dbconnection.DBconnection;

@WebServlet("/Bookentry")
public class Bookentry extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public Bookentry() {
        super();
    }

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int studentid=Integer.parseInt(request.getParameter("Studentid"));
		int bookid=Integer.parseInt(request.getParameter("bookid"));
		Date date=Date.valueOf(request.getParameter("date"));	
		PrintWriter res=response.getWriter();
		Connection con;
		try {
			con=DBconnection.getConnection();
			Statement state=con.createStatement();
			int rs=state.executeUpdate("insert into EntryBook(StudentId,BookID,Dates) values("+studentid+","+bookid+",'"+date+"')");
			if(rs>0) 
			{
				int update=state.executeUpdate(" update bookdetails set availablecount=availablecount-1 where bookid="+bookid+";");
				response.getWriter().println("<script>alert('book added')</script>");
				response.sendRedirect("EntryBook.jsp");
				
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}

}
