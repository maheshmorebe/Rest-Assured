package day3;


import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

public class LoggingDemo {

	
	@Test
	void testLogs() {
		
		given()
			.header("x-api-key", "reqres_463fe533ec7f4b8a92f5dfa34b07e4ac")	
           
		.when()
            .get("https://reqres.in/api/users?page=2")
            
        .then()
        	//.log().headers();	// gives all headers in response
			//.log().body();		// gives only body/output in response
			//.log().cookies();	// gives all cookies in response
			.log().all();		// gives all info in response
	}
	
	
}
