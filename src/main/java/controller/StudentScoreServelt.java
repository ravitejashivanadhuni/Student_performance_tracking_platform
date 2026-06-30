package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.StudentScore;
import service.StudentService;

import java.io.IOException;


@WebServlet("/StudentScoreServelt")
public class StudentScoreServelt extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
		String msg = "";
		
		int sid = Integer.parseInt(request.getParameter("sid"));
		String date = request.getParameter("Date");
		String activity = request.getParameter("activtiy");
		int score = Integer.parseInt(request.getParameter("score"));
		
		StudentScore sc = new StudentScore(sid,date,activity,score);
		
		StudentService service = new StudentService();
		try {
			msg = service.studentScoreService(sc);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		response.setContentType("text/HTML");
		response.getWriter().append(msg);
		request.getRequestDispatcher("StudentScore.html").include(request,response);
	}

}
