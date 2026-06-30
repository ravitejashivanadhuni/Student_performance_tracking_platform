package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Registration;
import model.StudentDetails;
import model.StudentScore;

public class StudentRepository {
	
	public int registerStudent(Registration registration) throws SQLException {
		int res = 0;
		Connection connection = UtilityRepository.getConnection();
		
		String query = "insert into student_details values(?,?,?,?,?,?); ";

		try {
			PreparedStatement pst = connection.prepareStatement(query);
			pst.setInt(1,registration.getSid());
			pst.setString(2,registration.getsName());
			pst.setString(3,registration.getQualification());
			pst.setInt(4, registration.getaPercentage());
			pst.setString(5,registration.getCourse());
			pst.setInt(6, registration.getYear());
			
			res = pst.executeUpdate();
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			System.out.println("exception");
		}finally {
			connection.close();
		}
		return res;
	}
	
	public int studentScoreRepostiory(StudentScore score) throws SQLException {
		int res = 0;
		Connection connection = UtilityRepository.getConnection();
		
		String query = "insert into student_score values(?,?,?,?); ";

		try {
			PreparedStatement pst = connection.prepareStatement(query);
			pst.setInt(1,score.getSid());
			pst.setString(2,score.getDate());
			pst.setString(3,score.getActivity());
			pst.setInt(4, score.getScore());

			
			res = pst.executeUpdate();
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			System.out.println("exception");
		}finally {
			connection.close();
		}
		return res;
	}
	
	public List<StudentDetails> extractStudentRegisteredData(String course, int year, int percentage, int score){
		
		ResultSet rs = null;
		List<StudentDetails> students = new ArrayList<StudentDetails>();
		
		try {
			Connection connection = UtilityRepository.getConnection();
			
			String query = "select * from student_details where sid in( select sid as score from student_score where sid in(select sid from student_details where course = ? and year >= ? and academic_percentage > ?) group by sid having avg(score) > ?)";
			
			PreparedStatement pst;
			
			pst = connection.prepareStatement(query);
			
			pst.setString(1, course);
			pst.setInt(2, year);
			pst.setInt(3,percentage);
			pst.setInt(4, score);
			
			rs = pst.executeQuery();
			
			while(rs.next()) {
				StudentDetails sd = new StudentDetails(rs.getInt(1),rs.getString(2),rs.getString(3),rs.getInt(4),rs.getString(5),rs.getInt(6));
				students.add(sd);
			}
	
			connection.close();
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return students;
	}
	
}
