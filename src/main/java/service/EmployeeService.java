package service;

import repository.EmployeeValidation;

public class EmployeeService {
	public void signupService(int eid, String fname, String lname, String uname,String pwd) {
		EmployeeValidation rep = new EmployeeValidation();
		String role = rep.getRole(eid);
		
		System.out.println(role);
		if(role.equals("admin")) {
			System.out.println("Employee is eligible for signup");
			int res = rep.signupRepository(eid, uname, pwd);
			System.out.println("employee signup is successful");
		}else {
			System.out.println("Employee is not eligible for signup");
		}
	}
	
	public boolean singinService(String uname, String pwd) {
		EmployeeValidation rep = new EmployeeValidation();
		boolean validationFlag = rep.validateCredentials(uname, pwd);

		return validationFlag;
	}
}
