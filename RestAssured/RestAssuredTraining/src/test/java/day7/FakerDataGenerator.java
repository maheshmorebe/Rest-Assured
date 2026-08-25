package day7;

import org.testng.annotations.Test;

import com.github.javafaker.Faker;

public class FakerDataGenerator {
	
	@Test
	void testGenerateDummyData()
	{
	
		Faker faker = new Faker();
		
		String fullname =	faker.name().fullName();
		String firstName = faker.name().firstName();
		String lastName = faker.name().lastName();
		String userName = faker.name().username();
		
		String email = faker.internet().emailAddress();
		String password = faker.internet().password();
		
		String phoneno = faker.phoneNumber().cellPhone();
		
		String animal = faker.animal().name();
		String bookName = faker.book().title();
		String bookAuthor = faker.book().author();
		
		System.out.println("Full Name: "+ fullname);
		System.out.println("firstName: "+ firstName);
		System.out.println("lastName: "+ lastName);
		System.out.println("userName: "+ userName);
		System.out.println("email: "+ email);
		System.out.println("password: "+ password);
		System.out.println("phoneno: "+ phoneno);
		System.out.println("animal: "+ animal);
		System.out.println("bookName: "+ bookName);
		System.out.println("bookAuthor: "+ bookAuthor);
		
		
	}

}
