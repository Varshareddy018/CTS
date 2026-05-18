package pages;
 
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
 
public class BookingPage {
    private WebDriver driver;
  
    
    @FindBy(xpath = "//div[@data-testid='property-card']")
    private List<WebElement> hotelCards;
 
    @FindBy(id = "hprt-table")
    private WebElement roomTable;
 
    @FindBy(name = "firstname")
    private WebElement firstNameInput;
 
    @FindBy(name = "lastname")
    private WebElement lastNameInput;
 
    @FindBy(name = "email")
    private WebElement emailInput;
 
    @FindBy(name = "phoneNumber")
    private WebElement phoneInput;
 
 
	private WebDriverWait wait;
	private Logger log;
 
    public BookingPage(WebDriver driver, Logger log) {
        this.driver = driver;
        this.log = log;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        PageFactory.initElements(driver, this);
    }
 
    public void clickFirstHotel() throws InterruptedException {
    
    	List<WebElement> cards = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                By.xpath("//div[@data-testid='property-card']")));
    	WebElement firstCard = cards.get(0);
    	
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});", firstCard);
 
        WebElement seeAvailability = firstCard.findElement(
                By.xpath(".//a[.//span[contains(text(),'See')]]"));
 
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", seeAvailability);
 
        // ---------- SWITCH TAB ----------
        Set<String> windows = driver.getWindowHandles();
        driver.switchTo().window(new ArrayList<>(windows).get(1));
        log.info(" Switched Tab");
 
        // ---------- SELECT ROOM ----------
        WebElement table = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("hprt-table")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", table);
 
        Thread.sleep(3000);
 
        List<WebElement> dropdowns = driver.findElements(By.xpath("//select[contains(@class,'hprt-nos-select')]"));
 
        WebElement dropdown = null;
        for (WebElement dd : dropdowns) {
            if (dd.isDisplayed()) {
                dropdown = dd;
                break;
            }
        }
 
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].value='1'; arguments[0].dispatchEvent(new Event('change'));", dropdown);
 
        Thread.sleep(3000);
        System.out.println(" Room Selected");
        log.info(" Room Selected");

        // ---------- CLICK RESERVE ----------
        WebElement reserveBtn = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//span[contains(text(),'reserve')]/ancestor::button")));
 
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", reserveBtn);
        System.out.println(" Reserve Button Clicked");
        log.info(" Reserve Button Clicked");

    }
    
    public void clickReserve() {
    	 WebElement reserveBtn = wait.until(ExpectedConditions.presenceOfElementLocated(
                 By.xpath("//span[contains(text(),'reserve')]/ancestor::button")));
  
         ((JavascriptExecutor) driver).executeScript("arguments[0].click();", reserveBtn);
         System.out.println(" Reserve Button Clicked");
         log.info(" Reserve Button Clicked");

    }
 
    public void fillForm(String firstName, String lastName, String email, String phone) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
 
        WebElement firstNameInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("firstname")));
        WebElement lastNameInput = driver.findElement(By.name("lastname"));
        WebElement emailInput = driver.findElement(By.name("email"));
        WebElement phoneInput = driver.findElement(By.name("phoneNumber"));
 
        firstNameInput.sendKeys(firstName);
        lastNameInput.sendKeys(lastName);
        emailInput.sendKeys(email);
        phoneInput.sendKeys(phone);
 
        System.out.println(" Form filled");
        log.info(" Form filled");
    }
 
}