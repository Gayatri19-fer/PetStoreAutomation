package api.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.endpoints.UserEndpoints;
import api.payload.User;
import api.utilities.Dataprovider;
import io.restassured.response.Response;

public class Dataproviedrtesting {
	User userpayload;
	
	@Test(priority = 1 , dataProvider = "UserData" , dataProviderClass = Dataprovider.class)
	public void testpostuser(String UserId , String username , String fname , String lname , String email , String pass , String ph) {
		
		userpayload = new User();
		
		userpayload.setId(Integer.parseInt(UserId));
		userpayload.setUsername(username);
		userpayload.setFirstName(fname);
		userpayload.setLastName(lname);
		userpayload.setEmail(email);
		userpayload.setPassword(pass);
		userpayload.setPhone(ph);
		
		Response responce = UserEndpoints.createuser(userpayload);
		responce.then().log().all();
		Assert.assertEquals(responce.getStatusCode(), 200);
		
	}
	
	@Test(priority = 2 , dataProvider = "UserNames" , dataProviderClass = Dataprovider.class)
	public void testdeletusers(String username) {
		
		userpayload = new User();
		
		Response response = UserEndpoints.deleteuser(username);
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200);
	}

}
