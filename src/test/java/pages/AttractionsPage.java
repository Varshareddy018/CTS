package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.apache.logging.log4j.Logger;


public class AttractionsPage {
    private WebDriver driver;
    private Logger log;
    
    @FindBy(id = "attractions")
    private WebElement attractionsLink;

    @FindBy(xpath = "//input[@data-testid='search-input-field']")
    private WebElement searchInput;

    @FindBy(xpath = "//div[@role='listbox']//button[@role='option'][.//div[normalize-space()='Nairobi, Kenya']]")
    private WebElement nairobiOption;

    @FindBy(xpath = "//div[text()='Dates']")
    private WebElement clickDate;

    @FindBy(xpath = "//span[@data-date=\"2026-05-22\"]")
    private WebElement hotelCheckInDate;
    
    @FindBy(xpath = "//span[@data-date='2026-05-26']")
    private WebElement hotelCheckOutDate;
    
    @FindBy(xpath = "//button[@data-testid=\"search-button\"]")
    private WebElement clickSearch;
    
    
    @FindBy(xpath = "//h3[@data-testid='card-title']//a[contains(text(),'Nairobi')]")
    private WebElement safariTour;

    @FindBy(xpath = "//button[@data-testid='select-ticket' and @aria-label='Select 4*4 Safari Jeep Tour']")
    private WebElement selectTicketBtn;

    @FindBy(name = "firstName")
    private WebElement firstNameInput;

    @FindBy(name = "lastName")
    private WebElement lastNameInput;

    @FindBy(name = "email")
    private WebElement emailInput;

    @FindBy(name = "phone__number")
    private WebElement phoneInput;

    @FindBy(xpath = "//button[@type='submit' and .//span[text()='Payment details']]")
    private WebElement completeBookingBtn;

    public AttractionsPage(WebDriver driver, Logger log) {
        this.driver = driver;
        this.log = log;
        PageFactory.initElements(driver, this);
    }

    public void goToAttractions() {
        attractionsLink.click();
        System.out.println(" Navigated to Attractions");
        log.info(" Navigated to Attractions");
        
    }

    public void searchAttraction(String city) throws InterruptedException {
    	Thread.sleep(2000);
    	searchInput.sendKeys(city);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        WebElement option = wait.until(
            ExpectedConditions.elementToBeClickable(nairobiOption)
        );
        option.click();

        System.out.println(" Attraction searched: " + city);
        log.info(" Attraction searched: " + city);
    }

    
    public void selectDate(String checkIn, String checkOut) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        // Step 1: Ensure calendar is open
        if (driver.findElements(By.cssSelector("div[role='dialog'][aria-label='Select dates']")).isEmpty()) {
            clickDate.click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("div[role='dialog'][aria-label='Select dates']")
            ));
        }

        System.out.println(" Calendar opened");
        log.info(" Calendar opened");

        // Step 2: Select check-in date
        WebElement checkInDate = wait.until(
            ExpectedConditions.elementToBeClickable(By.xpath("//span[@data-date='" + checkIn + "']"))
        );
        checkInDate.click();

        // Step 3: Select check-out date
        WebElement checkOutDate = wait.until(
            ExpectedConditions.elementToBeClickable(By.xpath("//span[@data-date='" + checkOut + "']"))
        );
        checkOutDate.click();

        System.out.println(" Dates selected: " + checkIn + " to " + checkOut);
        log.info(" Dates selected: " + checkIn + " to " + checkOut);
    }



    public void selectSafariTour() {
    	clickSearch.click();
    	safariTour.click();
        for (String window : driver.getWindowHandles()) {
            driver.switchTo().window(window);
        }
        System.out.println(" Safari Tour selected");
        log.info(" Safari Tour selected");
    }

    public void selectTicket() {
        
        driver.findElement(By.xpath("//button[@data-testid=\"select-ticket\"]")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
  
     WebElement adultRow = wait.until(
         ExpectedConditions.presenceOfElementLocated(
             By.xpath("//div[@data-testid='ticket-selector-row'][.//label[contains(text(),'Adult (age 15-49)')]]")
         )
     );

    
     WebElement plusBtn = adultRow.findElements(By.tagName("button")).get(1);
     wait.until(ExpectedConditions.elementToBeClickable(plusBtn)).click();
     System.out.println(" Increased ticket count");
     log.info(" Increased ticket count");
     driver.findElement(By.xpath("//button[@data-testid=\"select-ticket\"]")).click();

    }

    public void fillBookingForm(String firstName, String lastName, String email, String phone) {
        firstNameInput.sendKeys(firstName);
        lastNameInput.sendKeys(lastName);
        emailInput.sendKeys(email);
        phoneInput.sendKeys(phone);
        System.out.println(" Booking form filled");
        log.info(" Booking form filled");
    }

    public void completeBooking() {
        try {
            if (completeBookingBtn.isDisplayed()) {
                System.out.println(" TEST PASS: Complete booking button is visible");
                log.info(" TEST PASS: Complete booking button is visible");
            }
        } catch (Exception e) {
            System.out.println(" TEST FAIL: Complete booking button not visible");
            log.info(" TEST FAIL: Complete booking button not visible");
        }
    }
}
