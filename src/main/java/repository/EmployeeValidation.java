package repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class EmployeeValidation {
	public String getRole(int eid) {
		String role = "";
		try {
			//registering the driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc","root","Bunty_244");
			
			String query = "select role from employeee where eid = ?";
			
			PreparedStatement st = con.prepareStatement(query);
			
			st.setInt(1, eid);
			
			
			ResultSet rs = st.executeQuery();
			
			while(rs.next()) {
				role = rs.getString(1);
			}
			
			con.close();
			
//			System.out.println("insert successful");
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return role;
	}
	public int signupRepository(int eid, String uName, String pwd) {
		int res = 0;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc","root","Bunty_244");
			
			String query = "insert into employee_credentials values(?,?,?)";
			
			PreparedStatement pst = con.prepareStatement(query);
			
			pst.setInt(1,eid);
			pst.setString(2,uName);
			pst.setString(3, pwd);
			
			res = pst.executeUpdate();
			
			con.close();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return res;
	}
	
	public boolean validateCredentials(String uname, String pwd) {
		boolean validationFlag = false;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc","root","Bunty_244");
			
			String query = "Select * from employee_credentials where username = ? and password = ?";
			
			PreparedStatement pst = con.prepareStatement(query);
			pst.setString(1, uname);
			pst.setString(2,pwd);
			
			ResultSet rs = pst.executeQuery();
			while(rs.next()) {
				validationFlag = true;
			}
			con.close();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return validationFlag;
	}
	
}
