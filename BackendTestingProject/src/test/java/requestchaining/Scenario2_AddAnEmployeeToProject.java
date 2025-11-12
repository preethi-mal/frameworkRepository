package requestchaining;
import static io.restassured.RestAssured.given;

import java.util.Random;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import pojoclass.utility.EmployeePOJO;
import pojoclass.utility.ProjectPOJO;

public class Scenario2_AddAnEmployeeToProject 
{

    @Test
    public void postDataToServer()
    {
    	// create an object to POJO class
    	
    	Random random = new Random();
    	int ran = random.nextInt(5000);
    	
    	// API - 1 ==> Add a project inside the server
    	
    	ProjectPOJO pObj = new ProjectPOJO("PJ_"+ran,"Created","Preethi",0);
        
        Response res = given()
        .contentType(ContentType.JSON)
        .body(pObj)
        
        .when()
        .post("http://49.249.28.218:8091/addProject");
        
        res.then()
        .assertThat().statusCode(201).and().assertThat().body("msg", Matchers.equalTo("Successfully Added"))
        .log().all();
       // capture the data(projectName)
       
       String projectName = res.jsonPath().get("projectName");
       System.out.println(projectName);
       
       // API - 2 Add Employee to same project
       
       EmployeePOJO emp = new EmployeePOJO("Automation Developer","14/04/2002","malpreethi5@gmail.com","Preethi"+ran,1,"6543217890",projectName,"ROLE_EMPLOYEE","Preethi"+ran);
       
       given()
       .contentType(ContentType.JSON)
       .body(emp)
       
       .when()
       .post("http://49.249.28.218:8091/employees").then().assertThat().statusCode(201).log().all();
        
        
    }

}