package practice.responsevalidation;

import static io.restassured.RestAssured.given;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.jayway.jsonpath.JsonPath;

import io.restassured.response.Response;

public class VerifyDataComplexJsonXPath
{
	@Test
	public void sampleTest()
	{
		Response res = given().get("http://49.249.28.218:8091/projects-paginated");
		res.then().log().all();
		List<String> lst =JsonPath.read(res.asString(),".content[*].projectName");
		//System.out.println(lst);
		for(String data : lst)
		{
			System.out.println(data);
		}
		List<String> lst1 =JsonPath.read(res.asString(),".content[*].[?(@.projectName=='SpotifyLit2070')].projectId");
		String projectId = lst1.get(0);
		Assert.assertEquals(projectId,"NH_PROJ_1147");
		
		// extract first projectId
		// DB Validation
		// Request Chaining
		
	}

}
