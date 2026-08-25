package day8;


import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.json.JSONObject;
import org.testng.ITestContext;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import io.restassured.response.Response;

public class CreateUser {
	
	@Test
	void test_createUser(ITestContext context) {		// ITestContext used to pass an id variable to other tests
		
		Faker faker = new Faker();
		
		JSONObject data = new JSONObject();
		
		data.put("name", faker.name().fullName());
		data.put("gender", "male");
		data.put("email", faker.internet().emailAddress());
		data.put("status", "inactive");

		System.out.println("Request: "+data.toString());

		
		String bearerToken = "71d828c30c59a922457ca827d14a62fe71e402671eec61b489da446b32e804b6";		
		
		Response response = 
			    given()
			        .headers("Authorization","Bearer "+bearerToken)
			        .contentType("application/json")
			        .body(data.toString())
			    .when()
			        .post("https://gorest.co.in/public/v2/users");
		
			System.out.println("Response: " + response.asString());

		int id = response.jsonPath().getInt("id"); // used to extract the generated id from the response
		System.out.println("Generated id: "+id);
		
		//context.setAttribute("user_id", id);	// used to set the generated id to 'user_id' to make it available to other tests
								// After generating id, we are creating a global variable
								// here we are setting the attribute
							// this is available only within the 'test'. 'test' level attribute
	
		context.getSuite().setAttribute("user_id", id); // this will make 'id' as a suite-level attribute. it will be available in all the tests inside that suite. 
		
	}

}
