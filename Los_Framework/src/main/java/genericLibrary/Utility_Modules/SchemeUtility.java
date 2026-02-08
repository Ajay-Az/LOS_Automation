package genericLibrary.Utility_Modules;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

//import pomRepository.HomePage;
import pomRepository.SchemePage;
import pomRepository.AssetPage;
import pomRepository.HomePage;
import pomRepository.LeadCreationPage;

public class SchemeUtility {

    WebDriver driver;
    WebDriverWait wait;

    public SchemeUtility(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // ---------- Generic reusable methods ----------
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

    public void searchAndSelect(WebElement searchField, String value) {
        wait.until(ExpectedConditions.visibilityOf(searchField));
        searchField.click();
        searchField.clear();
        searchField.sendKeys(value);

        WebElement firstOption = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//li[contains(@class,'cursor-pointer') and contains(text(),'" + value + "')]")));
        firstOption.click();
    }

    // ---------- Business Flow: Create New Scheme Template ----------
    public void createNewSchemeTemplate() throws Exception {

        // Load test data from property file
        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream(
            "C:\\Users\\Ajay\\LOS_Automation\\Los_Framework\\src\\test\\resources\\propertyFile\\scheme.properties");
        prop.load(fis);

        // Initialize POMs
        SchemePage schemePage = new SchemePage(driver);
        AssetPage assetPage = new AssetPage(driver);
        HomePage homePage = new HomePage(driver);
        LeadCreationPage leadCreationPage = new LeadCreationPage(driver);

        // Step 1: Navigate to Scheme page
        clickElement(schemePage.getSchemeTab());
        homePage.getCollapseBar();
        wait.until(ExpectedConditions.visibilityOfElementLocated(
        	    By.xpath("//span[normalize-space()='New Scheme Template']")));
        
        // Step 2: Click on "New Scheme Template"
        clickElement(schemePage.getNewSchemeTemplateBtn());

        // Step 3: Validate the "Create Scheme Template" page
        wait.until(ExpectedConditions.visibilityOfElementLocated(
        	    By.xpath("//p[normalize-space()='Create Scheme']")));

        // Step 4: Enter Scheme Template Name
        leadCreationPage.scrollBy(200);
        enterText(schemePage.getSchemeNameField(), prop.getProperty("schemeName"));

        // Step 5: Select Product
        selectDropdown(schemePage.getProductDropdown(), prop.getProperty("product"));

        // Step 6: Click Dealer checkbox
        clickElement(schemePage.getDealerCheckbox());

        // Step 7: Validate Dealer dropdown is visible
        wait.until(ExpectedConditions.visibilityOfElementLocated(
        	    By.id("formData.scheme_basis_id")));

        // Step 8: Select Dealer
        selectDropdown(schemePage.getSelectDealerDropdown(), prop.getProperty("dealer"));

        // Step 9: Search and select State
        searchAndSelect(schemePage.getStateSearchBar(), prop.getProperty("state"));
        leadCreationPage.scrollBy(200);
        leadCreationPage.scrollBy(300);

        // Step 10: Search and select City
        searchAndSelect(schemePage.getCitySearchBar(), prop.getProperty("city"));
        leadCreationPage.scrollBy(200);

        // Step 11: Search and select OEM
        searchAndSelect(schemePage.getOemSearchBar(), prop.getProperty("oem"));
        leadCreationPage.scrollBy(200);

        // Step 12: Enter Min Loan Amount
        leadCreationPage.scrollBy(200);
        enterText(schemePage.getMinLoanAmtField(), prop.getProperty("minLoanAmt"));

        // Step 13: Enter Max Loan Amount
        enterText(schemePage.getMaxLoanAmtField(), prop.getProperty("maxLoanAmt"));

        // Step 14: Submit
        clickElement(schemePage.getSubmitBtn());

        System.out.println("✅ Scheme Template created successfully using property data!");
    }
}
