package demo;

import java.io.IOException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
public class DataRead {
	public static void main(String[] args) throws IOException {
		File file = new File("E://java//Last.java");
		FileInputStream f1= new FileInputStream(file);
		FileWriter fw = new FileWriter("E://java/f.txt");
		FileOutputStream fi = new FileOutputStream("E://java/a.txt");
		FileReader fr = new FileReader(file);
		int count=0;
		if(file.canRead()) {
			int a = f1.read();
			while(a!=-1) {
				fi.write(a);
				fw.write((char)a);
				a=f1.read();
				
				count++;
//count a word in files				
				//count a mobile number in files
				
				
			}
		}
		
		f1.close();
		fw.close();
		System.out.println();
	}
}
