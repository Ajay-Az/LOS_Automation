package phase1Modules;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import genericLibrary.Base_Class;
import genericLibrary.Utility_Modules.LoginUtility;
import genericLibrary.Utility_Modules.SchemeUtility;
import pomRepository.HomePage;

public class TC_SchemeCreation extends Base_Class {

    @Test
    public void createAssetFlow() throws Exception {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    	
    	// Step 1: Common login + role selection
        LoginUtility loginUtil = new LoginUtility(driver);
        loginUtil.loginToApplication("email_Sales", "password_Sales", "admin_Role", "2W");
        Reporter.log("", true);

        // Step 2: Validate home page
        HomePage homePage = new HomePage(driver);
        Thread.sleep(2000);
        wait.until(ExpectedConditions.visibilityOf(homePage.getDashboardBtn()));
        Assert.assertTrue(homePage.isHomePageDisplayed(), "User is not on home page");

    	// Scheme Creation	
        SchemeUtility schemeUtility = new SchemeUtility(driver);
        schemeUtility.createNewSchemeTemplate();;   // 👈 Single line to run full Create Asset flow
    }
}
