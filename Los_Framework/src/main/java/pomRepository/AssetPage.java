package pomRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AssetPage {

    public AssetPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    // Create Asset Page ---->
    
    // --- Navigation and buttons ---
    @FindBy(xpath = "//a[normalize-space()='Assets']")
    public WebElement assetsTab;

    @FindBy(xpath = "(//button[normalize-space()='Add New Asset'])[1]")
    public WebElement addNewAssetButton;

    @FindBy(xpath = "//p[normalize-space()='Create Asset']")
    public WebElement createAssetPageHeader;

    // --- Dropdowns ---
    @FindBy(id = "formData.asset_product_id")
    public WebElement productDropdown;

    @FindBy(id = "formData.asset_category")
    public WebElement categoryDropdown;

    @FindBy(id = "formData.asset_type")
    public WebElement typeDropdown;

    @FindBy(id = "formData.asset_oem_id")
    public WebElement makerDropdown;

    // --- Input fields ---
    @FindBy(id = "formData.asset_name")
    public WebElement assetNameField;

    @FindBy(id = "formData.asset_model")
    public WebElement modelField;

    // --- Buttons ---
    @FindBy(xpath = "//span[normalize-space()='Set Asset Pricing']")
    public WebElement setPricingButton;
    
    
    // Create Asset Price Grid Page ---->
    
    @FindBy(xpath = "//p[normalize-space()='Create Price Grid']")
    public WebElement priceGridHeader;

    // --- Search Fields ---
    @FindBy(id = "formDataasset_price_states_ms-two-sides_selectableOptionsSearchInput")
    public WebElement stateSearchField;

    @FindBy(id = "formDataasset_price_cities_ms-two-sides_selectableOptionsSearchInput")
    public WebElement citySearchField;

    @FindBy(id = "formDataasset_price_dealers_ms-two-sides_selectableOptionsSearchInput")
    public WebElement dealerSearchField;

    // --- First Option after Search ---
    @FindBy(xpath = "//ul/li[1]")
    public WebElement firstOption;
    
    @FindBy(xpath = "//span[normalize-space()='Pricing Component']")
    public WebElement sampleHeader;

    // --- Inputs ---
    @FindBy(id = "formData.asset_price_final_price")
    public WebElement finalPriceField;

    @FindBy(id = "formData.asset_price_activate_on")
    public WebElement activatedOnField;

    // --- Submit Button ---
    @FindBy(xpath = "(//span[normalize-space()='Submit'])[1]")
    public WebElement submitButton;
}
