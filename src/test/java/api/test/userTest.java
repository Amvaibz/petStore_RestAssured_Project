package api.test;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.UserEndpoints;
import api.payload.User;
import io.restassured.response.Response;

//here we will write/create test cases for user module
public class userTest 
{
	Faker faker;
	User userPayload;
	
	@BeforeClass
	public void setupData()
	{
		//here we will create data using faker liabrary and pass that data to pojo class
		
		faker= new Faker();
		userPayload = new User();
		
		userPayload.setId(faker.idNumber().hashCode());
		userPayload.setUsername(faker.name().username());
		userPayload.setFirstname(faker.name().firstName());
		userPayload.setLastname(faker.name().lastName());
		userPayload.setEmail(faker.internet().safeEmailAddress());
		userPayload.setPassword(faker.internet().password(5,10));
		userPayload.setPhone(faker.phoneNumber().cellPhone());
	}


	
	//now we write test cases
		
	//test case for create user
	@Test(priority = 1)
		public void testPostUser()
		{
			Response response = UserEndpoints.createUser(userPayload);
			response.then().log().all();
			Assert.assertEquals(response.getStatusCode(), 200);
		}
	
	
	//test case for read/get/retrive user by name
	@Test(priority = 2)
		public void testGetUserByName()
		{
			Response response = UserEndpoints.ReadUser(this.userPayload.getUsername());
			response.then().log().all();
			Assert.assertEquals(response.getStatusCode(), 200);
		}
	
	
	//test case for updating data by name
	@Test(priority = 3)
	public void testUpdateUserByName()
	{
		//this is update request so firstly update data
		userPayload.setLastname(faker.name().lastName());
		userPayload.setEmail(faker.internet().safeEmailAddress());
		
		Response response = UserEndpoints.updateUser(this.userPayload.getUsername(),userPayload);
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200);
		
		//now we updated the data now we will check whether data is updated or not using readuser 
		Response responseAfterUpdate = UserEndpoints.ReadUser(this.userPayload.getUsername());
		
		Assert.assertEquals(responseAfterUpdate.getStatusCode(), 200);
	}
	
	//test case for deleting user with name
	@Test(priority = 4)
	public void testDeleteUser()
	{
		Response response = UserEndpoints.deleteUser(this.userPayload.getUsername());
		Assert.assertEquals(response.getStatusCode(), 200);
	}
}
