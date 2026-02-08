package pomRepository;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import genericLibrary.SelectDropdownUtility;

public class QDE_Page {

    WebDriver driver;
    SelectDropdownUtility dropdownUtil;

    public QDE_Page(WebDriver driver) {
        PageFactory.initElements(driver, this);
        this.driver = driver;
        dropdownUtil = new SelectDropdownUtility(driver);
    }

    @FindBy(xpath = "//span[contains(text(),'I agree to the')]/preceding-sibling::input[@type='checkbox']") private WebElement phoneNumberCheckBox;
    public void PhoneNumberCheckBox() {
        phoneNumberCheckBox.click();
    }
    
    @FindBy(xpath = "(//button[contains(@class, 'fi-icon-btn') and contains(@class, 'text-custom-500') and contains(@class, 'fi-color-primary')])[1]") 
    private WebElement sendOtpBtn;
    public WebElement SendOtpBtn() {
        return sendOtpBtn;
    }
    
    @FindBy(xpath = "//input[@label='Enter OTP' and @type='text' and @maxlength='4']") private WebElement phoneOtpInputField;
    public WebElement getPhoneOtpInputField() {
        return phoneOtpInputField;
    }
    
    @FindBy(xpath = "(//input[@type='text' and @maxlength='4'])[2]") private WebElement emailOtpInputField;
    public WebElement getEmailOtpInputField() {
        return emailOtpInputField;
    }
    
    @FindBy(xpath = "(//span[normalize-space(text())='Verify OTP'])[2]") private WebElement emailOtpVerifyBtn;
    public WebElement getEmailOtpVerifyBtn() {
        return emailOtpVerifyBtn;
    }
    @FindBy(xpath = "(//span[normalize-space()='Verify OTP'])[1]") private WebElement verifyOtpBtn;
    public WebElement getVerifyOtpBtn() {
        return verifyOtpBtn;
    }
    @FindBy(xpath = "//input[@placeholder='Enter PAN Number']") private WebElement txtPanTextfield;
    public WebElement getTxtPanTextfield() {
        return txtPanTextfield;
    }
    @FindBy(xpath = "(//button[@title='Verify' and contains(@class, 'fi-icon-btn')])") private WebElement btnVerifyPan;
    public WebElement getVerifyPanButton() {
        return btnVerifyPan;
    }
    @FindBy(xpath = "//button[@type='button' and contains(@class,'fi-icon-btn') and contains(@class,'blink')]") private WebElement verifyEmailButton;
    public WebElement getVerifyEmailButton() {
        return verifyEmailButton;
    }
    @FindBy(xpath = "//button[contains(normalize-space(.),'QDE')]") private WebElement btnQdeHeader;
    public WebElement getQdeHeaderButton() {
        return btnQdeHeader;
    }
    public WebElement clickQdeHeaderButton() {
         return btnQdeHeader;
    }
    @FindBy(id = "profile_dob") private WebElement btnDobCalendar;
    public void clickDobCalendarButton() {
         btnDobCalendar.click();
         Actions actions = new Actions(driver);
         // Enter the date "01 10 2000" using keyboard keys
         actions.sendKeys("01").sendKeys("10").sendKeys("2000").perform();
    }
    @FindBy(id = "profile_gender") private WebElement genderDropdown;
    public WebElement getGenderDropdown() {
        return genderDropdown;
   }
    @FindBy(id = "profile_salutation") private WebElement salutationDropdown;
    public WebElement getSalutationDropdown() {
        return salutationDropdown;
   }
    @FindBy(id = "selected_asset") private WebElement assetDropdown;
    public WebElement getAssetFromDropdown() {
        return assetDropdown;
   }
    @FindBy(id = "asset_category") private WebElement txtAssetCategory;
    public WebElement getAssetCategory() {
        return txtAssetCategory;
   }
    @FindBy(id = "loan_amount") private WebElement txtLoanAmount;
    public void getLoanAmount() {
    	txtLoanAmount.sendKeys("100000");
   }
    @FindBy(id = "tenure") private WebElement txtTenure;
    public void getTenure() {
    	txtTenure.sendKeys("12");
    	txtTenure.sendKeys(Keys.ENTER);
   }
    @FindBy(xpath = "(//span[normalize-space()='Get scheme'])[1]")
    private WebElement btnGetScheme;

    @FindBy(id = "selected_scheme") // adjust your locator
    private WebElement ddlScheme;

    @FindBy(id = "selected_price_grid") // adjust your locator
    private WebElement ddlPriceGrid;

    public WebElement getBtnGetScheme() { return btnGetScheme; }
    public WebElement getDdlScheme() { return ddlScheme; }
    public WebElement getDdlPriceGrid() { return ddlPriceGrid; }
    
    public void performSchemeSelection(String schemeValue) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        // Step 1: Wait until Get Scheme button is enabled and click
        wait.until(ExpectedConditions.elementToBeClickable(getBtnGetScheme()));
        getBtnGetScheme().click();
        System.out.println("✅ Get Scheme button clicked");

        // Step 2: Wait until Scheme dropdown is enabled and select scheme
        wait.until(ExpectedConditions.elementToBeClickable(getDdlScheme()));
        Select schemeDropdown = new Select(getDdlScheme());
        schemeDropdown.selectByVisibleText(schemeValue);
        System.out.println("✅ Scheme selected: " + schemeValue);

        // Step 3: Wait until Price Grid dropdown is enabled and select price grid
        wait.until(ExpectedConditions.elementToBeClickable(getDdlPriceGrid()));
        Select priceGridDropdown = new Select(getDdlPriceGrid());
        priceGridDropdown.selectByIndex(1);
        System.out.println("✅ Price Grid selected");
    }
    @FindBy(xpath = "(//span[normalize-space()='Save'])[3]") private WebElement btnSave;
    public void clickSaveButton() {
    	btnSave.click();
   }
    public void scrollToTop() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0)");
    }
}
