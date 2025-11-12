package practice.PostRequests.Types;
import static io.restassured.RestAssured.given;

import java.util.Random;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import pojoclass.utility.ProjectPOJO;

public class Postreq_via_POJOClassTest 
{

    @Test
    public void postDataToServer()
    {
    	// create an object to POJO class
    	
    	Random random = new Random();
    	int ran = random.nextInt(5000);
    	ProjectPOJO pObj = new ProjectPOJO("PJ_"+ran,"Created","Preethi",0);
        
        given()
        .contentType(ContentType.JSON)
        .body(pObj)
        
        .when()
        .post("http://49.249.28.218:8091/addProject")
        
        .then()
        .assertThat().statusCode(201)
        .log().all();
        
        
        
    }

}