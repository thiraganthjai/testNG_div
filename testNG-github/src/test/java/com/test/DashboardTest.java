package com.test;

import org.testng.annotations.Test;

import com.Pages.Dashboardpage;
import com.Pages.loginpage;
import com.utilities.DPExcel;

public class DashboardTest extends Basetest {

    @Test(
        dataProvider = "excelData",
        dataProviderClass = DPExcel.class,
        description = "Verify Dashboard Page using Data Driven approach"
    )
    public void dashboardTest(String username, String password) {

        // Login Page
        loginpage objLogin = new loginpage(getDriver());

        // Perform login
        objLogin.Login(username, password);

        // Validate only for valid credentials
        if (username.equalsIgnoreCase("Admin")) {

            // Create DashboardPage object
            Dashboardpage objDashboardPage = new Dashboardpage(getDriver());

            // Call validation methods
            objDashboardPage.verifyDashboardPageTitle();
            objDashboardPage.verifyQuickLaunchOptions();

        } else {
            System.out.println("Skipped dashboard validation for invalid user: " + username);
        }
    }
}