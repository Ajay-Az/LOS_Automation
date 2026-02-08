package pomRepository;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import genericLibrary.JavaScriptUtil;

public class RoleSelectionPage {

	public static String product = null;

	private WebDriver driver;

    public RoleSelectionPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void selectRole(String roleName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String dynamicXpath = String.format("//span[normalize-space(text())='%s']", roleName);

        // Wait for element to be visible
        WebElement roleElement = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.xpath(dynamicXpath))
        );

        // Click using JS
        JavaScriptUtil jsUtil = new JavaScriptUtil(driver);
        jsUtil.jsClick(roleElement);

        System.out.println("✅ Selected role: " + roleName);
    }
    
    public void selectProductByText(String product) {
        String dynamicXPath = "//span[text()='" + product + "']";
        WebElement productButton = driver.findElement(By.xpath(dynamicXPath));
        
        JavaScriptUtil jsUtil = new JavaScriptUtil(driver);
        jsUtil.jsClick(productButton);     
    }

    @FindBy(xpath = "//span[normalize-space(text())='Proceed']") private WebElement proceedButton;
    public WebElement clickProceed() {
    	JavaScriptUtil jsUtil = new JavaScriptUtil(driver);
        jsUtil.jsClick(proceedButton);
        return proceedButton;
    }
}