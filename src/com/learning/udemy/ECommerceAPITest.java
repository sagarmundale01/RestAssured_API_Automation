package com.learning.udemy;

import static io.restassured.RestAssured.given;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.junit.Assert;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.specification.RequestSpecification;

public class ECommerceAPITest {

	public static void main(String[] args) {
		
	RequestSpecification req = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
			                        .setContentType(ContentType.JSON).build();
		 
	//Create object of LoginRequest POJO class
	LoginRequest loginRequest = new LoginRequest();
	
	loginRequest.setUserEmail("sagarmundale01@gmail.com");
	loginRequest.setUserPassword("Automation$112");
	
	
	RequestSpecification reqLogin = given().log().all().spec(req).body(loginRequest);
	
	//Create object of LoginResponse POJO class
	 LoginResponse loginResponse = reqLogin.when().post("/api/ecom/auth/logiṇ")
			                               .then().log().all().extract().response().as(LoginResponse.class);
	
	 System.out.println(loginResponse.getToken());
	 String token = loginResponse.getToken();
	 
	 System.out.println(loginResponse.getUserId());
     String userId = loginResponse.getUserId();
	 
	 //Add Product
	 RequestSpecification addProductBaseReq = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
                                                  .addHeader("authorization", token)
                                                  .setContentType(ContentType.JSON)
	                                              .build();
	 
	 RequestSpecification reqAddProduct = given()
	                                           .log().all().spec(addProductBaseReq)
	                                           .param("productName", "Laptop")
	                                           .param("productAddedBy", userId)
	                                           .param("productCategory", "fashion")
	                                           .param("productSubCategory", "shirts")
	                                           .param("productPrice", "11500")
	                                           .param("productDescription", "Lenovo")
	                                           .param("productFor", "Men")
	        
	                                           .multiPart("productImage", new File("C:\\Users\\sagar\\Downloads\\laptop.jpg"));
	        
	 
	String addProductResponse = reqAddProduct.when()
			                                 .post("/api/ecom/product/add-product")
		                                     .then()
		                                     .log().all().extract().response().asString();
	   
	JsonPath js = new JsonPath(addProductResponse);
	String productId = js.getString("productId");
	
	
	//Create Order
	RequestSpecification createOrderBaseReq = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
			                                      .addHeader("authorization", token)
			                                      .setContentType(ContentType.JSON)
			                                      .build();
			
	OrderDetail orderDetail = new OrderDetail();
	orderDetail.setCountry("India");
	orderDetail.setProductOrderedId(productId);
	
	List <OrderDetail> orderDetailList = new ArrayList<OrderDetail>();
	orderDetailList.add(orderDetail);
	
	Orders orders = new Orders();
	orders.setOrders(orderDetailList);
	
	
	RequestSpecification createOrderReq = given().log().all().spec(createOrderBaseReq).body(orders);
	
	String responseAddOrder = createOrderBaseReq
			                                .when().post("/api/ecom/order/create-order")
			                                .then().log().all().extract().response().asString();
	
			System.out.println(responseAddOrder);
	
	
	//Delete Product
    RequestSpecification deleteProdBaseReq = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
                                                 .addHeader("authorization", token)
                                                 .setContentType(ContentType.JSON)
                                                 .build();
			
	RequestSpecification deleteProdReq = given().log().all().spec(deleteProdBaseReq).pathParam("productId", productId);
	
	String deleteProductResponse =  deleteProdReq
	                                .when().delete("/api/ecom/product/delete-product/{productId}")
	                                .then().log().all().extract().response().asString();
	
	JsonPath js1 = new JsonPath(deleteProductResponse);
	
	Assert.assertEquals("Product Deleted Successfully", js1.get("message"));
	
	
    

	}

}
