package data;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class DataReader {
	public static JsonNode readdata() throws IOException {
		ObjectMapper mapper=new ObjectMapper();
		File file=new File(System.getProperty("user.dir")+"\\src\\test\\java\\data\\submitOrder.json");
		JsonNode da=mapper.readTree(file);
		return da;
	}
}
