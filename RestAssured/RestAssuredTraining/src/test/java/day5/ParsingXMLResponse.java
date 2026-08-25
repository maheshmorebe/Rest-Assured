package day5;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.xml.XmlPath;
import io.restassured.response.Response;


public class ParsingXMLResponse {

// .toString() - used to convert the object into string format
// .asString() - used to convert the response into string format

	
	//@Test(priority = 1)
	void testXMLResponse() {
        
        // Approach 1 - Directly add validation in the then() method       
	/*	given()
			.header("User-Agent", "Mozilla/5.0")	// mimic Postman/browser
									// The request is running in the postman but not in the rest assured. So we have to mimic the request in rest assured like postman/browser
		.when()
			.get("https://www.w3schools.com/xml/simple.xml")
		.then()
			.statusCode(200)
			.header("Content-Type", "text/xml")
			.body("breakfast_menu.food[0].name", equalTo("Belgian Waffles"))
			.body("breakfast_menu.food[1].price", equalTo("$7.95"))
			.log().all();
      */
		
		// Approach 2 - Store the response in a variable and then do the validation
		
		Response resp =
				given()
				.header("User-Agent", "Mozilla/5.0")	// mimic Postman/browser
										// The request is running in the postman but not in the rest assured. So we have to mimic the request in rest assured like postman/browser
				.when()
					.get("https://www.w3schools.com/xml/simple.xml");
		
		Assert.assertEquals(resp.getStatusCode(), 200);
		Assert.assertEquals(resp.header("Content-Type"), "text/xml");
		
		String food_name = resp.xmlPath().get("breakfast_menu.food[0].name").toString(); // get the value of the name element of the first food element in the breakfast_menu element and convert it into string format
		
		System.out.println("Food name is: " + food_name);
		
		Assert.assertEquals(food_name, "Belgian Waffles");		
	}
	
	
	@Test(priority = 2)
	void testXMLResponseBody() {
				
		Response resp =
					given()
						.header("User-Agent", "Mozilla/5.0")	// mimic Postman/browser 
					.when()
			            .get("https://www.w3schools.com/xml/simple.xml");
		
		XmlPath xmlobj = new XmlPath(resp.asString());	// converts response into string format and then converts it into xml format
		
		// Verify total number of food items
		List<String>  listFood	= xmlobj.getList("breakfast_menu.food"); // get all the nodes(food elements) in the breakfast_menu element and store it in a list
		
		System.out.println("Total number of food items: " + listFood.size());
		Assert.assertEquals(listFood.size(), 5);
		
		
		// Verify the food name is present in the response or not	
		List<String> foodNames = xmlobj.getList("breakfast_menu.food.name");
		
		boolean isFoodPresent = false;
		for(String foodname: foodNames) 
		{
			if(foodname.equals("French Toast"))
			{
				isFoodPresent = true;
				break;
			}
		}
		
		Assert.assertEquals(isFoodPresent,true);	
	}
	
	
	
}
