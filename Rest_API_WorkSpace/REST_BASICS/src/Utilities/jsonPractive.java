package Utilities;

import Files.payload;
import io.restassured.path.json.JsonPath;
import org.testng.Assert;

public class jsonPractive {

    public static void main(String[] args) {
        JsonPath js = new JsonPath(payload.mockResponse());

        //print number of courses present
        int numberOfCourses = js.getInt("courses.size()");
        System.out.println(numberOfCourses);

        //print title of 2nd course
        String title = js.getString("courses[1].title");
        System.out.println(title);

        //print purchased amount
        int purchasedAmount = js.getInt("dashboard.purchaseAmount");
        System.out.println(purchasedAmount);

        //print all courses title and their prices
        //find the sum of all courses by multiplying sum and copies
        int sum = 0;
        for(int i = 0; i<numberOfCourses; i++) {
            System.out.println(js.getString("courses["+i+"].title"));
            System.out.println(js.getInt("courses["+i+"].price"));
            sum += js.getInt("courses["+i+"].price") * js.getInt("courses["+i+"].copies");
        }

        //validate sum of courses price is equal to purchase amount
        System.out.println(sum);
        Assert.assertEquals(sum, purchasedAmount);
    }
}
