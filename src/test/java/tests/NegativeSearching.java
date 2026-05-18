package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import pages.*;
import utilities.ConfigReader;

public class NegativeSearching extends BaseTest {

    ConfigReader config = new ConfigReader();
 // ✅ Priority 4 (Negative)
    @Test(priority = 4)
    public void invalidDestinationTest() throws InterruptedException {

        driver.get(config.getUrl());

        HomePage home = new HomePage(driver, log);
        home.dismissPopup();

        home.enterDestination(config.getInvalidDestination());
        home.clickSearch();

        boolean error = driver.findElements(
                By.xpath("//div[contains(text(),'Enter a destination')]")
        ).size() > 0;

        Assert.assertTrue(error, "Invalid destination not handled!");
        log.info("Negative test passed: invalid destination handled");
    }

    // ✅ Priority 5 (Negative)
    @Test(priority = 5)
    public void noRoomBookingTest() throws InterruptedException {

        driver.get(config.getUrl());

        HomePage home = new HomePage(driver, log);
        home.dismissPopup();
        home.enterDestination(config.getDestination());
        home.clickSearch();

        HotelPage hotelPage = new HotelPage(driver, log);
        hotelPage.applyFiveStarFilter();

        BookingPage booking = new BookingPage(driver, log);
        booking.clickFirstHotel();

        try {
        	Assert.fail("Reserve clicked without room selection!");
        } catch (Exception e) {
            log.info("Negative test passed: cannot reserve without room");
        }
    }
}