package com.sample.crud.withBDD;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class SampleTestForUpdateTest
{
	@Test
	public void putDataToServer()
	{
		JSONObject jsonObj = new JSONObject();
		
		jsonObj.put("createdBy", "Preethi");
		jsonObj.put("status", "Created");
		jsonObj.put("teamSize", 0);
		jsonObj.put("projectName", "Sample2");
		
		given().contentType(ContentType.JSON).body(jsonObj.toJSONString()).when().put("http://49.249.28.218:8091/project/NH_PROJ_651").then().assertThat().statusCode(200).log().all();
	}

}
