package clgregistration;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.Date;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import dbconnection.DBconnection;
@WebServlet("/ReceiveBook")
public class ReceiveBook extends HttpServlet {
	private static final long serialVersionUID = 1L;
    public ReceiveBook() {
        super();
        // TODO Auto-generated constructor stub
    }
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	String [] str=request.getParameterValues("Select");	
	int id=Integer.parseInt(request.getParameter("studentId"));
	Connection con;
	try {
		con = DBconnection.getConnection();
		Statement state=con.createStatement();
		for(String s:str) {
			int val=Integer.parseInt(s);
			ResultSet res=state.executeQuery("Select dates from entrybook where bookid="+val +"and studentid="+id);
			Date date=res.getDate(1);
			LocalDate date1=LocalDate.now();
			LocalDate date2=date.toLocalDate();
			long datediff=ChronoUnit.DAYS.between(date1, date2);
			int fine=(int) (datediff*5);
		}
	} catch (Exception e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
	}

}
