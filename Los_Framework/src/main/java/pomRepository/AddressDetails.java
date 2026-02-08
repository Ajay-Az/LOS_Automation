package pomRepository;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import genericLibrary.SelectDropdownUtility;

public class AddressDetails {

    WebDriver driver;
    SelectDropdownUtility dropdownUtil;

    public AddressDetails(WebDriver driver) {
        PageFactory.initElements(driver, this);
        this.driver = driver;
        dropdownUtil = new SelectDropdownUtility(driver);
    }

    @FindBy(id = "permanentAddress.address_line_1") private WebElement txtAddressLineOne;
    public void getAddressLineOne() {
         txtAddressLineOne.sendKeys("Bangalore");
   }
    @FindBy(id = "permanentAddress.address_line_2") private WebElement txtAddressLineTwo;
    public void getAddressLineTwo() {
    	txtAddressLineTwo.sendKeys("Karnataka");
   }
    @FindBy(id = "permanentAddress.pincode") private WebElement txtPincode;
    public void getTxtPincode() {
    	txtPincode.sendKeys("560061");
   }
    @FindBy(id = "permanentAddress.ownership_status") private WebElement txtOwnershipStatus;
    public WebElement  getTxtOwnershipStatus() {
    	return txtOwnershipStatus;
   }
    @FindBy(id = "permanentAddress.residential_stability") private WebElement ddlResidentialStability;
    public WebElement  getTxtResidentialStability() {
    	return ddlResidentialStability;
   }
    @FindBy(id = "permanentAddress.document_category") private WebElement ddlPermanentDocumentCategory;
    public WebElement  getPermanentDocumentCategoryDropdown() {
    	return ddlPermanentDocumentCategory;
   }
    @FindBy(id = "permanentAddress.document_type") private WebElement ddlPermanentDocumentType;
    public WebElement  getPermanentDocumentTypeDropdown() {
    	return ddlPermanentDocumentType;
   }
    @FindBy(id = "same_as_permenant") private WebElement txtSameAsPermanentAddress;
    public void  clickSameAsPermanentAddress() {
    	txtSameAsPermanentAddress.click();
    }
    @FindBy(id = "currentAddress.document_category") private WebElement ddlCurrentDocumentCategory;
    public WebElement  getCurrentDocumentCategoryDropdown() {
    	return ddlCurrentDocumentCategory;
   }
    @FindBy(id = "currentAddress.document_type") private WebElement ddlCurrentDocumentType;
    public WebElement  getCurrentDocumentTypeDropdown() {
    	return ddlCurrentDocumentType;
   }
    @FindBy(id = "profile_preferred_communication_address") private WebElement ddlPreferredCommunicationAddress;
    public WebElement  getPreferredCommunicationAddressDropdown() {
    	return ddlPreferredCommunicationAddress;
   }
    @FindBy(xpath = "(//span[normalize-space()='Save'])[4]") private WebElement btnSave;
    public void clickSaveButton() {
    	btnSave.click();
   }
    
    public void scrollToTop() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0)");
    }
}
