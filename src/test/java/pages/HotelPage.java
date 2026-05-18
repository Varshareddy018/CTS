package pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.ExcelUtil;
import org.apache.logging.log4j.Logger;

public class HotelPage {
    private WebDriver driver;
    private Logger log;
    @FindBy(xpath = "//div[text()='5 stars']")
    private WebElement fiveStarFilter;

    @FindBy(xpath = "//div[text()='Upper floors accessible by elevator']")
    private WebElement elevatorFilter;

    @FindBy(xpath = "//div[text()='Entire homes & apartments']")
    private WebElement homesFilter;

    public HotelPage(WebDriver driver, Logger log) {
        this.driver = driver;
        this.log = log;
        PageFactory.initElements(driver, this);
    }

    public void applyFiveStarFilter() throws InterruptedException {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", fiveStarFilter);
        Thread.sleep(2000);
        fiveStarFilter.click();
        System.out.println(" Applied 5-star filter");
        log.info(" Applied 5-star filter");
    }

    public void applyHomesFilter() throws InterruptedException {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", homesFilter);
        Thread.sleep(2000);
        homesFilter.click();
        System.out.println(" Applied Homes filter");
        log.info(" Applied Homes filter");
    }

    public void applyElevatorFilter() throws InterruptedException {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", elevatorFilter);
        Thread.sleep(2000);
        elevatorFilter.click();
        System.out.println(" Applied Elevator filter");
        log.info(" Applied Elevator filter");

    }
    
    public void topHotels() {
    	 List<WebElement> propertyCards = driver.findElements(org.openqa.selenium.By.xpath("//div[@data-testid='property-card']"));
         List<String> hotelDetailsList = new ArrayList<>();
         int count = 0;
         for (WebElement card : propertyCards) {
             if (count >= 3) break;
             try {
                 String hotelName = card.findElement(org.openqa.selenium.By.xpath(".//div[@data-testid='title']")).getText();
                 String totalPriceRaw = card.findElement(org.openqa.selenium.By.xpath(".//span[@data-testid='price-and-discounted-price']")).getText();
                 double totalPrice = Double.parseDouble(totalPriceRaw.replaceAll("[^0-9]", ""));
                 double pricePerNight = totalPrice / 3;
                 String details = String.format("Hotel %d: %s | Total: ₹%.2f | Per Night: ₹%.2f",
                         (count + 1), hotelName, totalPrice, pricePerNight);
                 hotelDetailsList.add(details);
                 count++;
             } catch (Exception e) {
                 continue;
             }
         }

         System.out.println("--- Top 3 Hotel Results ---");
         log.info("--- Top 3 Hotel Results ---");
         for (String hotel : hotelDetailsList) {
             System.out.println(hotel);
             log.info(hotel);
         }

         ExcelUtil.writeHotelsToExcel(hotelDetailsList, "C:\\Users\\2477089\\eclipse-workspace\\03\\TopHotels.xlsx");

    }
}
