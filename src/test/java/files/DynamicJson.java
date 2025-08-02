
package files;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;

public class DynamicJson {

	@Test(dataProvider = "booksData", priority = 1)
	public void addBooks(String isbn, String aisle) {

		RestAssured.baseURI = "http://216.10.245.166";
		String resp = given().log().all().header("Content-Type", "application/json")
				.body(PayLoadClass.addBook(isbn, aisle)).when().post("Library/Addbook.php").then().log().all()
				.assertThat().statusCode(200).extract().response().asString();

		JsonPath js = ReusableMethodsClass.rawToJson(resp);

		String id = js.getString("ID");

		System.out.println(id);

	}

	// delete book from API

	@Test(dataProvider = "booksData", dependsOnMethods = "addBooks")
	public void deleteBook(String isbn, String aisle) {

		RestAssured.baseURI = "http://216.10.245.166";

		String bookid = isbn + aisle;

		String resp = given().log().all().header("Content-Type", "application/json")
				.body(PayLoadClass.deleteBook(bookid)).when().delete("Library/DeleteBook.php").then().log().all()
				.assertThat().statusCode(200).extract().response().asString();

		JsonPath js = ReusableMethodsClass.rawToJson(resp);
		String message = js.get("msg");
		System.out.println("Book has been deleted:" + message);

	}

	@DataProvider(name = "booksData")
	public Object getData() {
		return new Object[][] { {"owqud", "7009"}, {"pppfd", "78987"} };

	}

}
