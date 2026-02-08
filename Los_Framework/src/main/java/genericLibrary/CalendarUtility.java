package genericLibrary;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CalendarUtility {

	private WebDriver driver;
    @SuppressWarnings("unused")
	private WebDriverWait wait;

    public CalendarUtility(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    
public void selectDateFromCalendar(WebElement calendarButton, String dateStr) throws InterruptedException {
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

    // 1️⃣ Click the calendar button to open panel
    calendarButton.click();

    // 2️⃣ Parse date
    LocalDate date = LocalDate.parse(dateStr, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
    String day = String.valueOf(date.getDayOfMonth());
    //String month = date.getMonth().name().substring(0,3); // e.g., OCT
    //String year = String.valueOf(date.getYear());

    // 3️⃣ Wait until calendar panel is visible
    wait.until(ExpectedConditions.visibilityOfElementLocated(
        By.xpath("//div[contains(@class,'fi-fo-date-time-picker-panel')]")
    ));

    // 4️⃣ Optional: navigate to correct month/year if needed
    // Depending on your calendar HTML, add logic to click next/prev buttons here

    // 5️⃣ Click the day dynamically
    WebElement dayElement = wait.until(ExpectedConditions.elementToBeClickable(
    		By.xpath("//div[normalize-space(text())='" + day + "']")
    ));
    dayElement.click();
    Thread.sleep(1000);
}}
