package clgregistration;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

//import com.student.registration.db.DBOperations;

import dbconnection.DBconnection;

/**
 * Servlet implementation class AddStudentInfo
 */
@WebServlet("/AddStudentInfo")
public class AddStudentInfo extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public AddStudentInfo() {
		super();
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String name=request.getParameter("name");
		String dept=request.getParameter("dept");
		int year=Integer.parseInt(request.getParameter("year"));
		int idNum=Integer.parseInt(request.getParameter("idnumber"));
		String genter=request.getParameter("genter");
		PrintWriter res=response.getWriter();
		Connection con;
		System.out.println("veni");
		try {
			con = DBconnection.getConnection();
			Statement s=con.createStatement();
			ResultSet reset=s.executeQuery("Select name from studentlist where idNumber="+idNum);
			if(!reset.next()) {
				int rs=s.executeUpdate("insert into studentList(name,dept,year,idNumber,genter) values ('"+name+"','"+dept+"',"+year+","+idNum+",'"+genter+"')");
				if(rs>0) {
					response.sendRedirect("AddStudent.jsp");
				}
				else {
					res.println("Hi  your registration failed");

				}
			}
			else {
				res.println("student id already have");
			}

		}catch (Exception e) {
			e.printStackTrace();
		}
	}

}
