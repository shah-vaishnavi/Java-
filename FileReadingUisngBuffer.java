package io;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;

public class FileReadingUisngBuffer {

	public static void main(String[] args) {
		String inFile = "C:\\Users\\class no 406\\Desktop\\demo.py";
		File f = new File(inFile);
		Reader r = null; // to read data 
		
		try {
			// attempt to open a file  
			r = new FileReader(f); 
			System.out.println(inFile+" opened to read");
			
			//code to read contents and copy
			int nchar = -1;
			char buffer[] = new char[5];
			nchar =r.read(buffer);
			while(nchar != -1) {
				printdata(buffer, nchar);
				//System.out.print(buffer);
				System.out.println("############ nchar = "+nchar );
				nchar =r.read(buffer);
			}
			//w.flush();
		} catch (FileNotFoundException e) {			
			e.printStackTrace();
		} catch (IOException e) {			
			e.printStackTrace();
		}
		
	}

	private static void printdata(char[] buffer, int nchar) {
		for(int i=0; i<nchar;i++)
			System.out.print(buffer[i]);
		
	}

}
