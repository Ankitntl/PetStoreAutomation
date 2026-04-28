package api.test;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoint.UserEndPoints;
import api.endpoint.UserEndPoints2;
import api.payload.User;
import io.restassured.response.Response;

public class UserTest2 {
	
	Faker faker;
	User userpayload;
public Logger logger;
	
	@BeforeClass
	
	public void setupData()
	{
	faker= new Faker();	
	userpayload =new User();
	
	userpayload.setId(faker.idNumber().hashCode());
	userpayload.setUsername(faker.name().username());
	userpayload.setFirstName(faker.name().firstName());
	userpayload.setLastName(faker.name().lastName());
	userpayload.setEmail(faker.internet().safeEmailAddress());
	userpayload.setPassword(faker.internet().password(5, 10));
	userpayload.setPhone(faker.phoneNumber().cellPhone());
	
	//logs
	logger=LogManager.getLogger(this.getClass());
	logger.debug("debugging.....");
	}
	
	@Test(priority=1)
	public void testPostUser()
	{
		logger.info("********Creating user*********");
	  Response response= UserEndPoints2.createUser(userpayload);
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(),200);
		
		logger.info("*********User is created*********");
	}
	
	@Test(priority=2)
	public void testgetUserByName()
	{
		logger.info("********Reading User Info*********");
		
	  Response response= UserEndPoints2.readUser(this.userpayload.getUsername());
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(),200);
		
		logger.info("******** User Info is Display*********");
	}
	@Test
	public void testUpdateUserByName()
	{ 
		logger.info("********** Updating User ***************");
	
		//update data using payload
		userpayload.setFirstName(faker.name().firstName());
		userpayload.setLastName(faker.name().lastName());
		userpayload.setEmail(faker.internet().safeEmailAddress());
		
		
		Response response= UserEndPoints2.updateUser(this.userpayload.getUsername(),userpayload);
		response.then().log().body();
		Assert.assertEquals(response.getStatusCode(),200);
		
		logger.info("********** User updated ***************");
	
		//	checking data after update
		
		Response responseAfterupdate= UserEndPoints2.readUser(this.userpayload.getUsername());
		//response.then().log().all();
		Assert.assertEquals(responseAfterupdate.getStatusCode(),200);
	
		
	}
	@Test(priority=4)
	public void  testDeleteuserByName()
	{
		logger.info("**********   Deleting User  ***************");
		
		Response response= UserEndPoints2.deleteUser(this.userpayload.getUsername());
		//response.then().log().all();
		Assert.assertEquals(response.getStatusCode(),200);
	
		logger.info("********** User deleted ***************");
		
	}
	
	
	
}

	
	


