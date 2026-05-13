package com.acme.sockets;

import java.io.BufferedInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/**
 * @author josel.rojas
 * 
 * https://www3.ntu.edu.sg/home/ehchua/programming/java/j5b_io.html
 *
 */
public class TestServerSocket {

	public static final int PORT = 18080;
	
	private ServerSocket ss;
	
	public void start() {
		
		try {
			
			ss = new ServerSocket(PORT);
			
			ByteOrder bo = ByteOrder.nativeOrder();
			System.out.println("ByteOrder: " + bo.toString());
			
			System.out.println("Default charset: " + Charset.defaultCharset().displayName());
			
			StringBuilder sb = null;
			int inputLine;
			String response;
			String client;
			while(true) {
				
				System.out.println("Waiting connections...");
				
				Socket sc = ss.accept();
				client = "[" +sc.getInetAddress() + ", " + sc.getPort() + "]";
				
				// Java on your platform may instead default to using a different character encoding, 
				// picking it up from a system setting – and then messing up Java code that does network communication, 
				// for which the better default is UTF-8. For example, Microsoft Windows has a non-standard 
				//encoding called CP-1252, and for Java programs running on Windows, this may be the default. 
				System.out.println("\tConnection to " + client + " established.");
				
				BufferedInputStream in = new BufferedInputStream(sc.getInputStream());
				//DataInputStream in = new DataInputStream(sc.getInputStream());
				
				sb = new StringBuilder();
					
				System.out.println("\tReceiving request...");
				
				while((inputLine = in.read()) != -1) {
					sb.append((char) inputLine);
				}
				
				System.out.println("\tRequest received from " + client + ":\n\t" + sb.toString());
				System.out.println("\tSending response message to " + client + "...");
					
				response = "Your message was received and its length was " + sb.length() + " bytes.";
						
				//OutputStream out1 = sc.getOutputStream();
				//out1.write(response.getBytes());
				DataOutputStream out = new DataOutputStream(sc.getOutputStream());
				out.writeBytes(response);
					
				System.out.println("Response sent.");
					
				in.close();
				out.close();
				sc.close();
				
				System.out.println("Connection with " + client + " was closed.\n");
				
			}
			
		} catch(IOException ioe) {
			
			ioe.printStackTrace();
			
		} finally {
			
			try {
				
				ss.close();
				
			} catch (IOException e) {
				e.printStackTrace();
			}
			
		}
		
	}
	
	public static void main(String... args) {
		TestServerSocket tss = new TestServerSocket();
		tss.start();
	}
}
