package day1;

import  org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;

public class HttpRequests {
	
	int id;

	@Test(priority = 1)
	void getUsers() {
		
		given()
			.header("x-api-key", "reqres_463fe533ec7f4b8a92f5dfa34b07e4ac")
			.header("Content-Type", "application/json")
		.when()
			.get("https://reqres.in/api/users?page=2")
		
		.then()
				.statusCode(200)
				.body("page", equalTo(2))
				.log().all();
		
	}
	
	
	@Test(priority = 2)
	void createUser() {

		HashMap data = new HashMap();	
		data.put("name", "Morpheus");
		data.put("job", "Leader");
		
		id = given()
				.header("x-api-key", "reqres_463fe533ec7f4b8a92f5dfa34b07e4ac")
				.contentType("application/json")
				.body(data)
		
			.when()
				.post("https://reqres.in/api/users")
				.jsonPath().getInt("id");
			
		//.then()
		//	.statusCode(201)
		//	.log().all();
	}
	
	
	@Test(priority = 3, dependsOnMethods = {"createUser"})
	void updateUser() {
		
		HashMap data = new HashMap();	
		data.put("name", "Morpheus");
		data.put("job", "Teacher");
		
		given()
				.header("x-api-key", "reqres_463fe533ec7f4b8a92f5dfa34b07e4ac")
				.contentType("application/json")
				.body(data)
		.when()
			.put("https://reqres.in/api/users/"+id)
		
		.then()
        	.statusCode(200)
        	.log().all();
		
	}
	
	@Test(priority = 4, dependsOnMethods = {"createUser"})
	void deleteUser() {
		
		given()
            .header("x-api-key", "reqres_463fe533ec7f4b8a92f5dfa34b07e4ac")
          
       .when()
			.delete("https://reqres.in/api/users/" + id)

		.then()
			.statusCode(204)
			.log().all();
		
	}
	
}
