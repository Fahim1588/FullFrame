package com.lexisnexis.risk.a1.tests;

import com.lexisnexis.risk.a1.pages.*;
import com.lexisnexis.risk.a1.test.base.BaseTest;
import com.lexisnexis.risk.a1.utilities.DataRetriever;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.util.Map;

public class GenericTests extends BaseTest {

    Cases _cases = null;
    GenericMethods _generic = null;
    Searches _searches = null;
    MapPage _mapPage =null;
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


    /**********************************************************************
     * Start Test Cases
     *******************************************************************/

    /**************************************
     * @author Taha Kir
     * @Date: 11/04/2025
     * @description : GOVPS-27956 [A1] Advanced Mode Items
     ******************************************/

    @Test(groups = {"regression","patch1","advanced","random"}, priority = 1)
    public void GOVPS27956() {
        SoftAssert sa = new SoftAssert();
        data = DataRetriever.getSheetData(returnData("GOVPS_27956", "Generic"));
        if (driver != null && !data.isEmpty()) {
            logger.createTestCase("GOVPS_27956",
                    "[A1] Advanced Mode Items");
            _generic.navigateBackToHomePage();
            _generic.switchMode("Advanced");

            sa.assertTrue(_generic.areAdvancedItemsDisplayed());
            sa.assertTrue(_searches.isSearchBarDisplayed());
            sa.assertTrue(_generic.areAdvancedThemeModesDisplayed());

        }
        sa.assertAll();
    }

    /**************************************
     * @author Taha Kir
     * @Date: 11/14/2025
     * @description : GOVPS-28065 [A1] Advanced Mode - Display Mode
     ******************************************/

    @Test(groups = {"regression","patch1","advanced","random"}, priority = 1)
    public void GOVPS28065() {
        SoftAssert sa = new SoftAssert();
        data = DataRetriever.getSheetData(returnData("GOVPS_28065", "Generic"));
        if (driver != null && !data.isEmpty()) {
            logger.createTestCase("GOVPS_28065",
                    "[A1] Advanced Mode - Display Mode");
            _generic.navigateBackToHomePage();
            _generic.switchMode("Advanced");

            sa.assertTrue(_generic.areAdvancedItemsDisplayed());
            sa.assertTrue(_generic.areAdvancedThemeModesDisplayed());

            _generic.switchThemeMode("Light");
            sa.assertTrue(_generic.isSelectedThemeApplied("light-theme"));

        }
        sa.assertAll();
    }

    /**********************************************************************
     * Start Test Cases
     *******************************************************************/

    /**************************************
     * @author Taha Kir
     * @Date: 11/19/2025
     * @description : GOVPS-27961 [A1] Mobile Mode Items
     ******************************************/

    @Test(groups = {"regression","patch4","mobile","random"}, priority = 1)
    public void GOVPS27961() {
        SoftAssert sa = new SoftAssert();
        data = DataRetriever.getSheetData(returnData("GOVPS_27961", "Generic"));
        if (driver != null && !data.isEmpty()) {
            logger.createTestCase("GOVPS_27961",
                    "[A1] Mobile Mode Items");

            _generic.navigateBackToHomePage();
            _generic.switchMode("Mobile");

            sa.assertTrue(_generic.areMobileItemsDisplayed());
            sa.assertTrue(_searches.isSearchBarDisplayed());
            sa.assertTrue(_generic.areMobileThemeModesDisplayed());

        }
        sa.assertAll();
    }

    /**************************************
     * @author Taha Kir
     * @Date: 11/19/2025
     * @description : GOVPS-28066 [A1] Mobile Mode - Display Mode
     ******************************************/

    @Test(groups = {"regression","patch1","mobile","random"}, priority = 1)
    public void GOVPS28066() {
        SoftAssert sa = new SoftAssert();
        data = DataRetriever.getSheetData(returnData("GOVPS_28065", "Generic"));
        if (driver != null && !data.isEmpty()) {
            logger.createTestCase("GOVPS_28065",
                    "[A1] Mobile Mode - Display Mode");
            _generic.navigateBackToHomePage();
            _generic.switchMode("Mobile");

            sa.assertTrue(_generic.areMobileItemsDisplayed());
            sa.assertTrue(_generic.areMobileThemeModesDisplayed());

            _generic.switchThemeMode("Tactical");
            sa.assertTrue(_generic.isSelectedThemeApplied("tactical-theme"));

            _generic.switchThemeMode("Light");
            sa.assertTrue(_generic.isSelectedThemeApplied("light-theme"));

        }
        sa.assertAll();
    }

    /**************************************
     * @author Taha Kir
     * @Date: 02/09/2026
     * @description : GOVPS-28194 [A1] Web Workflow -Verify header logos, notification bell, user Icon display
     ******************************************/

    @Test(groups = {"regression","patch1","advanced"}, priority = 1)
    public void GOVPS28194() {
        SoftAssert sa = new SoftAssert();
        data = DataRetriever.getSheetData(returnData("GOVPS_28194", "Generic"));
        if (driver != null && !data.isEmpty()) {
            logger.createTestCase("GOVPS_28194",
                    "[A1] Web Workflow -Verify header logos, notification bell, user Icon display");
            _generic.navigateBackToHomePage();
            sa.assertTrue(_generic.areMobileItemsDisplayed());

            _generic.switchMode("Advanced");
            sa.assertTrue(_generic.areAdvancedItemsDisplayed());

            sa.assertTrue(_generic.isAccurintOneLogoDisplayed());
            sa.assertTrue(_generic.isLexisNexisLogoDisplayed());
            sa.assertTrue(_generic.isBellIconDisplayed());
            sa.assertTrue(_generic.areUserInitialsDisplayed(data.get("Initials")));


        }
        sa.assertAll();
    }

    /**************************************
     * @author Taha Kir
     * @Date: 02/09/2026
     * @description : GOVPS-28444 [A1] Web Workflow -Verify header icons in Mobile Mode after login
     ******************************************/

    @Test(groups = {"regression","patch1","mobile"}, priority = 1)
    public void GOVPS28444() {
        SoftAssert sa = new SoftAssert();
        data = DataRetriever.getSheetData(returnData("GOVPS_28444", "Generic"));
        if (driver != null && !data.isEmpty()) {
            logger.createTestCase("GOVPS_28444",
                    "[A1] Web Workflow -Verify header icons in Mobile Mode after login");

            _generic.navigateBackToHomePage();
            _generic.switchMode("Mobile");
            sa.assertTrue(_generic.areMobileItemsDisplayed());

            _searches.enterSearchText(data.get("FullName"));
            _searches.clickOnSearchBarSubmitButton();

            _searches.expandSearchResultTab("People");
            sa.assertTrue(_searches.searchBarResultsDisplayed("People"));
            sa.assertTrue(_searches.verifySearchResults(data.get("FullName")));

            _generic.switchThemeMode("Dark");
            sa.assertTrue(_generic.isSelectedThemeApplied("dark-theme"));

            _generic.switchThemeMode("Light");
            sa.assertTrue(_generic.isSelectedThemeApplied("light-theme"));

        }
        sa.assertAll();
    }

    /**************************************
     * @author Taha Kir
     * @Date: 02/09/2026
     * @description : GOVPS-28445 [A1] Web Workflow -Verify header icons display in Advanced Mode
     ******************************************/

    @Test(groups = {"regression","patch1","advanced"}, priority = 1)
    public void GOVPS28445() {
        SoftAssert sa = new SoftAssert();
        data = DataRetriever.getSheetData(returnData("GOVPS_28445", "Generic"));
        if (driver != null && !data.isEmpty()) {
            logger.createTestCase("GOVPS_28445",
                    "[A1] Web Workflow -Verify header icons display in Advanced Mode");

            _generic.navigateBackToHomePage();
            _generic.switchMode("Advanced");
            sa.assertTrue(_generic.areAdvancedItemsDisplayed());

//This method will be enabled once the application has a way to go back to home page etc.
//            sa.assertTrue(_generic.isBrowserIconDisplayedBeforeSearch());

            sa.assertTrue(_generic.isSelectedThemeApplied("light-theme"));

            _generic.switchThemeMode("Dark");
            sa.assertTrue(_generic.isSelectedThemeApplied("dark-theme"));

            _searches.enterSearchText(data.get("FullName"));
            _searches.clickOnSearchBarSubmitButton();

            sa.assertTrue(_generic.isBrowserIconDisplayedOnTheSearchPageSearch());

            _generic.switchThemeMode("Light");
            sa.assertTrue(_generic.isSelectedThemeApplied("light-theme"));

        }
        sa.assertAll();
    }

    /**************************************
     * @author Taha Kir
     * @Date: 02/10/2026
     * @description : GOVPS-28446 [A1] Web Workflow -Verify search fields display in Mobile Mode
     ******************************************/

    @Test(groups = {"regression","patch1","mobile"}, priority = 1)
    public void GOVPS28446() {
        SoftAssert sa = new SoftAssert();
        data = DataRetriever.getSheetData(returnData("GOVPS_28446", "Generic"));
        if (driver != null && !data.isEmpty()) {
            logger.createTestCase("GOVPS_28446",
                    "[A1] Web Workflow -Verify search fields display in Mobile Mode");

            _generic.navigateBackToHomePage();
            _generic.switchMode("Mobile");
            sa.assertTrue(_generic.areMobileItemsDisplayed());

            _searches.isSearchBarDisplayed();
            _searches.enterSearchText(data.get("FullName"));
            _searches.clickOnSearchBarSubmitButton();

            _searches.expandSearchResultTab("People");
            sa.assertTrue(_searches.searchBarResultsDisplayed("People"));
            sa.assertTrue(_searches.verifySearchResults(data.get("FullName")));


        }
        sa.assertAll();
    }



}
