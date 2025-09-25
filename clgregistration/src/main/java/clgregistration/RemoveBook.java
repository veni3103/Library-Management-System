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
@WebServlet("/RemoveBook")
public class RemoveBook extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public RemoveBook() {
        super();
    }

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String [] values=request.getParameterValues("selectedIds");
		Connection con;
		try {
			con = DBconnection.getConnection();
			Statement state=con.createStatement();
			PrintWriter res=response.getWriter();
			for(String str:values) {
				int val=Integer.parseInt(str);
				ResultSet rs=state.executeQuery("delete from bookdetails where bookid="+val+";");
				res.println("request successful ");
				response.sendRedirect("Admin.jsp");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}

}
