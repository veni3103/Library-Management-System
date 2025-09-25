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

import dbconnection.DBconnection;
@WebServlet("/EditStudent")
public class EditStudent extends HttpServlet {
	private static final long serialVersionUID = 1L;
	public EditStudent() {
		super();
	}
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String name=request.getParameter("name");
		String dept=request.getParameter("dept");
		String y=request.getParameter("year");
		int idNum=Integer.parseInt(request.getParameter("idnumber"));
		PrintWriter res=response.getWriter();
		Connection con;
		try {
			con=DBconnection.getConnection();
			Statement s=con.createStatement();
			ResultSet reset=s.executeQuery("Select name from studentlist where idNumber="+idNum);
			if(!reset.next()) {
				String data="update studentList set";
				if(name!=null){
					int val=s.executeUpdate("update studentList set name="+name+"where idnumber="+idNum+";");
				}
				if(dept!=null){
					int val=s.executeUpdate("update studentList set dept="+dept+"where idnumber="+idNum+";");
				}
				if(y!=null){
					int year=Integer.parseInt(y);
					int val=s.executeUpdate("update studentList set year="+year+"where idnumber="+idNum+";");
				}
			}
			else {
				res.println("wrong idnumber");
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
