package model;

public class StudentDetails {
	private int sid;
	private String sname;
	private String qualification;
	private int aPercentage;
	private String course;
	private int year;
	public int getSid() {
		return sid;
	}
	public void setSid(int sid) {
		this.sid = sid;
	}
	public String getSname() {
		return sname;
	}
	public void setSname(String sname) {
		this.sname = sname;
	}
	public String getQualification() {
		return qualification;
	}
	public void setQualification(String qualification) {
		this.qualification = qualification;
	}
	public int getaPercentage() {
		return aPercentage;
	}
	public void setaPercentage(int aPercentage) {
		this.aPercentage = aPercentage;
	}
	public String getCourse() {
		return course;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	public int getYear() {
		return year;
	}
	public void setYear(int year) {
		this.year = year;
	}
	public StudentDetails(int sid, String sname, String qualification, int aPercentage, String course,int year) {
		super();
		this.sid = sid;
		this.sname = sname;
		this.qualification = qualification;
		this.aPercentage = aPercentage;
		this.course = course;
		this.year = year;
	}
	public StudentDetails() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "StudentDetails [sid=" + sid + ", sname=" + sname + ", qualification=" + qualification + ", aPercentage="
				+ aPercentage + ", course=" + course + ", year=" + year + "]";
	}

	
}
