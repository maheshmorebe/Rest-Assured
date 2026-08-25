package day3;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.Map;

import org.testng.annotations.Test;

import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

public class HeadersDemo {
	

	//@Test(priority=1)
	void testHeaders() {
		
		given()
		
		.when()
			.get("https://www.google.com/")
		
		.then()
			.header("Content-Type", "text/html; charset=ISO-8859-1")
			.header("Content-Encoding", "gzip")
			.header("Server", "gws")
			.log().all();
		
	}
	
	@Test(priority=2)
	void getHeadersInfo() {
		
		
		Response response =
				given()
		
				.when()
					.get("https://www.google.com/");
     
		// single header
		String header_value = response.getHeader("Content-Type");
		System.out.println("Header value of Content-Type: " + header_value);
		
		
		// all headers
		Headers	headers_values = response.getHeaders();
		
		for(Header header: headers_values) {
			System.out.println(header.getName()+"	==>		"+header.getValue());	
		}
		
		
		
	}

}
