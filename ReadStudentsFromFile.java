package io;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;

public class ReadStudentsFromFile {

	public static void main(String[] args) {
		Collection<Student> stud = new ArrayList<Student>();
		try {
			readStudents(stud, "d:\\student.dat");
		
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	
		//print all students 
		for(Student s : stud) {
			System.out.println(s);
		}	

	}
	
	static void readStudents(Collection<Student> stud, String fileName) throws IOException {
		DataInputStream dis = new DataInputStream(new FileInputStream(fileName));
		int i =0;
		while(true) {
			Student s = null;
			int roll = dis.readInt();
			String name = dis.readUTF();
			double marks = dis.readDouble();
			
			s = new Student(roll, name, marks);
			//System.out.println(s);
			stud.add(s);
		}
	}
	
	
	

}
