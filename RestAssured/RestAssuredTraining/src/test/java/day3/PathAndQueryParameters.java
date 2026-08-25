package day3;



import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;


// https://reqres.in/api/users?page=2&id=5


public class PathAndQueryParameters {

	@Test
	void testQueryAndPathParameters() {

			
		given()
			.header("x-api-key", "reqres_463fe533ec7f4b8a92f5dfa34b07e4ac")
			.pathParam("mypath", "users")	//path param - variable
			.queryParam("page", 2)			//query param
			.queryParam("id", 5)		//query param
		
		.when()
			.get("https://reqres.in/api/{mypath}")	//path param in url
		
		.then()
			.statusCode(200)		
			.log().all();
	
	}
	
	
}
