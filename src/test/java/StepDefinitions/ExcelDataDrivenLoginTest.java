package StepDefinitions;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


import Utilities.DataUtil;
import Utilities.JsonUtil;
import io.cucumber.java.en.When;

public class ExcelDataDrivenLoginTest extends Base {

	@When("log in with {string} from excel")
	public void log_in_with(String userkey) throws Exception {
		String filePath = "D:\\Prasad\\Cucumber\\src\\test\\resources\\TestUsersData.json";
		HashMap<String,String> loginData= DataUtil.getUserData(filePath);

		loginPage.setEmail(loginData.get("username"));
		   loginPage.setPassword(loginData.get("password"));
	}

}