package model;

/**
 * 
 */
public class Registration {
	private int sid;
	private String sName;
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
	public String getsName() {
		return sName;
	}
	public void setsName(String sName) {
		this.sName = sName;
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
	public Registration(int sid, String sName, String qualification, int aPercentage, String course, int year) {
		super();
		this.sid = sid;
		this.sName = sName;
		this.qualification = qualification;
		this.aPercentage = aPercentage;
		this.course = course;
		this.year = year;
	}
	public Registration() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
}
