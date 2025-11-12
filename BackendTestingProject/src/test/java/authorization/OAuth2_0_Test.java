package authorization;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.response.Response;

public class OAuth2_0_Test
{
	@Test
	public void sampleTest()
	{
		Response res =given().formParam("client_id", "ninza-client").formParam("client_secret", "gPQBf1Yxew5OMccMhzos1GefIyiSnXzN").formParam("grant_type", "client_credentials").when().post("http://49.249.28.218:8180/auth/realms/ninza/protocol/openid-connect/token");
		res.then().log().all();
		
		// capture token from the response
		
		String token = res.jsonPath().get("access_token");
		
		given().auth().oauth2(token).log().all()
		.when().get("http://49.249.28.218:8091/projects").then().log().all();
	}

}
