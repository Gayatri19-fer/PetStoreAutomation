package api.endpoints;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;


/* here url contains /seperated on module
 * create user (post)- https://petstore.swagger.io/v2/user
 * create user (get)- https://petstore.swagger.io/v2/user/{username}
 * create user (put)- https://petstore.swagger.io/v2/user/{username}
 * create user (delete)- https://petstore.swagger.io/v2/user/{username}
 */
 
public class Routes {

	public static String base_url = "https://petstore.swagger.io/v2";
	
	//user module url
	
	public static String post_url = base_url+"/user";
	public static String get_url = base_url+"/user/{username}";
	public static String update_url = base_url+"/user/{username}";
	public static String delete_url = base_url+"/user/{username}";
	
	//store module url 
	
}
