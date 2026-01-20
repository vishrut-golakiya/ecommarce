package demo;

import java.io.File;
import java.io.FileOutputStream;

import java.io.FileWriter;
import java.io.IOException;

public class DataWrite {
	public static void main(String[] args) throws IOException {
		File file =new File("E:\\java\\f.txt");
		FileWriter f1 = new  FileWriter(file);

		f1.write("sunny");
		
		f1.close();
		
		FileOutputStream f3 = new FileOutputStream(file);
		String s= "ram";
		
		f3.write(s.getBytes());
	
	}
}
