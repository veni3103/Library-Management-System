package clgregistration;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

//import com.student.registration.db.DBOperations;

import dbconnection.DBconnection;


@WebServlet("/Login")
public class Loginservlet extends HttpServlet {
	private static final long serialVersionUID = 1L;


	public Loginservlet() {
		super();
	}
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String name=request.getParameter("name");
		String password=request.getParameter("password");
		String email=request.getParameter("email");
		PrintWriter res=response.getWriter();
		try {
			Connection connect=DBconnection.getConnection();
			Statement state=connect.createStatement();
			ResultSet val=state.executeQuery("Select name from admin where email='"+email+"' and password='"+password+"'");
			if(val.next()) 
			{
				/*HttpSession session = request.getSession();
				session.setAttribute("username", email);
				session.setAttribute("userid", id);*/
					response.sendRedirect("Admin.jsp");
			}
			else {
				res.println("<script>alert('Invalid input')</script>");
				response.sendRedirect("index.jsp");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
