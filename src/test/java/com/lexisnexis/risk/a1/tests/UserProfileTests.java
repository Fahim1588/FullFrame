package com.lexisnexis.risk.a1.tests;

import com.lexisnexis.risk.a1.pages.*;
import com.lexisnexis.risk.a1.test.base.BaseTest;
import com.lexisnexis.risk.a1.utilities.DataRetriever;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.util.Map;

public class UserProfileTests extends BaseTest {
    Cases _cases = null;
    GenericMethods _generic = null;
    Searches _searches = null;
    MapPage _mapPage = null;
    Workspace _workspace = null;
    Login _login = null;
    UserProfile _userProfile = null;


    public Map<String, String> data;

    @BeforeMethod(alwaysRun = true)
    public void beforeMethod() {

        _searches = new Searches(driver, logger);
        _cases = new Cases(driver, logger);
        _generic = new GenericMethods(driver, logger);
        _mapPage = new MapPage(driver, logger);
        _workspace = new Workspace(driver, logger);
        _login = new Login(driver, logger);
        _userProfile = new UserProfile(driver, logger);

    }

    /**************************************
     * @author Taha Kir
     * @Date: 01/16/2026
     * @description : GOVPS-29080 [A1] Advanced Mode - LE Data Coverage
     ******************************************/

    @Test(groups = {"regression", "patch2", "advanced","random"}, priority = 1)
    public void GOVPS29080() {
        SoftAssert sa = new SoftAssert();
        data = DataRetriever.getSheetData(returnData("GOVPS_29080", "UserProfile"));
        if (driver != null && !data.isEmpty()) {
            logger.createTestCase("GOVPS_29080",
                    "[A1] Advanced Mode - LE Data Coverage");

            _generic.navigateBackToHomePage();

            _generic.switchMode("Advanced");
            sa.assertTrue(_generic.areAdvancedItemsDisplayed());

            _userProfile.goToUserProfileMenu();
            sa.assertTrue(_userProfile.areUserProfileMenuItemsDisplayed());

            _userProfile.goToUserProfileMenuItem("LE Data Coverage");
            sa.assertTrue(_userProfile.isLEDataCoveragePageDisplayed());

            _userProfile.clickOnStatesDropDown();
            sa.assertTrue(_userProfile.areAllStatesDisplayed());

            _userProfile.selectStatesFromDropDown(data.get("State"));
            sa.assertTrue(_userProfile.areAgencyDetailsDisplayed());


        }
        sa.assertAll();
    }

    /**************************************
     * @author Taha Kir
     * @Date: 01/16/2026
     * @description : GOVPS-29084 [A1] Mobile Mode - LE Data Coverage
     ******************************************/

    @Test(groups = {"regression", "patch2", "advanced","random"}, priority = 1)
    public void GOVPS29084() {
        SoftAssert sa = new SoftAssert();
        data = DataRetriever.getSheetData(returnData("GOVPS_29084", "UserProfile"));
        if (driver != null && !data.isEmpty()) {
            logger.createTestCase("GOVPS_29084",
                    "[A1] Mobile Mode - LE Data Coverage");

            _generic.navigateBackToHomePage();

            _generic.switchMode("Mobile");
            sa.assertTrue(_generic.areMobileItemsDisplayed());

            _userProfile.goToUserProfileMenu();
            sa.assertTrue(_userProfile.areUserProfileMenuItemsDisplayed());

            _userProfile.goToUserProfileMenuItem("LE Data Coverage");
            sa.assertTrue(_userProfile.isLEDataCoveragePageDisplayed());

            _userProfile.clickOnStatesDropDown();
            sa.assertTrue(_userProfile.areAllStatesDisplayed());

            _userProfile.selectStatesFromDropDown(data.get("State"));
            sa.assertTrue(_userProfile.areAgencyDetailsDisplayed());


        }
        sa.assertAll();
    }

    /**************************************
     * @author Fahim Ahmed
     * @Date: 02/04/2026
     * @description : GOVPS-29072 [A1] Advance Mode - User Profile - Account Credentials
     ******************************************/

    @Test(groups = {"regression", "patch2", "advanced"}, priority = 1)
    public void GOVPS29072() {
        SoftAssert sa = new SoftAssert();
        data = DataRetriever.getSheetData(returnData("GOVPS_29072", "UserProfileTest"));
        if (driver != null && !data.isEmpty()) {
            logger.createTestCase("GOVPS_29072",
                    "[A1] - Account Credentials");


            _generic.switchMode("Advanced");

            _userProfile.goToUserProfileMenu();
            sa.assertTrue(_userProfile.areUserProfileMenuItemsDisplayed());

            _userProfile.goToUserProfileMenuItem("Account Credentials");
            _userProfile.arePasswordRequirementsDisplayed();
            sa.assertTrue(_userProfile.isAccountCredentialsPageDisplayed());

                   }
        sa.assertAll();
    }

    /**************************************
     * @author Fahim Ahmed
     * @Date: 02/04/2026
     * @description : GOVPS-29073 [A1] Advance Mode - User Profile - Account Credentials - Invalid Password Scenarios
     ******************************************/

    @Test(groups = {"regression", "patch2", "advanced"}, priority = 1)
    public void GOVPS29073() {
        SoftAssert sa = new SoftAssert();
        data = DataRetriever.getSheetData(returnData("GOVPS_29073", "UserProfile"));
        if (driver != null && !data.isEmpty()) {
            logger.createTestCase("GOVPS_29073",
                    "[A1] - Account Credentials - Invalid Password Scenarios");


            _generic.switchMode("Advanced");
           // sa.assertTrue(_generic.areAdvancedItemsDisplayed());

            _userProfile.goToUserProfileMenu();

            _userProfile.goToUserProfileMenuItem("Account Credentials");
            sa.assertTrue(_userProfile.arePasswordRequirementsDisplayed());
            sa.assertTrue(_userProfile.validateAllInvalidPasswordScenarios());
        }
        sa.assertAll();
    }





}