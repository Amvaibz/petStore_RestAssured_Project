package api.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.endpoints.UserEndpoints;
import api.payload.User;
import api.utilities.DataProviders;
import io.restassured.response.Response;

//this is to write data driven test cases
//here we are not taking data from fakerlibrabry as we did it in Usertest
//instead we r taking data from excel 
public class DDTests 
{
	@Test(priority = 1, dataProvider = "Data" , dataProviderClass=DataProviders.class )
	public void testPostUser(String userID, String userName, String fname, String lname, String useremail,String pwd, String ph)
	{
		User userPayload = new User();
	
		userPayload.setId(Integer.parseInt(userID));
		userPayload.setUsername(userName);
		userPayload.setFirstname(fname);
		userPayload.setLastname(lname);
		userPayload.setEmail(useremail);
		userPayload.setPassword(pwd);
		userPayload.setPhone(ph);
		
		Response response = UserEndpoints.createUser(userPayload);
		Assert.assertEquals(response.getStatusCode(), 200);
	}
	
	
	//whatever users we create in above test method now we want to delete them
	
	@Test(priority = 2, dataProvider = "UserNames" , dataProviderClass=DataProviders.class )
	public void testDeleteUserByName(String userName)
	{
		Response response = UserEndpoints.deleteUser(userName);
		Assert.assertEquals(response.getStatusCode(), 200);

	}
}
