package fileoperations;

import java.io.BufferedReader;
import java.io.FileReader;
//import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileOperation {
	public static void main(String[] args) {
		try {
			//write();
			read();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	public static void read()throws IOException{
		FileReader fileReader=new FileReader("myfile.txt");
		BufferedReader bufferedReader=new BufferedReader(fileReader);
		String line;
		while((line=bufferedReader.readLine())!=null)
			System.out.println(line);
	}
	
	public static void write() throws IOException{
//		File file=new File("myfile.txt");
//		file.createNewFile()
		FileWriter fileWriter=new FileWriter("myfile.txt", true);
		System.out.println("Enter text to save in file");
		fileWriter.append("\n"+new Scanner(System.in).nextLine());
		fileWriter.flush();
	}
}
