package day4;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;


public class ParsingJSONResponseData {

	//@Test(priority = 1)
	void testJSONResponse() {
		
		// Approach 1 - Directly add validation in the then() method
				// we can add limited validations in this approach. Not so useful
	/*	given()
			.contentType(ContentType.JSON)	// when we are using contentType in given section, we have to write ContentType.JSON

		.when()
			.get("http://localhost:3000/store")
		.then()
			.header("Content-Type", "application/json") // when we are using contentType in then section, we have to write Content-Type
			.statusCode(200)
			.body("book[5].title", equalTo("Sapiens: A Brief History of Humankind"));
	*/
		
		// Approach 2 - Store the response in a variable and then do the validation
				// we can add more validations in this approach. More useful
				// If we have complex json data, this approach is more useful. We can parse the json data and get the values and do the validation.
		
		Response res =
				given()
					.contentType(ContentType.JSON)	
		
				.when()
					.get("http://localhost:3000/store");
				
		Assert.assertEquals(res.getStatusCode(), 200);		// validation 1
		Assert.assertEquals(res.header("Content-Type"), "application/json");	// validation 2
		
		Object bookTitle_obj	= res.jsonPath().get("book[5].title");	// it will return the object type of the value
		String bookTitle = bookTitle_obj.toString();	// convert the object type to string type
		
		Assert.assertEquals(bookTitle, "Sapiens: A Brief History of Humankind");	// validation 3
		
		
	}
	
// If the order of the searching element gets changed then the above approach will not work.
//So we can use the below approach to get the value of the searching element without considering the order of the elements in the json response data.
	// it is used for the complex and dynamically changing json response data.

	
	@Test(priority = 2)
	void testJSONResponseBodyData() {
		

		Response res =
				given()
					.contentType(ContentType.JSON)
		
				.when()
					.get("http://localhost:3000/store");
				
	
		// JSONObject class - to parse the entire json response data. It is present in org.json package.
		
		JSONObject jsonObj = new JSONObject(res.asString()); // convert the response to string format and then pass it to the JSONObject constructor to parse the json data.
								// to traverse through the entire json response, we have to convert it into string format
		
		/*for(int i=0; i<jsonObj.getJSONArray("book").length(); i++) 
		{	
			String bookTitle =	jsonObj.getJSONArray("book").getJSONObject(i).get("title").toString();
			System.out.println(bookTitle);
		}*/
		
		/*boolean status = false;
		
		for(int i=0; i<jsonObj.getJSONArray("book").length(); i++) 
		{	
			String bookTitle =	jsonObj.getJSONArray("book").getJSONObject(i).get("title").toString();
			
			if (bookTitle.equals("Sapiens: A Brief History of Humankind")) {
				status = true;
				break;
			}
		}
		
		Assert.assertEquals(status, true);	// validation 4
		*/
		
		int totalPrice = 0;
		
		for(int i=0; i<jsonObj.getJSONArray("book").length(); i++) 
		{	
			int price = (int) jsonObj.getJSONArray("book").getJSONObject(i).get("price");
			totalPrice=totalPrice+price;
		}
		System.out.println("Total Price of all the books: "+totalPrice);
		Assert.assertEquals(totalPrice, 2942);	// validation 5
		
		
	}
}
