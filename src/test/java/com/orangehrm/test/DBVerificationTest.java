
package com.orangehrm.test;

import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.orangehrm.base.BaseClass;
import com.orangehrm.pages.HomePage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.utilities.DBConnection;
import com.orangehrm.utilities.DataProviders;
import com.orangehrm.utilities.ExtentManager;

public class DBVerificationTest extends BaseClass {

    private LoginPage loginPage;
    private HomePage homePage;

    @BeforeMethod
    public void setupPages() {

        loginPage = new LoginPage(getDriver());
        homePage = new HomePage(getDriver());
    }

    @Test(
        dataProvider = "emplVerification",
        dataProviderClass = DataProviders.class
    )
    public void verifyEmployeeNameVerificationFromDB(
            String emplID, String empName) {

        SoftAssert softAssert = new SoftAssert();

        ExtentManager.logStep("Logging with Admin Credentials");

        loginPage.login(
            prop.getProperty("username"),
            prop.getProperty("password")
        );

        ExtentManager.logStep("Click on PIM tab");

        homePage.clickOnPIMTab();

        ExtentManager.logStep("Search for Employee");

        homePage.employeeSearch(empName);

        ExtentManager.logStep("Fetch Employee Details from Database");

        Map<String, String> employeeDetails =
                DBConnection.getEmployeeDetails(emplID);

        if (employeeDetails == null || employeeDetails.isEmpty()) {
            Assert.fail(
                "Employee record not found in DB for ID: " + emplID
            );
        }

        String emplFirstName = employeeDetails.get("firstName");
        String emplMiddleName = employeeDetails.get("middleName");
        String emplLastName = employeeDetails.get("lastName");

        if (emplFirstName == null || emplLastName == null) {
            Assert.fail("Employee first name or last name is missing in DB");
        }

        String emplFirstAndMiddleName =
                (emplFirstName + " " +
                (emplMiddleName == null ? "" : emplMiddleName)).trim();

        ExtentManager.logStep(
            "Verify Employee First and Middle Name"
        );

        softAssert.assertTrue(
            homePage.verifyEmployeeFirstAndMiddleName(
                emplFirstAndMiddleName
            ),
            "First and Middle Name are not matching"
        );

        ExtentManager.logStep(
            "Verify Employee Last Name"
        );

        softAssert.assertTrue(
            homePage.verifyEmployeeLastName(emplLastName),
            "Employee Last Name is not matching"
        );

        ExtentManager.logStep("DB Validation Completed");

        softAssert.assertAll();
    }
}
