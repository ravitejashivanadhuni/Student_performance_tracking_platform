package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.StudentDetails;
import service.StudentService;

import java.io.IOException;
import java.util.List;

@WebServlet("/StudentDataRetrieval")
public class StudentDataRetrieval extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String course = request.getParameter("course");
		int year = Integer.parseInt(request.getParameter("year"));
		int percentage = Integer.parseInt(request.getParameter("percentage"));
		int score = Integer.parseInt(request.getParameter("score"));
		
		StudentService service = new StudentService();
		List<StudentDetails> students = service.StudentDataRetrievalService(course, year, percentage, score);
		System.out.println(students);
		
		request.setAttribute("studentdata", students);
		request.getRequestDispatcher("StudentData.jsp").forward(request, response);
	}

}
