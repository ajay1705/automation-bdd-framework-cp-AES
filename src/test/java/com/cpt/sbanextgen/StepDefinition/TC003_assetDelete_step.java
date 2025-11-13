package com.cpt.sbanextgen.StepDefinition;

import java.awt.AWTException;
import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.apache.poi.openxml4j.exceptions.InvalidFormatException;

import com.cpt.sbanextgen.BaseTest;
import com.cpt.sbanextgen.CommonMethods;
import com.cpt.sbanextgen.ExcelReader;
import com.cpt.sbanextgen.Pages.TC003_assetDelete_page;

import io.cucumber.java.en.Given;

public class TC003_assetDelete_step extends BaseTest{
	
	TC003_assetDelete_page Delete = new TC003_assetDelete_page();
	CommonMethods common = new CommonMethods(driver);
	ExcelReader reader = new ExcelReader();
	
	@Given("Users Launching browser")
	public void users_launching_browser() {
		launchBrowser();
	}

	@Given("Users enters the URL")
	public void users_enters_the_url() {
		driver.get("https://nextgen/");
		driver.manage().window().maximize();
		try {
			common.zoomOut();
		} catch (AWTException e) {

			e.printStackTrace();
		}
	}

	@Given("Users clicks the login button")
	public void users_clicks_the_login_button() throws InterruptedException {
		Delete.ClickLogin();
	}

	@Given("Users enters the user email and password {string} and row number {int} and clicks the next button")
	public void users_enters_the_user_email_and_password_and_row_number_and_clicks_the_next_button(String sheetName, Integer rowNumber) throws InterruptedException, InvalidFormatException, IOException {
		List<Map<String, String>> testData = reader
				.getData("C:\\workspace\\NextGen\\src\\test\\resources\\data\\TestData.xlsx", sheetName);
		String email = testData.get(rowNumber).get("Email ID");
		String password = testData.get(rowNumber).get("Password");
		Delete.Credentials(email, password);
	}

	@Given("Users successfully launches the default page and navigates to the asset list")
	public void users_successfully_launches_the_default_page_and_navigates_to_the_asset_list() {
		Delete.Click_Signin();
	}

	@Given("And Users searches for the newly added asset in the asset search field {string} and {int} and delete from asset list")
	public void and_users_searches_for_the_newly_added_asset_in_the_asset_search_field_and_and_delete_from_asset_list(String sheetName, Integer rownumber) throws InvalidFormatException, IOException, InterruptedException {
		List<Map<String, String>> testData = reader
				.getData("C:\\workspace\\NextGen\\src\\test\\resources\\data\\TestData.xlsx", sheetName);
		String delete = testData.get(rownumber).get("Asset Name");
		Delete.ClickDelete(delete);
		
	}
	
}

