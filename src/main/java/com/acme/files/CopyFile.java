package com.acme.files;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

/**
 * @author josel.rojas
 *
 */
public class CopyFile {
	
	public static void main(String[] args) {
		
		CopyFile cf = new CopyFile();
		cf.copyFileWithOldAPI();
		cf.copyFileWithNewAPI();
	}
	
	/**
	 * All Java versions.
	 */
	public void copyFileWithOldAPI() {
		String sourceFile = "files/ErrorCode-Inspiron15R.txt";
		String targetFile = "files/targetFileWithOlderAPI.txt";
		
		//We using the try-with-resources syntax which, was introduced in Java 7. This syntax is not available
		//in Android, depending on which version of Android you're coding for. And if you're working with an 
		//older version of Java.
		//Whenever you declare objects within the parentheses after the try keywork, that means that these objects
		//implement a method named close, or to be more accurate, they implement an interface named AutoCloseable.
		//All of these objects need to be closed before you finish what you�re up to. By instantiating the objects here, 
		//I'll allow the Java Runtime to call the close methods for me.
		//In this case, we will create a three closeable objects
		try(
				FileReader fr = new FileReader(sourceFile);
				BufferedReader br = new BufferedReader(fr);
				FileWriter fw = new FileWriter(targetFile);
				){
			
			//infinitive loop
			while(true) {
				
				String line = br.readLine();
				
				if(null == line) {
					break;
				} else {
					fw.write(String.format("%s%n", line));
				}
			}
			
			System.out.println("File copied with old API!!!");
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * From Java 7.
	 */
	public void copyFileWithNewAPI() {
		
		/**
		 * In Java 7, a new IO library (added in API NIO) was introduced. But, unfortunately, at least at this point,
		 * it has not been implemented for Android.
		 */
		
		Path sourceFile = Paths.get("files", "ErrorCode-Inspiron15R.txt");
		Path targetFile = Paths.get("files", "targetFileWithNewAPI.txt");
		
		try {
			Files.copy(sourceFile, targetFile, StandardCopyOption.REPLACE_EXISTING);
		
			System.out.println("File copied with new API!!!");
		} catch(IOException ioe) {
			ioe.printStackTrace();
		}
				
	}
}
