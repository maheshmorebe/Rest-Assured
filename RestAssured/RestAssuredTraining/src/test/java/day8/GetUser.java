package day8;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.testng.ITestContext;
import org.testng.annotations.Test;


public class GetUser {
	
	@Test
	void test_getUser(ITestContext context)
	{
		
		//int id = (int) context.getAttribute("user_id");	// This will be come from the create user request and we are getting the attribute "user_id"
						// getAttribute() returns object tyepe. so we have to convert it into int. here we are getting the attribute
		
		int id = (int) context.getSuite().getAttribute("user_id"); // make id available for all the tests at suite level
		
		String bearerToken = "71d828c30c59a922457ca827d14a62fe71e402671eec61b489da446b32e804b6";
		
		given()
			.headers("Authorization","Bearer "+bearerToken)
			.contentType("application/json")
			.pathParam("id",id)
		
		.when()
			.get("https://gorest.co.in/public/v2/users/{id}")
		
		.then()
			.statusCode(200)
			.log().all();
		
		
	}

}
