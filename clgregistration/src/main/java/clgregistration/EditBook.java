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
@WebServlet("/EditBook")
public class EditBook extends HttpServlet {
	private static final long serialVersionUID = 1L;
	public EditBook() {
		super();
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String name=request.getParameter("bookname");
		String aname=request.getParameter("authorname");
		int bookcount=Integer.parseInt(request.getParameter("bookcount"));
		int availablebook=Integer.parseInt(request.getParameter("availablebook"));
		int bookid=Integer.parseInt(request.getParameter("bookid"));
		String language=request.getParameter("lang");
		PrintWriter res=response.getWriter();
		Connection con;
		try {
			con = DBconnection.getConnection();
			Statement s=con.createStatement();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
