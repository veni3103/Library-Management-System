package clgregistration;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.Statement;

import dbconnection.DBconnection;

@WebServlet("/AddBook")
public class AddBook extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public AddBook() {
        super();
    }
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String name=request.getParameter("bookname");
		String aname=request.getParameter("authorname");
		int bookcount=Integer.parseInt(request.getParameter("bookcount"));
		int availablebook=Integer.parseInt(request.getParameter("availablebook"));
		String language=request.getParameter("lang");
		PrintWriter res=response.getWriter();
		Connection con;
		try {
			con = DBconnection.getConnection();
			Statement s=con.createStatement();
			int rs=s.executeUpdate("insert into BookDetails(name,author,language,Bookcount,Availablecount) values ('"+name+"','"+aname+"','"+language+"',"+bookcount+","+availablebook+")");
			if(rs>0) {
				response.sendRedirect("AddBook.jsp");
			}
			else {
				res.println("Hi  your registration failed");
	
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}

}
