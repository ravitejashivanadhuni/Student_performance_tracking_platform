package service;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Registration;
import model.StudentDetails;
import model.StudentScore;
import repository.StudentRepository;

public class StudentService {
	public String studentRegistration(Registration registration) throws SQLException {
		StudentRepository repository = new StudentRepository();
		int res = repository.registerStudent(registration);
		
		String msg = "";
		if(res == 1) {
			msg = "student registration is sucessful";
		}else {
			msg = "student already registered";
		}
		return msg;
	}
	
	public String studentScoreService(StudentScore score) throws SQLException {
		StudentRepository repository = new StudentRepository();
		int res = repository.studentScoreRepostiory(score);
		
		String msg = "";
		if(res == 1) {
			msg = "student score saved successfully";
		}else {
			msg = "Student wasn't registered";
		}
		return msg;
	}
	
	public List<StudentDetails> StudentDataRetrievalService(String course , int year,int percentage, int score) {
		
		StudentRepository repository = new StudentRepository();
		return repository.extractStudentRegisteredData(course, year, percentage,score);

		
	}
}
