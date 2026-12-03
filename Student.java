package studentmanagement;

public class Student {
	
	private int id;
	private String name;
	private String course;
	//getter
	public int getId() {
		return id;
	}
	public String getName() {
		return name;
		
	}
	public String getCourse() {
		return course;
	}
	
	//setter
	public void setId(int id) {
		this.id = id;
		
	}
	public void setName(String name) {
		this.name = name;
		
	}
	public void setCourse(String course) {
		this.course = course;
	}
	public void display() {
		System.out.println("Student ID: " +id);
		System.out.println("Student Name: " + name);
		
		System.out.println("Student Course: " + course );
		System.out.println("--------------------------");
		
		
	}
	
	//constructor
	public Student(int id, String name,  String course) {
		this.id = id;
		this.name = name;
		this.course = course;
		
	}

}
