package pomRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SchemePage {

    WebDriver driver;

    public SchemePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // ---------- Locators ----------

    // Scheme main tab (to navigate into the Scheme page)
    @FindBy(xpath = "//span[normalize-space()='Schemes']")
    public WebElement schemeTab;

    // Button to create new scheme template
    @FindBy(xpath = "//span[normalize-space()='New Scheme Template']")
    public WebElement newSchemeTemplateBtn;

    // Header of Create Scheme Template page
    @FindBy(xpath = "//p[normalize-space()='Create Scheme']")
    public WebElement createSchemeHeader;

    // Scheme Template Name input field
    @FindBy(id = "formData.scheme_template_name")
    public WebElement schemeNameField;

    // Product dropdown
    @FindBy(id = "formData.scheme_product_id")
    public WebElement productDropdown;

    // Dealer checkbox
    @FindBy(id = "formData.scheme_basis-dealer")
    public WebElement dealerCheckbox;

    // Dealer dropdown (visible only after Dealer checkbox is clicked)
    @FindBy(id = "formData.scheme_basis_id")
    public WebElement selectDealerDropdown;

    // Search field for State
    @FindBy(id = "formDatascheme_states_ms-two-sides_selectableOptionsSearchInput")
    public WebElement stateSearchBar;

    // Search field for City
    @FindBy(id = "formDatascheme_cities_ms-two-sides_selectableOptionsSearchInput")
    public WebElement citySearchBar;

    // Search field for OEM
    @FindBy(id = "formDatascheme_oems_ms-two-sides_selectableOptionsSearchInput")
    public WebElement oemSearchBar;

    // Minimum Loan Amount field
    @FindBy(id = "formData.scheme_loan_amount_min")
    public WebElement minLoanAmtField;

    // Maximum Loan Amount field
    @FindBy(id = "formData.scheme_loan_amount_max")
    public WebElement maxLoanAmtField;

    // Submit button
    @FindBy(xpath = "//span[normalize-space()='Submit']")
    public WebElement submitBtn;


    // ---------- Getter Methods (optional for encapsulation) ----------

    public WebElement getSchemeTab() {
        return schemeTab;
    }

    public WebElement getNewSchemeTemplateBtn() {
        return newSchemeTemplateBtn;
    }

    public WebElement getCreateSchemeHeader() {
        return createSchemeHeader;
    }

    public WebElement getSchemeNameField() {
        return schemeNameField;
    }

    public WebElement getProductDropdown() {
        return productDropdown;
    }

    public WebElement getDealerCheckbox() {
        return dealerCheckbox;
    }

    public WebElement getSelectDealerDropdown() {
        return selectDealerDropdown;
    }

    public WebElement getStateSearchBar() {
        return stateSearchBar;
    }

    public WebElement getCitySearchBar() {
        return citySearchBar;
    }

    public WebElement getOemSearchBar() {
        return oemSearchBar;
    }

    public WebElement getMinLoanAmtField() {
        return minLoanAmtField;
    }

    public WebElement getMaxLoanAmtField() {
        return maxLoanAmtField;
    }

    public WebElement getSubmitBtn() {
        return submitBtn;
    }
}
