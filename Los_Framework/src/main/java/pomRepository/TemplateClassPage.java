package pomRepository;

import java.io.File;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TemplateClassPage {

	private WebDriver driver;
    public TemplateClassPage(WebDriver driver) {
    	this.driver = driver; 
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//a[normalize-space()='Template Classes']")
    private WebElement templateClassesTab;

    @FindBy(xpath = "//span[normalize-space()='New template class']") private WebElement newTemplateBtn;
    public WebElement getNewTemplateBtn() 
    {
    	return newTemplateBtn;
    }
    public void clickNewTemplateButton() {
    	newTemplateBtn.click();
    }

    @FindBy(xpath = "//h1[contains(text(),'Create Template Class')]")
    private WebElement createTemplateHeader;

    @FindBy(xpath = "//button[normalize-space()='Create Templates']")
    private WebElement createTemplateBtn;
    public WebElement getCreateTemplateBtn() 
    {
    	return createTemplateBtn;
    }
    public void clickCreateTemplateBtn() {
        createTemplateBtn.click();
    }

    @FindBy(xpath = "//p[normalize-space()='The name field is required.']")
    private WebElement nameMandatoryMsg;

    @FindBy(xpath = "//p[normalize-space()='The upload File field is required.']")
    private WebElement uploadFileMandatoryMsg;

    @FindBy(xpath = "//p[normalize-space()='The product field is required.']")
    private WebElement productMandatoryMsg;
    public boolean mandatoryFieldMessagesDisplayed() {
        return nameMandatoryMsg.isDisplayed()
        	&& uploadFileMandatoryMsg.isDisplayed()
        	&& productMandatoryMsg.isDisplayed();
    }

    @FindBy(id = "data.name")
    private WebElement nameTextField;
    public void enterName(String name) {
        nameTextField.sendKeys(name);
    }

    @FindBy(id = "data.template_status")
    private WebElement statusDropdown;
    public void selectStatus(String status) {
        statusDropdown.sendKeys(status);
    }

    @FindBy(id = "data.template_product")
    private WebElement productDropdown;
    public void selectProduct(String product) {
        productDropdown.sendKeys(product);
    }

    @FindBy(id = "data.workflow")
    private WebElement workflowDropdown;

    @FindBy(id = "data.stage")
    private WebElement stageDropdown;

    @FindBy(id = "data.status")
    private WebElement templateStatusDropdown;

    @FindBy(id = "data.document_class")
    private WebElement documentClassDropdown;
    public void selectDocumentClass(String docClassName) {
        documentClassDropdown.sendKeys(docClassName);
    }

    @FindBy(css = "input.filepond--browser") private WebElement uploadFile;
    public void uploadTemplateFileBtn(String filePath) {
        JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
        jsExecutor.executeScript("arguments[0].style.display = 'block'; arguments[0].style.visibility = 'visible';", uploadFile);
        uploadFile.sendKeys(new File(filePath).getAbsolutePath());
        jsExecutor.executeScript("arguments[0].style.display = 'none'; arguments[0].style.visibility = 'hidden';", uploadFile);
    }

    public void clickTemplateClassesTab() {
        templateClassesTab.click();
    }

    public boolean isCreateTemplateHeaderDisplayed() {
        return createTemplateHeader.isDisplayed();
    }

    public void selectWorkflow(String workflow) {
        workflowDropdown.sendKeys(workflow);
    }

    public void selectStage(String stage) {
        stageDropdown.sendKeys(stage);
    }

    public void selectTemplateStatus(String status) {
        templateStatusDropdown.sendKeys(status);
    }
}
