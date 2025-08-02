package files;

public class PayLoadClass {
	
	public static String addBook(String isbn,String aisle)
	{
		String payload ="{\r\n"
		+ "\r\n"
		+ "\"name\":\"Learn Appium Automation with Java\",\r\n"
		+ "\"isbn\":\""+isbn+"\",\r\n"
		+ "\"aisle\":\""+aisle+"\",\r\n"
		+ "\"author\":\"John foe\"\r\n"
		+ "}\r\n"
		+ "";
		return payload;
	}

	
	public static String deleteBook(String id)
	{
         String responseBody = "{\r\n"
         		+ "  \"ID\": \""+id+"\"\r\n"
         		+ "}";
         return responseBody;
	}
}
