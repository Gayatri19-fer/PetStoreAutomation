package api.endpoints;


import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.ResourceBundle;

import api.payload.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class UserEndpoints2 {
	
	
	
	static ResourceBundle getURL(){
		
		ResourceBundle routes = ResourceBundle.getBundle("routes");  // load properties file
		return routes;
	}
	// it contains CRUD operation
	
	public static Response createuser(User payload) {
		
		String post_url =getURL().getString("post_url");
		
		Response res = given()
				.contentType(ContentType.JSON)
				.accept(ContentType.JSON)
				.body(payload)
		
		.when()
			.post(post_url);
		return res ;
	}
	
	public static Response readuser(String Username) {
		String get_url =getURL().getString("get_url");
		
		Response res = given()
				.pathParam("username" ,Username)
		
		.when()
			.get(get_url);
		return res ;
	}
	
	public static Response updateuser(String Username , User payload) {
		String update_url =getURL().getString("update_url");
		Response res = given()
				.contentType(ContentType.JSON)
				.accept(ContentType.JSON)
				.body(payload)
				.pathParam("username" ,Username)
		
		.when()
			.put(update_url);
		return res ;
	}
	
	public static Response deleteuser(String Username) {
		String delete_url =getURL().getString("delete_url");
		Response res = given()
				.pathParam("username" ,Username)
		
		.when()
			.delete(delete_url);
		return res ;
	}
}
