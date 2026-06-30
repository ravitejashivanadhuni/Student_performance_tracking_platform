package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import service.EmployeeService;

import java.io.IOException;

@WebServlet("/signinServlet")
public class signinServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
		System.out.println("sign in servlet triggered");
		
		String uname = request.getParameter("uname");
		String pwd = request.getParameter("pwd");
		
		
		EmployeeService service = new EmployeeService();
		boolean validationFlag = service.singinService (uname, pwd);
		
	    if (validationFlag) {

	        System.out.println("redirect to home page");

	        request.getRequestDispatcher("StudentRegistration.html")
	               .forward(request, response);

	    } else {

	        System.out.println("need to load the sign in page with error message");
	        response.setContentType("text/HTML");
	        response.getWriter().append("invalid credentails");
	        request.getRequestDispatcher("Signin.html")
	               .include(request, response);
	    }
		
	}

}
