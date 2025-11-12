package practice;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import io.restassured.response.Response;

public class SampleTaskUsingMethodChaining
{
	@Test
	public void getRequestTest()
	{
//		Response res = RestAssured.get("https://reqres.in/api/users?page=2");
//		System.out.println(res.prettyPrint());
		
		get("https://reqres.in/api/users?page=2").then().log().all();
		
		
		
	}

}
