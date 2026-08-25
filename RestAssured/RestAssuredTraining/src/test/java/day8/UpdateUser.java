package day8;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.json.JSONObject;
import org.testng.ITestContext;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

public class UpdateUser {

	@Test
	void test_updateUser(ITestContext context) 
	{
		Faker faker = new Faker();

		JSONObject data = new JSONObject();
		
		data.put("name", faker.name().fullName());	
		data.put("gender", "Male");
		data.put("email", faker.internet().emailAddress());
		data.put("status", "active");
				
		String bearerToken = "71d828c30c59a922457ca827d14a62fe71e402671eec61b489da446b32e804b6";		
		
		//int id = (int) context.getAttribute("user_id");		// 'id' as test level attribute
		int id = (int) context.getSuite().getAttribute("user_id"); // make id available for all the tests at suite level

		given()
			.headers("Authorization","Bearer "+bearerToken)
			.contentType("application/json")
			.body(data.toString())
			.pathParam("id",id)
			
		.when()
			.put("https://gorest.co.in/public/v2/users/{id}")
		
		.then()
			.statusCode(200)
			.log().all();
		

	}
}
