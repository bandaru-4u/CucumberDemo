package StepDefinitions;

import java.util.HashMap;
import java.util.List;

import Utilities.JsonUtil;
import io.cucumber.java.en.When;

public class JsonDataDrivenLoginTest extends Base {

	
	@When("log in with {string} from json")
	public void log_in_with(String userkey) throws Exception {
		String filePath = "D:\\Prasad\\Cucumber\\src\\test\\resources\\TestUsersData.json";
		List<HashMap<String,String>> data= JsonUtil.getUserData(filePath);

		// find the map where the "userkey" equals the scenario value
		HashMap<String,String> hm =  data.stream()
			.filter(s -> userkey.equals(s.get("userkey")))
			.findFirst()
			.orElseThrow(() -> new RuntimeException("User data for key '" + userkey + "' not found"));

				loginPage.setEmail(hm.get("username"));
	   loginPage.setPassword(hm.get("password"));
	}

	}