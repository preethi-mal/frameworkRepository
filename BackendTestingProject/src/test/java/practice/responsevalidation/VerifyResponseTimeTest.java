package practice.responsevalidation;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;

import static io.restassured.RestAssured.*;

import java.util.concurrent.TimeUnit;

public class VerifyResponseTimeTest
{
	@Test
	public void verifyHeader()
	{
		Response res = given()
				.get("http://49.249.28.218:8091/projects");
				res.then().log().all();
		System.out.println(res.headers());
		long timeTaken = res.time();
		long timeTakenSec = res.timeIn(TimeUnit.SECONDS);
		System.out.println(timeTaken);
		System.out.println(timeTakenSec);
		
		res.then().assertThat().time(Matchers.lessThan(900L));
		res.then().assertThat().time(Matchers.greaterThan(300L));
		res.then().assertThat().time(Matchers.both(Matchers.lessThan(900L)).and(Matchers.greaterThan(300L)));
	}
	

}
