package genericLibrary;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SelectDropdownUtility {

    WebDriver driver;

    public SelectDropdownUtility(WebDriver driver) {
        this.driver = driver;
    }

    public void selectFromChoicesDropdown(WebElement inputField, String optionText) {
        inputField.click();
        inputField.sendKeys(optionText);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        String xpath = "//div[contains(@class,'choices__item--selectable') and normalize-space(text())='" + optionText + "']";

        WebElement dropdownOption = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath))
        );

        dropdownOption.click();
    }
    
    public void selectFromChoicesDropdownUsingEnter(WebElement inputField, String optionText, int dropdownIndex) throws InterruptedException {
        JavaScriptUtil jsUtil = new JavaScriptUtil(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        Actions actions = new Actions(driver);

        // Step 1: Click the input to activate the dropdown
        Thread.sleep(1000);
        jsUtil.jsClick(inputField);
        Thread.sleep(500);

        // Step 2: Find the active input field (visible cloned input)
        WebElement searchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("(//div[contains(@class,'choices__list--dropdown')]//input[contains(@class,'choices__input--cloned')])[" + dropdownIndex + "]")
        ));

        // Step 3: Clear & type the option text
        jsUtil.jsClear(searchInput);
        jsUtil.jsSendkeys(optionText, searchInput);
        Thread.sleep(400);

        // 🔹 Step 3.1: Try adding a small space or ENTER to trigger dynamic results
        // Some dropdowns only populate after a key event
        actions.sendKeys(searchInput, " ").pause(Duration.ofMillis(200)).perform();  // send a space
        actions.sendKeys(searchInput, Keys.BACK_SPACE).pause(Duration.ofMillis(200)).perform(); // remove it back
        //actions.sendKeys(searchInput, Keys.ENTER).pause(Duration.ofMillis(300)).perform();

        // Step 4: Wait for the option to be visible/clickable
        WebElement targetOption = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//div[contains(@class,'choices__item--choice') and normalize-space(text())='" + optionText + "']")
        ));

        // Step 5: Select the option (double click for reliability)
        actions.moveToElement(targetOption).click().perform();

        // Optional: Add short wait for value to reflect in UI
        Thread.sleep(500);
    }

    
//    public void selectFromChoicesDropdownUsingEnter(WebElement inputField, String optionText, int dropdownIndex) throws InterruptedException {
//        JavaScriptUtil jsUtil = new JavaScriptUtil(driver);
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//
//        // Step 1: Click the outer wrapper (so drop-down opens)
//        Thread.sleep(1000);
//        jsUtil.jsClick(inputField);
//        Thread.sleep(500);
//        
//        // Step 2: Locate the dynamic visible input field
//        WebElement searchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
//        		By.xpath("(//div[contains(@class,'choices__list--dropdown')]//input[contains(@class,'choices__input--cloned')])["+dropdownIndex+"]")
//        ));
//        
//        // Step 3: Clear & Send Keys to the visible input
//        jsUtil.jsClear(searchInput);
//        jsUtil.jsSendkeys(optionText, searchInput);
//        Thread.sleep(500);
//        
//        // Step 4: Click the actual matching option
//        WebElement targetOption = wait.until(ExpectedConditions.elementToBeClickable(
//            By.xpath("//div[contains(@class,'choices__item--choice') and normalize-space(text())='"+optionText+"']")
//        ));
//        
//        Actions act = new Actions(driver);
//        act.moveToElement(targetOption).doubleClick().perform();
//    }
}