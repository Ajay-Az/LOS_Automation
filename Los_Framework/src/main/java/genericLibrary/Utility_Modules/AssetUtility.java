package genericLibrary.Utility_Modules;

import java.io.FileInputStream;
import java.util.Properties;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import genericLibrary.CalendarUtility;
import genericLibrary.SelectDropdownUtility;
import pomRepository.AssetPage;
import pomRepository.HomePage;
import pomRepository.LeadCreationPage;

public class AssetUtility {

    WebDriver driver;
    WebDriverWait wait;

    public AssetUtility(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // --- Generic reusable methods ---
    public void selectDropdown(WebElement dropdown, String value) {
        wait.until(ExpectedConditions.visibilityOf(dropdown));
        new Select(dropdown).selectByVisibleText(value);
    }

    public void enterText(WebElement field, String value) {
        wait.until(ExpectedConditions.visibilityOf(field));
        field.clear();
        field.sendKeys(value);
    }

    public void clickElement(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element));
        element.click();
    }
    
    // Generate a readable, unique name (works for Asset Name or Model)
    public String generateReadableName(String baseName) {
        String date = new java.text.SimpleDateFormat("ddMMM_HHmmss").format(new java.util.Date());
        return baseName + "_" + date;
    }

    public void searchAndSelect(WebElement searchField, String value) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // 1️⃣ Click & clear the search field
        searchField.click();
        searchField.clear();
        searchField.sendKeys(value);

        // 2️⃣ Wait for the dropdown results to appear and get the first matching li
        WebElement firstOption = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//li[contains(@class,'cursor-pointer') and contains(text(), '" + value + "')]")
        ));

        // 3️⃣ Click the first matching option
        firstOption.click();
    }

    // --- Business flow method ---
    public void createNewAsset() throws Exception {

        // Load data from property file
        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream(
        	    "C:\\Users\\Ajay\\LOS_Automation\\Los_Framework\\src\\test\\resources\\propertyFile\\asset.properties");        
        prop.load(fis);

        // Initialize POMs
        AssetPage assetPage = new AssetPage(driver);
        HomePage homePage = new HomePage(driver);
        LeadCreationPage leadCreationPage = new LeadCreationPage(driver);
        CalendarUtility calendarUtility = new CalendarUtility(driver);
        
        // Step 1: Navigate to Asset section and open create page
        clickElement(assetPage.assetsTab);
        
        homePage.getCollapseBar();
        clickElement(assetPage.addNewAssetButton);
        wait.until(ExpectedConditions.visibilityOfElementLocated(
        	    By.xpath("//p[normalize-space()='Create Asset']")));

        // Step 2: Fill Asset details
        leadCreationPage.scrollBy(200);
        selectDropdown(assetPage.productDropdown, prop.getProperty("product"));
        selectDropdown(assetPage.categoryDropdown, prop.getProperty("category"));
        selectDropdown(assetPage.typeDropdown, prop.getProperty("type"));
        
        SelectDropdownUtility dropdownUtil = new SelectDropdownUtility(driver);
        dropdownUtil.selectFromChoicesDropdownUsingEnter(assetPage.makerDropdown, prop.getProperty("maker"), 1);
        //selectDropdown(assetPage.makerDropdown, prop.getProperty("maker"));
        String assetName = generateReadableName(prop.getProperty("assetName"));
        enterText(assetPage.assetNameField, assetName);
        String assetModel = generateReadableName(prop.getProperty("model"));
        enterText(assetPage.modelField, assetModel);
        //enterText(assetPage.modelField, prop.getProperty("model"));

        // Step 3: Click Set Asset Pricing
        leadCreationPage.scrollBy(200);
        clickElement(assetPage.setPricingButton);
        wait.until(ExpectedConditions.visibilityOfElementLocated(
        	    By.xpath("//p[normalize-space()='Create Price Grid']")));
        
        // Step 4: Fill Price Grid details
        searchAndSelect(assetPage.stateSearchField, prop.getProperty("state"));
        leadCreationPage.scrollBy(400);
        searchAndSelect(assetPage.citySearchField, prop.getProperty("city"));
        leadCreationPage.scrollBy(400);
        searchAndSelect(assetPage.dealerSearchField, prop.getProperty("dealer"));
        leadCreationPage.scrollBy(400);
        enterText(assetPage.finalPriceField, prop.getProperty("finalPrice"));
        assetPage.sampleHeader.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(
        	    By.xpath("//div[contains(@class,'fi-fo-field-wrp-helper-text') and contains(text(),'In words')]")));
        calendarUtility.selectDateFromCalendar(assetPage.activatedOnField, prop.getProperty("activatedOn"));
        assetPage.sampleHeader.click();
        Thread.sleep(1000);

        // Step 5: Submit Asset
        clickElement(assetPage.submitButton);

        // Optional: Add validation if needed
        System.out.println("✅ Asset created successfully using property data!");
    }
}
