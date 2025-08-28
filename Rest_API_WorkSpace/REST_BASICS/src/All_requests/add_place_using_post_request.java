package All_requests;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import Files.payload;

public class add_place_using_post_request {

	public static String add_place_using_post() {
		// TODO Auto-generated method stub
		
		// Rest Assured is working with below three rules
		// 1. given - all input details like - query parameters, header, body.
		// 2. when - submit the API - resource, http method
		// 3. then - validate the response
		
		RestAssured.baseURI = "https://rahulshettyacademy.com";
		String response_id = given().log().all().queryParam("key", "qaclick123").header("Content-Type", "application/json")
		.body(payload.add_place_payload()).when().post("maps/api/place/add/json")
		.then().assertThat().statusCode(200).body("scope", equalTo("APP"))
		.header("server", "Apache/2.4.52 (Ubuntu)").extract().response().asString();
		
		System.out.println(response_id);
		
		JsonPath js = new JsonPath(response_id);
		
		String place_ID = js.getString("place_id");
		
		System.out.println("Place ID is: " + place_ID);
	
		return place_ID;
		 
	}

}
