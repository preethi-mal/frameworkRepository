package requestchaining;
import static io.restassured.RestAssured.given;

import java.util.Random;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import pojoclass.utility.ProjectPOJO;

public class Scenario1_Delete_Project 
{

    @Test
    public void postDataToServer()
    {
    	// create an object to POJO class
    	
    	Random random = new Random();
    	int ran = random.nextInt(5000);
    	
    	// API - 1 ==> Add a project inside the server
    	ProjectPOJO pObj = new ProjectPOJO("Jio"+ran,"Created","Preethi",0);
        
       Response res =  given()
        .contentType(ContentType.JSON)
        .body(pObj)
        
        .when()
        .post("http://49.249.28.218:8091/addProject");
        
       res.then()
        .assertThat().statusCode(201)
        .log().all();
       
       // capture the data(projectId)
       
       String projectId = res.jsonPath().get("projectId");
       System.out.println(projectId);
       
       // API - 2 delete project 
       
       given().delete("http://49.249.28.218:8091/project/"+projectId).then().log().all();
       
        
        
        
    }

}