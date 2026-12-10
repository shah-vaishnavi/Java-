package io;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class StudentClient1 {

	public static void main(String[] args) {
		Student stud[] = new Student[5];
//		stud[0] = new Student(1, "Amit", 80);
//		stud[1] = new Student(2, "Chtetan", 80);
//		stud[2] = new Student(5, "Mohit", 80);
//		stud[3] = new Student(11, "Joe", 80);
//		stud[4] = new Student(17, "Meenal", 80);
//		
//		//print all students 
//		for(Student s : stud) {
//			System.out.println(s);
//		}	
		
		try {
			//writeStudents(stud, "d:\\student.dat");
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

	private static void writeStudents(Student[] stud, String fileName) throws IOException {
		FileOutputStream fos = null;
		DataOutputStream dos = null;
		
		fos = new FileOutputStream(fileName);
		dos = new DataOutputStream(fos); //filtrered 
		
		//write each object to file
		for(Student s : stud) {
			dos.writeInt(s.roll);
			dos.writeUTF(s.name);
			dos.writeDouble(s.marks);
		}
		dos.close();
		//fos.close();		
	}
	static void readStudents(Student[] stud, String fileName) throws IOException {
		DataInputStream dis = new DataInputStream(new FileInputStream(fileName));
		int i =0;
		while(true) {
			Student s = null;
			int roll = dis.readInt();
			String name = dis.readUTF();
			double marks = dis.readDouble();
			
			s = new Student(roll, name, marks);
			//System.out.println(s);
			stud[i++] = s;
		}
	}
	
	
	

}
