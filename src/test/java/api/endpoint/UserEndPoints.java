package api.endpoint;
import static io.restassured.RestAssured.given;

import api.payload.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;



//userEndpoint.java
// created for perform   (CURD)Create, Read, Update, Delete requests t the user API.
public class UserEndPoints {
//create User
         public static Response createUser(User payload){
        	   
        	Response response=  given()
        	   .contentType(ContentType.JSON)
				.accept(ContentType.JSON)
				.body(payload)
			.when()
			  .post(Routes.post_url);	 
        	  return response; 
           }
    //read user     

             public static Response readUser(String userName){
            	   
            	Response response=  given()
            	   .pathParam("username", userName)
    			.when()
    			  .get(Routes.get_url);	 
            	  return response; 
               }
            // update user
             public static Response updateUser(String userName,User payload){
          	   
             	Response response=  given()
             			.contentType(ContentType.JSON)
        				.accept(ContentType.JSON)
        				.body(payload)
             			.pathParam("username", userName)
     			
             	   .when()
     			  .put(Routes.update_url);	 
             	  return response; 
                }

//delete user
             
             public static Response deleteUser(String userName){
            	   
            	Response response=  given()
            	   .pathParam("username", userName)
    			.when()
    			  .delete(Routes.delete_url);	 
            	  return response; 
               }
}
