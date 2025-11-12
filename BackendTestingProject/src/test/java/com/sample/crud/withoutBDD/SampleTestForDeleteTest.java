package com.sample.crud.withoutBDD;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class SampleTestForDeleteTest
{
	@Test
	public void deleteDataFromServer()
	{
		Response res = RestAssured.delete("http://49.249.28.218:8091/project/NH_PROJ_651");
		System.out.println(res.prettyPrint());
		res.then().assertThat().statusCode(204);
		res.then().log().all();
		
		
	}

}
