package All_requests;

import Files.payload;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;



public class dataProvider {

    @Test(dataProvider="BooksData")

    public void addBook(String isbn, String aisle)

    {
        RestAssured.useRelaxedHTTPSValidation();
        RestAssured.baseURI="https://rahulshettyacademy.com";
        String resp=given().
                header("Content-Type","application/json").
                body(payload.Addbook(isbn,aisle)).
                when().
                post("/Library/Addbook.php").
                then().assertThat().statusCode(200).
                extract().response().asString();
        JsonPath js= new JsonPath(resp);
        String id=js.getString("ID");
        System.out.println(id);



        //deleteBOok


    }


    @DataProvider(name="BooksData")
    public Object[][]  getData()
    {
        return new Object[][] {{"fkldld","9363"},{"ldlskss","4253"}, {"dkksls","533"} };

    }












}