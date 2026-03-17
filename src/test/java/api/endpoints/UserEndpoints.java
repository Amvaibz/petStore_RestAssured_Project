package api.endpoints;
import static io.restassured.RestAssured.given;

import api.payload.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;


public class UserEndpoints 
{
	//Create user
	public static Response createUser(User payload) //payload we will take from POJO class
	{
		Response response = given()
								.contentType(ContentType.JSON)
								.accept(ContentType.JSON)
								.body(payload)
		
		.when()
			.post(Routes.post_url);
		
		return response;
	}

	//Get User / Retrive user
	public static Response ReadUser(String username)  //this username we will take from test case
	{
		Response response = given()
								.pathParam("username", username)
		
		.when()
			.get(Routes.get_url);
		
		return response;
	}
	
	//Update User
	public static Response updateUser(String username , User payload) //payload we will take from POJO class
	{
		Response response = given()
								.contentType(ContentType.JSON)
								.accept(ContentType.JSON)
								.pathParam("username", username)
								.body(payload)
		
		.when()
			.put(Routes.update_url);
		
		return response;
	}
	
	//Delete User
	public static Response deleteUser(String username ) 	//username we will take from test case
	{
		Response response = given()
								.pathParam("username", username)		
								
							.when()
								.delete(Routes.delete_url);
		
		return response;
	}
}
