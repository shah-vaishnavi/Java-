package io;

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

public class FileCopyUsingReader {

	public static void main(String[] args) {
		String inFile = "C:\\Users\\class no 406\\Desktop\\demo.py";
		String outFile = "d:\\out-writer.txt";
		Reader r = null; // to read data 
		Writer w = null; // to read data 
		
		try {
			// attempt to open a file  
			r = new FileReader(inFile); 
			System.out.println(inFile+" opened to read");
			w = new FileWriter(outFile);
			System.out.println(outFile+" opened to write");
			
			//code to read contents and copy
			int ch = -1;
			ch =r.read();
			while(ch != -1) {
				w.write((char)ch);
				ch =r.read();
			}
			w.flush();
		} catch (FileNotFoundException e) {			
			e.printStackTrace();
		} catch (IOException e) {			
			e.printStackTrace();
		}
		
	}

}
