package com.acme.www;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;

/**
 * @author josel.rojas
 *
 */
public class ConnectToInternet {

	private static final String FLOWERS_FEED = 
			"https://services.hanselandpetal.com/feeds/flowers.xml";
	
	public static void main(String[] args) throws IOException {
			
		InputStream is = null; 
		BufferedInputStream bs = null;
		
		try {
		
			URL url = new URL(FLOWERS_FEED);
			is = url.openStream();
			bs = new BufferedInputStream(is);
			
			StringBuilder sb = new StringBuilder();
			
			while(true) {
				//If there are data, the method read returns a numeric value that represents a single character 
				//from the stream. If it's unsuccessful it returns -1
				int data = bs.read();
				
				if(data == -1) {
					break;
				} else {
					sb.append((char)data);
				}
			}
			
			System.out.println(String.format("%s", sb.toString()));
			
		} catch(IOException e) {
			e.printStackTrace();
		} finally {
			if(null != is) {
				is.close();
			}
			
			if(null != bs) {
				bs.close();
			}
		}
	}
}
