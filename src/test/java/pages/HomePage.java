package pages;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.ConfigReader;
import utilities.ScreenshotUtil;


public class HomePage {
    
	private WebDriver driver;
    private Logger log;
    ConfigReader config = new ConfigReader();
    
    @FindBy(xpath = "//button[@aria-label='Dismiss sign-in info.']")
    private WebElement dismissPopup;

    @FindBy(name = "ss")
    private WebElement destinationInput;
    
    @FindBy(xpath = "//button[@data-testid=\"searchbox-dates-container\"]")
    private WebElement clickDate;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement searchButton;

    @FindBy(xpath = "//span[@data-date='2026-05-22']")
    private WebElement hotelCheckInDate;
    @FindBy(xpath = "//span[@data-date='2026-05-26']")
    private WebElement hotelCheckOutDate;
    
    
    public HomePage(WebDriver driver, Logger log) {
        this.driver = driver;
        this.log = log;
        PageFactory.initElements(driver, this);
    }

    public void dismissPopup() {
        try {
            dismissPopup.click();
            System.out.println(" Popup dismissed");
            log.info(" Popup dismissed");
            ScreenshotUtil.takeScreenshot(driver, config.getScreenshotPath());
        } catch (Exception e) {
            System.out.println(" No popup appeared");
            log.info(" No popup appeared");
        }
    }

    public void enterDestination(String city) {
        destinationInput.click();
        destinationInput.sendKeys(city);
        System.out.println(" Destination entered: " + city);
        log.info(" Destination entered: " + city);

        
        clickDate.click();
        System.out.println(" Selecting Hotel Check-in/Check-out dates.");
        log.info(" Selecting Hotel Check-in/Check-out dates.");
        hotelCheckInDate.click();
        hotelCheckOutDate.click();
        System.out.println(" Date clicked");
        log.info(" Date clicked");
    }

    public void clickSearch() {
        searchButton.click();
        System.out.println(" Search clicked");
        log.info(" Search clicked");
    }
}
