package All_requests;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import Files.payload;
import io.restassured.RestAssured;

public class update_place_using_put {
	
	public static String update_added_place(String place_id) {
		
		RestAssured.baseURI = "https://rahulshettyacademy.com";
		
		String updated_address = "70 Summer walk, USA";
		
		given().log().all().queryParam("key", "qaclick123")
		.header("Content-Type", "application/json")
		.body(payload.update_place(place_id, updated_address))
		.when().put("maps/api/place/update/json")
		.then().assertThat().log().all().statusCode(200)
		.body("msg", equalTo("Address successfully updated"));
		
		return updated_address;
	}

}
