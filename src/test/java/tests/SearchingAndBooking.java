package tests;

import base.BaseTest;

import org.testng.annotations.Test;

import pages.*;
import utilities.ScreenshotUtil;
import utilities.ConfigReader;

public class SearchingAndBooking extends BaseTest {

    ConfigReader config = new ConfigReader();

    // ✅ Priority 1
    @Test(priority = 1)
    public void topHotelsTest() throws InterruptedException {

        driver.get(config.getUrl());
       
        HomePage home = new HomePage(driver, log);
        home.dismissPopup();
        home.enterDestination(config.getDestination());
        home.clickSearch();

        HotelPage hotelPage = new HotelPage(driver, log);
        hotelPage.applyFiveStarFilter();
        hotelPage.applyHomesFilter();
        hotelPage.applyElevatorFilter();

        ScreenshotUtil.takeScreenshot(driver, config.getScreenshotPath());

        hotelPage.topHotels();
    }

    // ✅ Priority 2
    @Test(priority = 2)
    public void hotelBookingTest() throws InterruptedException {

        driver.get(config.getUrl());
        

        HomePage home = new HomePage(driver, log);
        home.dismissPopup();
        home.enterDestination(config.getDestination());
        home.clickSearch();

        HotelPage hotelPage = new HotelPage(driver, log);
        hotelPage.applyElevatorFilter();

        ScreenshotUtil.takeScreenshot(driver, config.getScreenshotPath());

        BookingPage bookingPage = new BookingPage(driver, log);
        bookingPage.clickFirstHotel();
        bookingPage.fillForm(
                config.getFirstName(),
                config.getLastName(),
                config.getEmail(),
                config.getPhone()
        );

        ScreenshotUtil.takeScreenshot(driver, config.getScreenshotPath());
    }

    // ✅ Priority 3
    @Test(priority = 3)
    public void safariTourTest() throws InterruptedException {

        driver.get(config.getUrl());
        ScreenshotUtil.takeScreenshot(driver, config.getScreenshotPath());

        HomePage home = new HomePage(driver, log);
        home.dismissPopup();

        AttractionsPage attractions = new AttractionsPage(driver, log);
        attractions.goToAttractions();
        attractions.searchAttraction("Nairobi Gallery");
        attractions.selectDate("2026-05-22", "2026-05-26");
        attractions.selectSafariTour();
        attractions.selectTicket();
        attractions.fillBookingForm(
                config.getAltFirstName(),
                config.getAltLastName(),
                config.getAltEmail(),
                config.getAltPhone()
        );

        ScreenshotUtil.takeScreenshot(driver, config.getScreenshotPath());
        attractions.completeBooking();
    }

}

