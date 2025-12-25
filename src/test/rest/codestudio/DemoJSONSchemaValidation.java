package test.rest.codestudio;

import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class DemoJSONSchemaValidation {

	@Test
	public void testMethod()
	{
		String requestPayload = "{\r\n"
				+ "    \"username\" : \"admin\",\r\n"
				+ "    \"password\" : \"password123\"\r\n"
				+ "}";
		
		RestAssured
		     .given()
		     .baseUri("https://restful-booker.herokuapp.com/auth")
	         .contentType(ContentType.JSON)
	         .body(requestPayload)
	 
	         .when()
	            .post()
	         
	         .then()
	            .assertThat()
	            .statusCode(200);
	            //.body("token", Matchers.notNullValue())
                //.body(JsonSchemaValidator.matchesJsonSchema(new File("C:\\Users\\sagar\\OneDrive\\Documents\\jsonschemadoc.json")));
                //.body(JsonSchemaValidator.matchesJsonSchemaInClasspath("jsonschemadoc"));
		    
		   System.out.println(requestPayload);
                         
	}
}
