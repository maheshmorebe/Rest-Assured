package day6;

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

// JSON is the light weight data interchange format which is easy for humans to read and write and easy for machines to parse and generate. 
//JSON is a text format that is completely language independent but uses conventions that are familiar to programmers of the C-family of languages, including C, C++, C#, Java, JavaScript, Perl, Python, and many others. 
//These properties make JSON an ideal data interchange language.

// we dont need to convert JSON data to POJO and POJO to JSON data manually. In RestAssured, this process is done automatically. But in this example, we are doing this manually to understand the process of serialization and deserialization.


// we are using jackson library to convert JSON data to POJO and POJO to JSON data.
	//and 'ObjectMapper' class is used for this purpose


public class SerializationDeserialization {

//	@Test
	void convertPojoToJson() throws JsonProcessingException {

		// Created object using POJO class
		Student studObj = new Student();
		
		studObj.setName("John");
		studObj.setLocation("USA");
		studObj.setPhone("1234567890");
		
		String[] coursesArr = {"Java", "Python"};
		studObj.setCourses(coursesArr);
		
		// Convert POJO object to JSON object		
		ObjectMapper objMapper = new ObjectMapper();
		String jsonData = objMapper.writerWithDefaultPrettyPrinter().writeValueAsString(studObj);
		
		System.out.println(jsonData);
		
	}
	
	
	@Test
	void convertJsonToPojo() throws JsonProcessingException {
		
		String jsonData = "{\r\n"							// we are passing the JSON data (double quoted data) as a string format 
				+ "  \"name\" : \"John\",\r\n"
				+ "  \"location\" : \"USA\",\r\n"
				+ "  \"phone\" : \"1234567890\",\r\n"
				+ "  \"courses\" : [ \"Java\", \"Python\" ]\r\n"
				+ "}";
		
		
		// convert JSON data to POJO object
		ObjectMapper objMapper = new ObjectMapper();
		
		Student studObj = objMapper.readValue(jsonData, Student.class); // converting JSON data to POJO object of Student class
		
		System.out.println("Name: " + studObj.getName());
		System.out.println("Location: " + studObj.getLocation());
		System.out.println("Phone: " + studObj.getPhone());
		
		for(String course : studObj.getCourses())
		{
			System.out.println("Course: " + course);
		}
		
	}
	
}
