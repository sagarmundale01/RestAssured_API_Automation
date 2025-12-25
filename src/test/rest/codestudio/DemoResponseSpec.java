package test.rest.codestudio;

//import static org.hamcrest.Matcher.lessThan;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.ResponseSpecification;

public class DemoResponseSpec {

	ResponseSpecification responseSpec = null;
	
   @BeforeClass
   public void createResponseSpec()
   {
	   ResponseSpecBuilder responseBuilder = new ResponseSpecBuilder();
	   responseBuilder.expectStatusCode(200);
	   responseBuilder.expectStatusLine("HTTP/1.1 200 OK");
	   responseBuilder.expectContentType(ContentType.JSON);
	  //responseBuilder.expectResponseTime(Matchers.lessThan(3000L));
	   
       responseSpec = responseBuilder.build();
	   
   }

	@Test
	public void getAllBookingIds()
	{
		RestAssured.given()
		      .baseUri("https://restful-booker.herokuapp.com/booking")
		.when()
		     .get()
		.then()
		.spec(responseSpec);
	
	}	
	
	@Test
	public void getBookingByFirstName()
	{
		RestAssured.given()
		      .baseUri("https://restful-booker.herokuapp.com/booking")
		.when()
		     .get()
		.then()
		     .spec(responseSpec);
	}
}
