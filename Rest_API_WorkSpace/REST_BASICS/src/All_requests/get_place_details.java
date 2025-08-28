package All_requests;

import static io.restassured.RestAssured.*;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

public class get_place_details {
	
	public static String get_details(String place_ID) {

		RestAssured.baseURI = "https://rahulshettyacademy.com";
		String getPlaceResponse = given().log().all().queryParam("key", "qaclick123")
		.queryParam("place_id", place_ID)
		.when().get("maps/api/place/get/json")
		.then().log().all().statusCode(200)
		.extract().response().asString();
		
		JsonPath js = new JsonPath(getPlaceResponse);
		String actualAddress = js.getString("address");
		System.out.println("updated address is: " + actualAddress);
		return actualAddress;
	}

}
