import java.io.*;

class Student{
	int studentId;
	String studentName;

	static String collegeName="anna university";

	
	Student(int id,String name){
		studentId=id;
		studentName=name;
	}
	static void displaycollege(){
		System.out.println("collegeName"+collegeName);
	}
	void display(){
		
		System.out.println("Student Id :" + studentId);
		System.out.println("Student Name:"+ studentName);
		System.out.println("college name :" + collegeName);
		System.out.println("-------------------------------------");
		
	}
}

class college{
	public static void main(String []args){
		Student s1=new Student(101,"irshath");
		Student s2=new Student(102,"anas");
		Student s3=new Student(103,"rashid");
		
		Student.displaycollege();
		s1.display();
		s2.display();
		s3.display();
	}
}
