package authorization;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

public class DigestiveAuthTest
{
	@Test
	public void sampleTest()
	{
		given().auth().digest("rmgyantra", "rmg@9999").log().all().when().get("http://49.249.29.5:8091/login").then().log().all();
	}

}
