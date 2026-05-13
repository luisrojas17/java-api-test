package com.acme.www;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;

/**
 * This class contains methods to solve the problem "REST API: Capital City by HackerRank."
 * 
 * @author josel.rojas
 *
 */
public class RestAPI {
	
	public static final String ENDPOINT = "https://jsonmock.hackerrank.com/api/countries?name=%s";
	//https://jsonmock.hackerrank.com/api/countries
	
	// Check how to build MockServer in postman
	//public static final String ENDPOINT = "https://7119e6df-fb15-46f5-9ba5-90dfa7228f87.mock.pstmn.io/api/countries?name=%s";

	public static String getCapitalCity(String country) {
				
		String capital = "";
		
		if(null != country) {
						
			try {
				
				String url = String.format(ENDPOINT, country);
				
				System.out.println("Querying country: " + country + " in: " + url);
				
				URL endpoint = new URL(url);
				
				URLConnection conn = endpoint.openConnection();
				
				try (BufferedReader buffer = new BufferedReader(new InputStreamReader(conn.getInputStream()))){
				
					StringBuilder sb = new StringBuilder();
					String line;
					while((line = buffer.readLine()) != null) {
						
						sb.append(line); 
					}
					
					String response = sb.toString();
					
					System.out.println("The response was: " + sb.toString());
					
					if(response.indexOf(country) != -1) {
						
						System.out.println("Country was found in the response...");
						
						//int index = response.lastIndexOf("\"capital\"");
						// Get substring from capital string up to at the end.
						int index = response.indexOf("\"capital\"");
						System.out.println("Index: " + index);
						
						if(index != -1) {
						
							response = response.substring(index, response.length() -1);
							System.out.println("From field capital: " + response);
							
							// Get each json field
							String[] array = response.split(",");
							
							// Slice json field capital to get just the value.
							capital = array[0].split(":")[1];
							
							if(null != capital) {
								capital = capital.replace("\"", "");
							}
													
						}						
						
						System.out.println("Capital: " + capital);
						
					} else {
					
						capital = "-1";
						
					}	
					
				}
				
			} catch (Exception e) {
				System.err.println("Error: " + e);
			}
			
		}
		
		return capital;
	}
	
	public static void main(String... args) {
		String country = "Afghanistan";
		//String country = "Oceania";
		System.out.println("The capital is: " + RestAPI.getCapitalCity(country));
	}
}
