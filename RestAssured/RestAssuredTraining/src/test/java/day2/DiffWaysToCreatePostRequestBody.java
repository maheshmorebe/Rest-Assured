package day2;

import org.json.JSONObject;
import org.json.JSONTokener;
import  org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.HashMap;

/*	
 * 1. Post request body using HashMap - suitable for small set of data
	2. Post request body using org.json
	3. Post request body using POJO (Plain Old Java Object )
	4. Post request body using an external JSON file

*/


public class DiffWaysToCreatePostRequestBody {

	String id;
	
// 1. Post request body using HashMap	
	@Test(priority=1)
	void testPostRequestUsingHashMap() {

		HashMap data = new HashMap();
		data.put("name", "Mahesh");
		data.put("location", "India");
		data.put("phone", "1234567890");
		
		String courseArr[] = {"Java", "Python"};
		data.put("courses", courseArr);
		
		Response response =
			given()
				.contentType("application/json")
				.body(data)
					
			.when()
				.post("http://localhost:3000/students")
			.then()
				.statusCode(201)
				.body("name", equalTo("Mahesh"))
				.body("location", equalTo("India"))
				.body("phone", equalTo("1234567890"))
				.body("courses[0]", equalTo("Java"))
				.body("courses[1]", equalTo("Python"))
				.headers("Content-Type", "application/json")
				.extract().response();			// extracting the response after validation of the response

		id	= response.jsonPath().getString("id");	// extracting the id from the response and storing it in a variable	

		System.out.println("ID is: " + id);
	}
	
	
//	2. Post request body using org.json
	@Test(priority=2)
	void testPostRequestUsingJsonLibrary() {

		JSONObject data = new JSONObject();
		
		data.put("name", "Mahesh");
		data.put("location", "India");
		data.put("phone", "1234567890");
		
		String courseArr[] = {"Java", "Python"};
		data.put("courses", courseArr);
		
		Response response =
			given()
				.contentType("application/json")
				.body(data.toString())			// for org.json library, we need to convert the object into string using toString() method
					
			.when()
				.post("http://localhost:3000/students")
				
			.then()
				.statusCode(201)
				.body("name", equalTo("Mahesh"))
				.body("location", equalTo("India"))
				.body("phone", equalTo("1234567890"))
				.body("courses[0]", equalTo("Java"))
				.body("courses[1]", equalTo("Python"))
				.headers("Content-Type", "application/json")
				.extract().response();			// extracting the response after validation of the response

		id	= response.jsonPath().getString("id");	// extracting the id from the response and storing it in a variable	

		System.out.println("ID is: " + id);
	}

	
//	3. Post request body using POJO (Plain Old Java Object )
	@Test(priority=3)
	void testPostRequestUsingPOJO() {

		POJO_PostRequest data = new POJO_PostRequest();
		
		data.setName("Yogesh");
		data.setLocation("Maharashtra");
		data.setPhone("9876543210");

        String courseArr[] = {"Java", "Python"};
        data.setCourses(courseArr);
		
		Response response =
			given()
				.contentType("application/json")
				.body(data)		// for POJO, we can directly pass the object in the body and RestAssured will automatically convert it into JSON format
					
			.when()
				.post("http://localhost:3000/students")
				
			.then()
				.statusCode(201)
				.body("name", equalTo("Yogesh"))
				.body("location", equalTo("Maharashtra"))
				.body("phone", equalTo("9876543210"))
				.body("courses[0]", equalTo("Java"))
				.body("courses[1]", equalTo("Python"))
				.headers("Content-Type", "application/json")
				.extract().response();			// extracting the response after validation of the response

		id	= response.jsonPath().getString("id");	// extracting the id from the response and storing it in a variable	

		System.out.println("ID is: " + id);
	}


//	4. Post request body using an external JSON file
	@Test(priority=4)
	void testPostRequestUsingExternalJSONFile() throws FileNotFoundException {

		File file = new File(".\\body.json");	// creating a file object and passing the path of the JSON file

		FileReader fr = new FileReader(file);	// creating a FileReader object and passing the file object to read the file
		
		JSONTokener jt = new JSONTokener(fr);
		
		JSONObject data = new JSONObject(jt);	// creating a JSONObject object and passing the JSONTokener object to read the JSON data from the file
			
		Response response =
			given()
				.contentType("application/json")
				.body(data.toString())	
					
			.when()
				.post("http://localhost:3000/students")
				
			.then()
				.statusCode(201)
				.body("name", equalTo("Pinu"))
				.body("location", equalTo("Australia"))
				.body("phone", equalTo("12345"))
				.body("courses[0]", equalTo("C++"))
				.body("courses[1]", equalTo("NodeJS"))
				.headers("Content-Type", "application/json")
				.extract().response();			// extracting the response after validation of the response

		id	= response.jsonPath().getString("id");	// extracting the id from the response and storing it in a variable	

		System.out.println("ID is: " + id);
	}
	
	
	
	@Test(priority=5)
	void testDeleteRequest() {
		
		given()
		
		.when()
			.delete("http://localhost:3000/students/"+id)
		
		.then()
			.statusCode(200);
	}
	
}
