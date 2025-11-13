package com.cpt.sbanextgen.Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

import com.cpt.sbanextgen.BaseTest;
import com.cpt.sbanextgen.CommonMethods;

public class TC001_assetAdd_page extends BaseTest {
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

	public TC001_assetAdd_page(WebDriver driver) {
		BaseTest.driver = driver;
	}

	

	public void ClickLogin() throws InterruptedException {
		common.click(Login);

	}

	public void Credentials(String email, String pass) throws InterruptedException {
		common.sendKeys(Email, email);
		common.sendKeys(Password, pass);

	}

	public void Click_Signin() {
		common.click(Summit);
		common.click(Summit);
	}

	public void Click_asset_menu() {
		common.click(Asset);
	}

	public void Click_Addbutton() {

		common.click(AddButton);
	}

	public void Enter_AssetName_Abb_Name(String asset, String Abbname) {
		common.sendKeys(AssetName, asset);
		common.sendKeys(Abbreviation, Abbname);

	}

	public void Entering_mandatory(String Type, String Manager, String Strategy) throws InterruptedException {
		// Security Type
		common.sendKeys(SecurityType, Type);

		// Asset Manager
		common.sendKeys(AssetManager, Manager);

		// Strategy
		common.sendKeys(StrategyField, Strategy);


	}

	public void Enter_nonmanotoryField(String InvestmentStatus, String AssetStatus, String PrimaryAnalyst,
			String SecondaryAnalyst, String AssetClass, String SubStrategy, String Sector, String SubSector,
			String Region, String Classification) throws InterruptedException {
		// InvestmentStatus
		waitforaction(Invsestment_Status);
		WebElement IS = driver.findElement(Invsestment_Status);
		Actions actions = new Actions(driver);
		actions.click(IS) 
		       .sendKeys(InvestmentStatus) 
		       .sendKeys(Keys.ENTER) 
		       .perform();

		// AssetStatus
		waitforaction(AssetStataus);
		WebElement AS = driver.findElement(AssetStataus);
		Actions actions1 = new Actions(driver);
		actions1.click(AS)
		        .sendKeys(AssetStatus)
		        .sendKeys(Keys.ENTER)
		        .perform();

		// PrimaryAnalyst
		waitforaction(PrimaryAnalystField);
		WebElement PA = driver.findElement(PrimaryAnalystField);
		Actions actions2 = new Actions(driver);
		actions2.click(PA)
		        .sendKeys(PrimaryAnalyst)
		        .sendKeys(Keys.ENTER)
		        .perform();

		// SecondaryAnalyst
		waitforaction(SecondaryAnalystField);
		WebElement SA = driver.findElement(SecondaryAnalystField);
		Actions actions3 = new Actions(driver);
		actions3.click(SA)
		        .sendKeys(SecondaryAnalyst)
		        .sendKeys(Keys.ENTER)
		        .perform();

		// AssetClass
		waitforaction(AssetClassField);
		WebElement AC = driver.findElement(AssetClassField);
		Actions actions4 = new Actions(driver);
		actions4.click(AC)
		        .sendKeys(AssetClass)
		        .sendKeys(Keys.ENTER)
		        .perform();

		// SubStrategy
		waitforaction(SubStrategyField);
		WebElement SS = driver.findElement(SubStrategyField);
		Actions actions5 = new Actions(driver);
		actions5.click(SS)
		        .sendKeys(SubStrategy)
		        .sendKeys(Keys.ENTER)
		        .perform();

		// Sector
		waitforaction(SectorField);
		WebElement SF = driver.findElement(SectorField);
		Actions actions6 = new Actions(driver);
		actions6.click(SF)
		        .sendKeys(Sector)
		        .sendKeys(Keys.ENTER)
		        .perform();

		// SubSector
		waitforaction(SubSectorField);
		WebElement SSF = driver.findElement(SubSectorField);
		Actions actions7 = new Actions(driver);
		actions7.click(SSF)
		        .sendKeys(SubSector)
		        .sendKeys(Keys.ENTER)
		        .perform();

		// Region
		waitforaction(RegionField);
		WebElement RF = driver.findElement(RegionField);
		Actions actions8 = new Actions(driver);
		actions8.click(RF)
		        .sendKeys(Region)
		        .sendKeys(Keys.ENTER)
		        .perform();

		// Classification
		waitforaction(ClassifiactionField);
		WebElement CF = driver.findElement(ClassifiactionField);
		Actions actions9 = new Actions(driver);
		actions9.click(CF)
		        .sendKeys(Classification)
		        .sendKeys(Keys.ENTER)
		        .perform();

	}

	public void Strategy_Description() {

		waitforaction(txtStrategydesc);
		driver.findElement(txtStrategydesc).sendKeys("Automation Test");
	}

	public void Click_Save() {
		waitforaction(Save);
		driver.findElement(Save).click();

	}

}
