package day6;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

import io.restassured.matcher.RestAssuredMatchers;

public class XMLSchemaValidation {
	
	@Test
	void xmlSchemaValidation() {

		given()
			.header("Accept", "application/xml")
		.when()
			.get("https://www.w3schools.com/xml/sample.xml")

		.then()
			.contentType("text/xml")
			.assertThat().body(RestAssuredMatchers.matchesXsdInClasspath("breakfastXmlSchema.xsd")); // to validate the xml schema
																						// with the response body
		// when the response data is not according to xml schema, it will throw an exception
	}
	
	

}
