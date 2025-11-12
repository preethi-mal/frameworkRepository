package com.sample.crud.withBDD;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class SampleTestForPartialUpdateTest
{
	@Test
	public void patchDataToServer()
	{
		JSONObject jsonObj = new JSONObject();

		jsonObj.put("projectName", "Task2");
		
		given().contentType(ContentType.JSON).body(jsonObj.toJSONString()).when().patch("http://49.249.28.218:8091/project/NH_PROJ_651").then().log().all();
		
	}

}
