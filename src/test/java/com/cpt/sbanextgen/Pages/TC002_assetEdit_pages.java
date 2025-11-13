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

public class TC002_assetEdit_pages extends BaseTest {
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
	
	public TC002_assetEdit_pages(WebDriver driver) {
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
        common.waitforaction(Summit);
		driver.findElement(Summit).click();
    }

    public void Click_asset_menu() {
        common.waitforaction(Asset);
		WebElement element = driver.findElement(Asset);
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }



	public void SearchAsset(String Asset, String Xpath) throws InterruptedException {
		common.waitforaction(InputAssetSearch);
		WebElement element = driver.findElement(InputAssetSearch);
		element.click();
		element.clear();
		element.sendKeys(Asset);
		Thread.sleep(3000);
		String xpathExpression2Classification = "//a[text()='" + Xpath + "']";
		WebElement optionToSelect2Classification = driver.findElement(By.xpath(xpathExpression2Classification));
		Thread.sleep(3000);
		optionToSelect2Classification.click();
	}

	public void EditView() throws InterruptedException {
		common.waitforaction(Edit);
		driver.findElement(Edit).click();
	}

	public void UpdateAssetName(String UpdateAssetname) throws InterruptedException {
		common.waitforaction(AssetName);
		WebElement assetname = driver.findElement(AssetName);
		assetname.click();
		assetname.clear();
		assetname.sendKeys(UpdateAssetname);
	}

	public void UpdateAbbName(String UpdateAbb) throws InterruptedException {
		common.waitforaction(Abbreviation);
		WebElement findElement = driver.findElement(Abbreviation);
		findElement.click();
		findElement.clear();
		findElement.sendKeys(UpdateAbb);
	}

	public void updateMandatoryField(String Type, String Manager, String Strategy) throws InterruptedException {
		Actions actions = new Actions(driver);
		common.waitforaction(SecurityType);
		WebElement type = driver.findElement(SecurityType);
		type.click();
		type.clear();
		// Asset Manager
		common.waitforaction(AssetManager);
		WebElement manager = driver.findElement(AssetManager);
		manager.click();
		manager.clear();
		// Strategy
		common.waitforaction(StrategyField);
		WebElement strategyfield = driver.findElement(StrategyField);
		strategyfield.click();
		strategyfield.clear();
	
	}

	public void updateNonMandatoryField(String InvestmentStatus, String AssetStatus, String PrimaryAnalyst,
			String SecondaryAnalyst, String AssetClass, String SubStrategy, String Sector, String SubSector,
			String Region, String Classification) throws InterruptedException {
		 Actions actions = new Actions(driver);

		    // InvestmentStatus
		    common.waitforaction(Invsestment_Status);
		    WebElement investmentStatusField = driver.findElement(Invsestment_Status);
		    actions.click(investmentStatusField).sendKeys(InvestmentStatus).sendKeys(Keys.ENTER).perform();

		    // AssetStatus
		    common.waitforaction(AssetStataus);
		    WebElement assetStatusField = driver.findElement(AssetStataus);
		    actions.click(assetStatusField).sendKeys(AssetStatus).sendKeys(Keys.ENTER).perform();

		    // PrimaryAnalyst
		    common.waitforaction(PrimaryAnalystField);
		    WebElement primaryAnalystField = driver.findElement(PrimaryAnalystField);
		    actions.click(primaryAnalystField).sendKeys(PrimaryAnalyst).sendKeys(Keys.ENTER).perform();

		    // SecondaryAnalyst
		    common.waitforaction(SecondaryAnalystField);
		    WebElement secondaryAnalystField = driver.findElement(SecondaryAnalystField);
		    actions.click(secondaryAnalystField).sendKeys(SecondaryAnalyst).sendKeys(Keys.ENTER).perform();

		    // AssetClass
		    common.waitforaction(AssetClassField);
		    WebElement assetClassField = driver.findElement(AssetClassField);
		    actions.click(assetClassField).sendKeys(AssetClass).sendKeys(Keys.ENTER).perform();

		    // SubStrategy
		    common.waitforaction(SubStrategyField);
		    WebElement subStrategyField = driver.findElement(SubStrategyField);
		    actions.click(subStrategyField).sendKeys(SubStrategy).sendKeys(Keys.ENTER).perform();

		    // Sector
		    common.waitforaction(SectorField);
		    WebElement sectorField = driver.findElement(SectorField);
		    actions.click(sectorField).sendKeys(Sector).sendKeys(Keys.ENTER).perform();

		    // SubSector
		    common.waitforaction(SubSectorField);
		    WebElement subSectorField = driver.findElement(SubSectorField);
		    actions.click(subSectorField).sendKeys(SubSector).sendKeys(Keys.ENTER).perform();

		    // Region
		    common.waitforaction(RegionField);
		    WebElement regionField = driver.findElement(RegionField);
		    actions.click(regionField).sendKeys(Region).sendKeys(Keys.ENTER).perform();

		    // Classification
		    common.waitforaction(ClassifiactionField);
		    WebElement classificationField = driver.findElement(ClassifiactionField);
		    actions.click(classificationField).sendKeys(Classification).sendKeys(Keys.ENTER).perform();
		}

	public void ClickUpdate() throws InterruptedException {

		common.waitforaction(Update);
		driver.findElement(Update).click();
	}

	
}
