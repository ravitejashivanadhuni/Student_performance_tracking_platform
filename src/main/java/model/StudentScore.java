package model;

public class StudentScore {
	private int sid;
	private String date;
	private String activity;
	private int score;
	public int getSid() {
		return sid;
	}
	public void setSid(int sid) {
		this.sid = sid;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	public String getActivity() {
		return activity;
	}
	public void setActivity(String activity) {
		this.activity = activity;
	}
	public int getScore() {
		return score;
	}
	public void setScore(int score) {
		this.score = score;
	}
	public StudentScore(int sid, String date, String activity, int score) {
		super();
		this.sid = sid;
		this.date = date;
		this.activity = activity;
		this.score = score;
	}
	public StudentScore() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
}
