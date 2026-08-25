package day5;

import java.io.File;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

public class FileUploadAndDownload {
	
	@Test(priority = 1)
	void singleFileUpload() {
	
	File myfile = new File("D:\\myWork\\Testing\\API Testing\\jsonfiles\\store.json");
	
	given()
		.multiPart("file",myfile) 			// multiPart() method is used to upload a file in the request body
		.contentType("multipart/form-data") // content type is different for file upload
	.when()
		.post("http://localhost:8080/uploadFile")
		
	.then()
		.statusCode(200)
		.body("fileName", equalTo("store.json"))
		.log().all();
	
	}

	//@Test(priority = 2)
	void multipleFileUpload() {
	
	File myfile1 = new File("D:\\myWork\\Testing\\API Testing\\jsonfiles\\store.json");
	File myfile2 = new File("D:\\myWork\\Testing\\API Testing\\jsonfiles\\students.json");

	given()
		.multiPart("files", myfile1) 			// multiPart() method is used to upload a file in the request body
		.multiPart("files", myfile2) 			
		.contentType("multipart/form-data") // content type is different for file upload
	.when()
		.post("http://localhost:8080/uploadMultipleFiles")
		
	.then()
		.statusCode(200)
		.body("[0].fileName", equalTo("store.json"))	// its in an array format so we have to use index to get the value of the fileName element of the first object in the array
		.body("[1].fileName", equalTo("students.json"))			// we dont have to use the root element name because its an array of objects

		.log().all();
	
	}
	
	@Test(priority = 2)
	void fileDownload() 
	{
		given()
		
		.when()
			.get("http://localhost:8080/downloadFile/store.json") // it will download the file and shows the content of the file in the response body as well as it will print in the console
							// when we run in postman, it will download the file and save it in the default download location of the browser/computer
		.then()
			.statusCode(200)
			.log().all();
		
	}
	
}
