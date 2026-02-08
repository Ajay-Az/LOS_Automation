package phase1Modules;

import java.awt.AWTException;
import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;
import genericLibrary.Base_Class;
import genericLibrary.Utility_Modules.LoginUtility;
import pomRepository.AddressDetails;
import pomRepository.HomePage;
import pomRepository.LeadCreationPage;
import pomRepository.QDE_Page;
import apiLibrary.APIResponces;

public class TC_2wTest extends Base_Class {

    @Test
    public void verifyTwoWheelerWorkflow() throws InterruptedException, AWTException, IOException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        //Common login + role selection
        LoginUtility loginUtil = new LoginUtility(driver);
        loginUtil.loginToApplication("fos_Email", "fos_Password", "fos_Role", "2W");
        Reporter.log("", true);

        // Step 11: Validate home page
        HomePage homePage = new HomePage(driver);
        wait.until(ExpectedConditions.visibilityOf(homePage.getCollapseBarValidation()));
        homePage.getCollapseBar();
        
        wait.until(ExpectedConditions.visibilityOf(homePage.getCreateNewLeadBtn()));
        Assert.assertTrue(homePage.getCreateNewLeadBtn().isDisplayed(), "User is not on home page");
        homePage.getCreateNewLeadBtn().click();
        
        // Verify we're on Sign In page
        LeadCreationPage leadCreationPage = new LeadCreationPage(driver);
        wait.until(ExpectedConditions.visibilityOf(leadCreationPage.getleadCreationPageHeader()));
        Assert.assertTrue(leadCreationPage.getleadCreationPageHeader().isDisplayed(), "Not in Lead Creation page");
        Reporter.log("Sucessfully landed on Lead Creation page", true);
        leadCreationPage.fillLeadForm();
        
        //QDE 
        QDE_Page qdePage = new QDE_Page(driver);
        leadCreationPage.scrollBy(200);
        wait.until(ExpectedConditions
                .elementToBeClickable(By.xpath("//button[contains(normalize-space(.),'QDE')]")));
        driver.navigate().refresh();
        wait.until(ExpectedConditions
                .elementToBeClickable(By.xpath("//h3[normalize-space(text())='Customer Details']")));
        
        // Enter OTP in the Phone field
        leadCreationPage.scrollBy(400);
        qdePage.PhoneNumberCheckBox();
        qdePage.SendOtpBtn().click();
        String custPhoneNumber = genericLibrary.PropertyFileReader.getValueProperty("cust_Phone");
        String custEmail = genericLibrary.PropertyFileReader.getValueProperty("cust_Email");
        String custPan = genericLibrary.PropertyFileReader.getValueProperty("cust_Pan");
        String phoneOtp = APIResponces.fetchOtp(custPhoneNumber);
        qdePage.getPhoneOtpInputField().sendKeys(phoneOtp);
        qdePage.getVerifyOtpBtn().click();
        Thread.sleep(1000);
        wait.until(ExpectedConditions
        		.elementToBeClickable(By.xpath("//button[@title='Verify' and contains(@class, 'fi-icon-btn')]")));
        
        // PAN Verification
        // Step 1: Enter PAN
        qdePage.getTxtPanTextfield().clear();
        qdePage.getTxtPanTextfield().sendKeys(custPan);

        // Step 2: Click Verify
        new WebDriverWait(driver, Duration.ofSeconds(20))
                .until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[@title='Verify' and contains(@class, 'fi-icon-btn')])")));
        qdePage.getVerifyPanButton().click();

        // Step 3: Wait until PAN is verified
        WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(20));
        String dynamicXpath = "(//button[@title='Verified' and contains(@class, 'fi-icon-btn')])";

        wait2.until(ExpectedConditions.attributeToBe(
                By.xpath(dynamicXpath),  // pass the locator directly
                "title",
                "Verified"
        ));
        System.out.println("✅ PAN Verified, moving to next step.");
        
        
        Thread.sleep(1000);
        wait.until(ExpectedConditions
        		.visibilityOf(qdePage.getVerifyEmailButton())); 
        qdePage.getVerifyEmailButton().click();
        Thread.sleep(4000);
        String emailOtp = APIResponces.fetchOtp(custEmail);
        qdePage.getEmailOtpInputField().sendKeys(emailOtp);
        qdePage.getEmailOtpVerifyBtn().click();
      
        qdePage.clickDobCalendarButton();
        new Select(qdePage.getGenderDropdown()).selectByVisibleText("Male");
        new Select(qdePage.getSalutationDropdown()).selectByVisibleText("Mr.");
        leadCreationPage.scrollBy(400);
        new Select(qdePage.getAssetFromDropdown()).selectByVisibleText("Ather");
        wait.until(ExpectedConditions
        		.visibilityOf(qdePage.getAssetCategory()));
        leadCreationPage.scrollBy(400);
        Thread.sleep(1000);
        qdePage.getLoanAmount();
        qdePage.getTenure();
        leadCreationPage.scrollBy(200);
        Thread.sleep(1000);
        qdePage.performSchemeSelection("Ather");
        Thread.sleep(1000);
        leadCreationPage.scrollToTop();

        // Step 1: Click's QDE Save Button
        qdePage.clickSaveButton();
        System.out.println("💾 Save button clicked, waiting for KYC page...");

        // Step 2: Wait until 'Consent' element (KYC page) is visible
        By kycConsentLocator = By.xpath("//span[normalize-space()='Consent']");
        wait2.until(ExpectedConditions.visibilityOfElementLocated(kycConsentLocator));
        System.out.println("✅ KYC page loaded");

        // Step 3: Pause automation for manual KYC verification
        System.out.println("⚠️ Please complete KYC manually (Digilocker or CKYC, etc).");
        System.out.println("Press ENTER in the console after completing manual KYC to continue...");

        // Wait for user input to continue
        try {
            System.in.read(); // waits until ENTER key is pressed
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Address Details
        // Permanent Address:
        AddressDetails addressDetails = new AddressDetails(driver);
        leadCreationPage.scrollBy(300);
        addressDetails.getAddressLineOne();
        addressDetails.getAddressLineTwo();
        addressDetails.getTxtPincode();
        new Select(addressDetails.getTxtOwnershipStatus()).selectByVisibleText("Owned");
        Thread.sleep(1000);
        new Select(addressDetails.getTxtResidentialStability()).selectByIndex(1);
        new Select(addressDetails.getPermanentDocumentCategoryDropdown()).selectByIndex(1);
        Thread.sleep(1000);
        new Select(addressDetails.getPermanentDocumentTypeDropdown()).selectByIndex(1);
        leadCreationPage.scrollBy(300);
        addressDetails.clickSameAsPermanentAddress();
        leadCreationPage.scrollBy(400);
        new Select(addressDetails.getCurrentDocumentCategoryDropdown()).selectByIndex(1);
        Thread.sleep(1000);
        new Select(addressDetails.getCurrentDocumentTypeDropdown()).selectByIndex(1);
        leadCreationPage.scrollBy(400);
        new Select(addressDetails.getPreferredCommunicationAddressDropdown()).selectByIndex(1);
        leadCreationPage.scrollToTop();
        addressDetails.clickSaveButton();
        
        // Additional Details
        
        
        //RobotClassUtils.trackMousePosition();
        //driver.navigate().refresh();
    }
    }
