package io;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class FileCopy {

	public static void main(String[] args) {
		String inFile = "C:\\Users\\class no 406\\Desktop\\demo.py";
		String outFile = "d:\\out.txt";
		InputStream is = null; // to read data 
		OutputStream os = null; // to read data 
		
		try {
			// attempt to open a file  
			is = new FileInputStream(inFile); 
			System.out.println(inFile+" opened to read");
			os = new FileOutputStream(outFile);
			System.out.println(outFile+" opened to write");
			
			//code to read contents and copy
			int ch = -1;
			ch =is.read();
			while(ch != -1) {
				os.write((char)ch);
				ch =is.read();
			}
		} catch (FileNotFoundException e) {			
			e.printStackTrace();
		} catch (IOException e) {			
			e.printStackTrace();
		}
		
	}

}
