package com.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class Dashboardpage {

    WebDriver driver;

    // Locators
    By dashboardPageTitle = By.xpath("//h6[normalize-space()='Dashboard']");
    By options = By.xpath("//p[normalize-space()='Assign Leave']");

    // Constructor
    public Dashboardpage(WebDriver driver) {
        this.driver = driver;
    }

    // Verify Dashboard Title
    public void verifyDashboardPageTitle() {
        String dashboardPageTitleText = driver.findElement(dashboardPageTitle).getText();
        Assert.assertTrue(dashboardPageTitleText.contains("Dashboard"));
    }

    // Verify Quick Launch Option
    public void verifyQuickLaunchOptions() {
        String quickLaunchOptions = driver.findElement(options).getText();
        Assert.assertTrue(quickLaunchOptions.contains("Assign Leave"));
    }
}