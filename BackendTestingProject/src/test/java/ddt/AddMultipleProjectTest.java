package ddt;

import static io.restassured.RestAssured.given;

import java.io.IOException;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import apiUtilityClass.ExcelUtility;
import io.restassured.http.ContentType;
public class AddMultipleProjectTest
{
	@Test(dataProvider = "getData")
	public void sampleTest(String pName , String status)
	{
//		String pName ="Meesho";
//		String status = "Created";
		String reqBody = "{\r\n"
				+ "  \"createdBy\": \"Preethi\",\r\n"
				+ "  \"projectName\": \""+pName+"\",\r\n"
				+ "  \"status\": \""+status+"\",\r\n"
				+ "  \"teamSize\": 0\r\n"
				+ "}";
		
		given().contentType(ContentType.JSON)
		.body(reqBody)
		.when().post("http://49.249.28.218:8091/addProject")
		.then().log().all();
		
	}
	
		@DataProvider
	    public Object[][] getData() throws IOException
	    {
	        ExcelUtility eutil= new ExcelUtility();
	        int lastRow = eutil.getLastRow("Sheet1");
	         Object[][] objArr = eutil.readingMultipleDataFromExcel(lastRow, 2, "Sheet1");
	            

	            return objArr;

//		objarr[0][0]="Maps_1";
//		objarr[0][1]="Created";
//		
//		objarr[1][0]="Maps_2";
//		objarr[1][1]="Created";
//		
//		objarr[2][0]="Maps_3";
//		objarr[2][1]="Created";
//		
		
		
	}

}
