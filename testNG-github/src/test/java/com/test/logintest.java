package com.test;
import org.testng.annotations.Test;
import com.Pages.loginpage;
import com.utilities.DPExcel;

public class logintest extends Basetest {

    // Verify Login Page Title
    @Test(description = "Verify Login Page Title")
    public void verifyLoginPage() {
        loginpage objLogin = new loginpage(getDriver());
        objLogin.verifypagetitle();
    }

    // Data Driven + Parallel Login Test
    @Test(dataProvider = "excelData", dataProviderClass = DPExcel.class,
          description = "Login Test with multiple credentials from Excel")
    public void loginTest(String username, String password) {

        loginpage objLogin = new loginpage(getDriver());

        // Perform login
        objLogin.Login(username, password);

        // Smart validation (handles both cases)
        if (username.equalsIgnoreCase("Admin")) {
            objLogin.verifyDashboard();
        } else {
            objLogin.verifyErrorMessage();
        }
    }
}