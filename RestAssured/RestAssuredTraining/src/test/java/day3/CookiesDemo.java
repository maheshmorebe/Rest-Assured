package day3;


import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.Map;

import org.testng.annotations.Test;

import io.restassured.response.Response;


public class CookiesDemo {
	
	//@Test(priority=1)
	void testCookies() {
		
		given()
		
		.when()
			.get("https://www.google.com/")
			
		.then()
			.cookies("AEC", "AdJVEasvhaYpA0AqmfIQvvB4OvXhpjirbTinUGGznwIOPVyF_j32w2RBDQ")
			.log().all();	
	}
	
	@Test(priority=2)
	void getCookiesInfo() {
		
		
		Response response = 
				given()
				
				.when()
					.get("https://www.google.com/");
		
		// get single cookie
		//String cookie_value = response.getCookie("AEC");
		//System.out.println("Cookie value is: " + cookie_value);
		
		
		// get all cookies
		
			Map<String, String>	cookies_values = response.getCookies();
			
			for(String key : cookies_values.keySet()) {
				System.out.println("Cookie===>" + key + "     Value===> " + cookies_values.get(key));
			}
		

		
		
		
	}

}
