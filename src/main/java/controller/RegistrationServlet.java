package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Registration;
import service.StudentService;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/RegistrationServlet")
public class RegistrationServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String msg = "";
		
		int sid = Integer.parseInt(request.getParameter("sid"));
		String sName = request.getParameter("sname");
		String qualification = request.getParameter("qualification");
		int aPercentage = Integer.parseInt(request.getParameter("apercentage"));
		String Course = request.getParameter("course");
		int year = Integer.parseInt(request.getParameter("year"));
		
		Registration registration = new Registration(sid,sName,qualification,aPercentage,Course,year);
		
		StudentService service = new StudentService();
		try {
			msg = service.studentRegistration(registration);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		response.setContentType("text/HTML");
		response.getWriter().append(msg);
		request.getRequestDispatcher("StudentRegistration.html").include(request,response);
	}

}
