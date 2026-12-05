package api.test;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.UserEndpoints;
import api.endpoints.UserEndpoints2;
import api.payload.User;
import io.restassured.response.Response;

public class UserTest2 {
	
	Faker faker ;
	User userpayload ;
	
	public Logger logger ;
	
	@BeforeClass
	public void setup() {

		faker =  new Faker();
		userpayload = new User();
		
		
		userpayload.setId(faker.idNumber().hashCode());
		userpayload.setUsername(faker.name().username());
		userpayload.setFirstName(faker.name().firstName());
		userpayload.setLastName(faker.name().lastName());
		userpayload.setEmail(faker.internet().safeEmailAddress());
		userpayload.setPassword(faker.internet().password(5, 10));
		userpayload.setPhone(faker.phoneNumber().cellPhone());
		
		//logs
		logger = LogManager.getLogger(this.getClass());
	}
	
	@Test(priority = 1)
	public void testPostUser() {
		
		logger.info("****creating user***********");
		Response responce = UserEndpoints2.createuser(userpayload);
		responce.then().log().all();
		
		Assert.assertEquals(responce.getStatusCode(), 200);
		logger.info("***user is created***********");
	}
	
	@Test(priority = 2)
	public void testgetuser() {
		logger.info("****Reading user info ***********");
		Response responce = UserEndpoints2.readuser(this.userpayload.getUsername());
		responce.then().log().all();
		
		Assert.assertEquals(responce.getStatusCode(), 200);
		logger.info("**** user info is displayed ***********");
	}
	
	@Test(priority = 3)
	public void testupdateuser() {
		
		logger.info("****user is updating ***********");
		userpayload.setFirstName(faker.name().firstName());
		userpayload.setLastName(faker.name().lastName());
		userpayload.setEmail(faker.internet().safeEmailAddress());
		
		Response responce = UserEndpoints2.updateuser(this.userpayload.getUsername(),userpayload);
		responce.then().log().body();
		Response responceafter = UserEndpoints2.readuser(this.userpayload.getUsername());
		responce.then().log().all();
		Assert.assertEquals(responceafter.getStatusCode(), 200);
		logger.info("****user is updated ***********");
	}
	
	@Test(priority = 4)
	public void testdeleteuser() {
		logger.info("****user is deleting ***********");
		Response responce = UserEndpoints2.deleteuser(this.userpayload.getUsername());
		responce.then().log().all();
		
		Assert.assertEquals(responce.getStatusCode(), 200);
		logger.info("****user is deleted ***********");
	}
	

}
