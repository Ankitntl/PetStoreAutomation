package api.endpoint;
/*swagger URI-->https://petstore.swagger.io

 create user (post):  https://petstore.swagger.io/v2/user/createWithArray
 Get user (get):      https://petstore.swagger.io/v2/user/{username}
 update user(put):    https://petstore.swagger.io/v2/user/{username}
 delete user(delete): https://petstore.swagger.io/v2/user/{username}

 
 */
public class Routes {
 
	public static String base_url="https://petstore.swagger.io/v2";
//User module
	public static  String post_url=base_url+"/user";
    public static String get_url=base_url+"/user/{username}";
    public static String update_url=base_url+"/user/{username}";
    public static String delete_url=base_url+"/user/{username}";

    //store module
         //here we create store module URL's
    //Pet module
        //here you will create Pet module URL's

}
