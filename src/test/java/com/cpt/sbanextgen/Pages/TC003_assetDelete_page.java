package com.cpt.sbanextgen.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import com.cpt.sbanextgen.BaseTest;
import com.cpt.sbanextgen.CommonMethods;

public class TC003_assetDelete_page extends BaseTest {

	CommonMethods common = new CommonMethods(driver);

	By Login = By.xpath("//button[text()='Login']");
	By Email = By.xpath("//input[@type='email']");
	By Summit = By.xpath("//input[@type='submit']");
	By Password = By.xpath("//input[@type='password']");
	By signin = By.id("idSIButton9");
	By Asset = By.xpath("//a[text()='Asset']");
	By AddButton = By.xpath("//button[@type='submit']");
	By AssetName = By.xpath("//label[text()='Asset Name']/following-sibling::input");
	By Abbreviation = By.xpath("//label[text()='Abbreviation Name']/following-sibling::input");
	By AssetManager = By.xpath("//label[text()='Asset Manager']//following::button");
	By SecurityType = By.xpath("//label[text()='Security Type']/following-sibling::div//following::span");
	By StrategyField = By.xpath("//label[text()='Strategy ']/following-sibling::div//following::button");
	By Invsestment_Status = By.xpath("//label[text()='Investment Status']/following-sibling::div//following::span");
	By AssetStataus = By.xpath("//label[text()='Asset Status ']//following::button");
	By PrimaryAnalystField = By.xpath("//label[text()='Primary Analyst']/following-sibling::div//following::span");
	By SecondaryAnalystField = By.xpath("//label[text()='Secondary Analyst']/following-sibling::div//following::span");
	By AssetClassField = By.xpath("//label[text()='Asset Class']/following-sibling::div//following::span");
	By SubStrategyField = By.xpath("//label[text()='Sub Strategy ']/following-sibling::div//following::span");
	By SectorField = By.xpath("//label[text()='Sector']/following-sibling::div//following::span");
	By SubSectorField = By.xpath("//label[text()='Sub Sector ']/following-sibling::div//following::span");
	By RegionField = By.xpath("//label[text()='Region']/following-sibling::div//following::span");
	By ClassifiactionField = By.xpath("//label[text()='Classification']/following-sibling::div//following::span");
	By txtStrategydesc = By.id("txtStrategydesc");
	By Save = By.xpath("//button[text()='Save']");
	By InputAssetSearch = By.xpath("//input[@aria-label='Asset Name Filter Input']");
	By GridCell = By.xpath("(//div[@col-id='AssetName'])[2]");
	By Edit = By.xpath("//i[@class='fa-solid fa-pencil edit_icon']");
	By Update = By.xpath("//button[text()='Update']");
	By Delete = By.xpath("//i[@class='fa fa-trash']");
	By YesDelete = By.xpath("//button[text()='Yes']");

	public void waitforaction(By locator) {
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	public void ClickLogin() throws InterruptedException {
		waitforaction(Login);
		driver.findElement(Login).click();

	}

	public void Credentials(String email, String pass) throws InterruptedException {
		waitforaction(Email);
		Thread.sleep(5000);
		driver.findElement(Email).sendKeys(email);
		driver.findElement(Summit).click();
		waitforaction(Password);
		driver.findElement(Password).sendKeys(pass);
		waitforaction(Summit);

	}

	public void Click_Signin() {
		waitforaction(Summit);
		driver.findElement(Summit).click();
		waitforaction(Summit);
		driver.findElement(Summit).click();
	}

	public void Click_asset_menu() {
		waitforaction(Asset);
		WebElement element = driver.findElement(Asset);
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
	}

	public void ClickDelete(String assetName) throws InterruptedException {
		waitforaction(Asset);
		WebElement element = driver.findElement(Asset);
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
		waitforaction(InputAssetSearch);
		driver.findElement(InputAssetSearch).clear();
		Thread.sleep(1000);
		driver.findElement(InputAssetSearch).sendKeys(assetName);
		WebElement iframe = driver.findElement(By.tagName("iframe"));
		driver.switchTo().frame(iframe);
		waitforaction(Delete);
		driver.findElement(Delete).click();

		waitforaction(YesDelete);
		driver.findElement(YesDelete).click();
	}

}
