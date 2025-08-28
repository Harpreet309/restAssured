package Files;

import All_requests.add_place_using_post_request;

public class payload {
	
	public static String add_place_payload() {
		
		return "{\n"
				+ "  \"location\": {\n"
				+ "    \"lat\": -38.383494,\n"
				+ "    \"lng\": 33.427362\n"
				+ "  },\n"
				+ "  \"accuracy\": 50,\n"
				+ "  \"name\": \"Frontline house\",\n"
				+ "  \"phone_number\": \"(+91) 983 893 3937\",\n"
				+ "  \"address\": \"29, side layout, cohen 09\",\n"
				+ "  \"types\": [\n"
				+ "    \"shoe park\",\n"
				+ "    \"shop\"\n"
				+ "  ],\n"
				+ "  \"website\": \"http://google.com\",\n"
				+ "  \"language\": \"French-IN\"\n"
				+ "}\n"
				+ "";
	}
	
	public static String update_place(String place_ID, String address) {
		
		String payload =  "{\n"
				+ "\"place_id\":\""+ place_ID +"\",\n"
				+ "\"address\":\""+ address +"\",\n"
				+ "\"key\":\"qaclick123\"\n"
				+ "}\n"
				+ "";
		
		return payload;
	}

	public static String mockResponse() {
		return "{\n" +
				"\n" +
				"\"dashboard\": {\n" +
				"\"purchaseAmount\": 910,\n" +
				"\n" +
				"\"website\": \"rahulshettyacademy.com\"\n" +
				"\n" +
				"},\n" +
				"\n" +
				"\"courses\": [\n" +
				"\n" +
				"{\n" +
				"\n" +
				"\"title\": \"Selenium Python\",\n" +
				"\n" +
				"\"price\": 50,\n" +
				"\n" +
				"\"copies\": 6\n" +
				"\n" +
				"},\n" +
				"\n" +
				"{\n" +
				"\n" +
				"\"title\": \"Cypress\",\n" +
				"\n" +
				"\"price\": 40,\n" +
				"\n" +
				"\"copies\": 4\n" +
				"\n" +
				"},\n" +
				"\n" +
				"{\n" +
				"\n" +
				"\"title\": \"RPA\",\n" +
				"\n" +
				"\"price\": 45,\n" +
				"\n" +
				"\"copies\": 10\n" +
				"\n" +
				"}\n" +
				"\n" +
				"]\n" +
				"\n" +
				"}";
	}

	public static String Addbook(String isbn, String aisle) {
		return "{\n" +
				"  \"name\": \"Learn Appium Automation with Java\",\n" +
				"  \"isbn\": \"" + isbn + "\",\n" +
				"  \"aisle\": \"" + aisle + "\",\n" +
				"  \"author\": \"John foe\"\n" +
				"}";
	}
}
