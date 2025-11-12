package panCardMock;

import static io.restassured.RestAssured.given;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class PaymentTest
{
	@Test
	public void sampleTest()
	{
//		String body = "{\r\n"
//				+ "  \"creditcard\" : \"1234567891234\",\r\n"
//				+ "  \"cvv\" : \"123\",\r\n"
//				+ "  \"cardName\" : \"Preethi\"\r\n"
//				+ "}";
		JSONObject obj = new JSONObject();
		obj.put("creditcard", "1234567891234");
		obj.put("cvv", "123");
		obj.put("cardName", "Preethi");
		
		
		given().contentType(ContentType.JSON)
		.body(obj)
		.when().post("http://localhost:8009/credit-card")
		.then().log().all();
	}

}
