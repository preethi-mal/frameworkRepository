package authorization;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

public class PreemptiveAuthTest
{
	@Test
	public void sampleTest()
	{
		given().auth().preemptive().basic("rmgyantra", "rmg@9999").log().all().when().get("http://49.249.29.5:8091/login").then().log().all();
	}

}
