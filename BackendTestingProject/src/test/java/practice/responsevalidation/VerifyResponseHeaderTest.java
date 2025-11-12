package practice.responsevalidation;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;

import static io.restassured.RestAssured.*;

public class VerifyResponseHeaderTest
{
	@Test
	public void verifyHeader()
	{
		Response res = given()
				.get("http://49.249.28.218:8091/projects");
				res.then().log().all();
		System.out.println(res.headers());
		res.then().assertThat().contentType(ContentType.JSON);
		res.then().assertThat().statusCode(200);
		res.then().assertThat().header("Transfer-Encoding", "chunked");
	}
	

}
