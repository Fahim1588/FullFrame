package com.lexisnexis.risk.a1.tests;

import com.lexisnexis.risk.a1.pages.*;
import com.lexisnexis.risk.a1.test.base.BaseTest;
import com.lexisnexis.risk.a1.utilities.DataRetriever;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.awt.datatransfer.UnsupportedFlavorException;
import java.io.IOException;
import java.util.Map;

public class SearchTests extends BaseTest {
    Cases _cases = null;
    GenericMethods _generic = null;
    Searches _searches = null;
    MapPage _mapPage =null;
    Workspace _workspace = null;
    Login _login = null;



    public Map<String, String> data;

    @BeforeMethod(alwaysRun = true)
    public void beforeMethod() {

        _searches=new Searches(driver,logger);
        _cases = new Cases(driver, logger);
        _generic = new GenericMethods(driver, logger);
        _mapPage = new MapPage(driver, logger);
        _workspace = new Workspace(driver, logger);
        _login = new Login(driver, logger);


    }

    /**************************************
     * @author Taha Kir
     * @Date: 11/06/2025
     * @description : GOVPS-27964 [A1] Advanced Mode - Search Bar - LexID
     ******************************************/

    @Test(groups = {"regression","patch2","advanced","random"}, priority = 1)
    public void GOVPS27964() {
        SoftAssert sa = new SoftAssert();
        data = DataRetriever.getSheetData(returnData("GOVPS_27964", "Searches"));
        if (driver != null && !data.isEmpty()) {
            logger.createTestCase("GOVPS_27964",
                    "[A1] Advanced Mode - Search Bar - LexID");

            _generic.navigateBackToHomePage();

            _generic.switchMode("Advanced");

            sa.assertTrue(_generic.areAdvancedItemsDisplayed());
            sa.assertTrue(_searches.isSearchBarDisplayed());

            _searches.enterSearchText(data.get("LEXID"));
            _searches.clickOnSearchBarSubmitButton();

            _searches.expandSearchResultTab("People");
            sa.assertTrue(_searches.searchBarResultsDisplayed("People"));

            _searches.closeSearchResultTab("People");

        }
        sa.assertAll();
    }

    /**************************************
     * @author Taha Kir
     * @Date: 11/06/2025
     * @description : GOVPS-27985 [A1] Advanced Mode - SSN Search
     ******************************************/

    @Test(groups = {"regression","patch2","advanced","random"}, priority = 1)
    public void GOVPS27985() {
        SoftAssert sa = new SoftAssert();
        data = DataRetriever.getSheetData(returnData("GOVPS_27985", "Searches"));
        if (driver != null && !data.isEmpty()) {
            logger.createTestCase("GOVPS_27985",
                    "[A1] Advanced Mode - SSN Search");

            _generic.navigateBackToHomePage();

            _generic.switchMode("Advanced");

            sa.assertTrue(_generic.areAdvancedItemsDisplayed());
            sa.assertTrue(_searches.isSearchBarDisplayed());

            _searches.enterSearchText(data.get("SSN"));
            _searches.clickOnSearchBarSubmitButton();

            _searches.expandSearchResultTab("People");
            sa.assertTrue(_searches.searchBarResultsDisplayed("People"));

            _searches.closeSearchResultTab("People");


        }
        sa.assertAll();
    }

    /**************************************
     * @author Taha Kir
     * @Date: 11/06/2025
     * @description : GOVPS-28163 [A1] Advanced Mode - Phone Search
     ******************************************/

    @Test(groups = {"regression","patch2","advanced","random"}, priority = 1)
    public void GOVPS28163() {
        SoftAssert sa = new SoftAssert();
        data = DataRetriever.getSheetData(returnData("GOVPS_28163", "Searches"));
        if (driver != null && !data.isEmpty()) {
            logger.createTestCase("GOVPS_28163",
                    "[A1] Advanced Mode - Phone Search");

            _generic.navigateBackToHomePage();

            _generic.switchMode("Advanced");

            sa.assertTrue(_generic.areAdvancedItemsDisplayed());
            sa.assertTrue(_searches.isSearchBarDisplayed());

            _searches.enterSearchText(data.get("PhoneNumber"));
            _searches.clickOnSearchBarSubmitButton();

            _searches.expandSearchResultTab("Phones");
            sa.assertTrue(_searches.searchBarResultsDisplayed("Phones"));

            _searches.closeSearchResultTab("Phones");


        }
        sa.assertAll();
    }

    /**************************************
     * @author Taha Kir
     * @Date: 11/06/2025
     * @description : GOVPS-27987 [A1] Advanced Mode - Address Search
     ******************************************/

    @Test(groups = {"regression","patch2","advanced","random"}, priority = 1)
    public void GOVPS27987() {
        SoftAssert sa = new SoftAssert();
        data = DataRetriever.getSheetData(returnData("GOVPS_27987", "Searches"));
        if (driver != null && !data.isEmpty()) {
            logger.createTestCase("GOVPS_27987",
                    "[A1] Advanced Mode - Address Search");

            _generic.navigateBackToHomePage();

            _generic.switchMode("Advanced");

            sa.assertTrue(_generic.areAdvancedItemsDisplayed());
            sa.assertTrue(_searches.isSearchBarDisplayed());

            _searches.enterSearchText(data.get("FullAddress"));
            _searches.clickOnSearchBarSubmitButton();

            _searches.expandSearchResultTab("People");
            sa.assertTrue(_searches.searchBarResultsDisplayed("People"));

            _searches.closeSearchResultTab("People");


        }
        sa.assertAll();
    }

    /**************************************
     * @author Taha Kir
     * @Date: 11/06/2025
     * @description : GOVPS-27971 [A1] Advanced Mode - Search Bar - Items
     ******************************************/

    @Test(groups = {"regression","patch2","advanced","random"}, priority = 1)
    public void GOVPS27971() {
        SoftAssert sa = new SoftAssert();
        data = DataRetriever.getSheetData(returnData("GOVPS_27971", "Searches"));
        if (driver != null && !data.isEmpty()) {
            logger.createTestCase("GOVPS_27971",
                    "[A1] Advanced Mode - Search Bar - Results");

            _generic.navigateBackToHomePage();

            _generic.switchMode("Advanced");

            sa.assertTrue(_generic.areAdvancedItemsDisplayed());
            sa.assertTrue(_searches.isSearchBarDisplayed());

            _searches.enterSearchText(data.get("LEXID"));
            _searches.clickOnSearchBarSubmitButton();

            sa.assertTrue(_searches.searchResultsItemsDisplayed());


        }
        sa.assertAll();
    }

    /**************************************
     * @author Taha Kir
     * @Date: 11/19/2025
     * @description : GOVPS-27973 [A1] Advanced Mode - Comprehensive Report - PR
     ******************************************/

    @Test(groups = {"regression","patch2","advanced","random"}, priority = 1)
    public void GOVPS27973() {
        SoftAssert sa = new SoftAssert();
        data = DataRetriever.getSheetData(returnData("GOVPS_27973", "Searches"));
        if (driver != null && !data.isEmpty()) {
            logger.createTestCase("GOVPS_27973",
                    "[A1] Advanced Mode - Comprehensive Report - PR");

            _generic.navigateBackToHomePage();

            _generic.switchMode("Advanced");

            sa.assertTrue(_generic.areAdvancedItemsDisplayed());
            sa.assertTrue(_searches.isSearchBarDisplayed());

            _searches.enterSearchText(data.get("LEXID"));
            _searches.clickOnSearchBarSubmitButton();

            sa.assertTrue(_searches.searchResultsItemsDisplayed());

            _searches.expandSearchResultTab("People");
            sa.assertTrue(_searches.searchBarResultsDisplayed("People"));

            _searches.clickOnSearchResultActionsFullExpandButton();
            sa.assertTrue(_searches.isComprehensiveReportHeaderDisplayed());
            sa.assertTrue(_searches.areComprehensiveReportSectionsDisplayed());



        }
        sa.assertAll();
    }

    /**************************************
     * @author Taha Kir
     * @Date: 11/19/2025
     * @description : GOVPS-27965 [A1] Mobile Mode - Search Bar - LexID
     ******************************************/

    @Test(groups = {"regression","patch3","mobile","random"}, priority = 1)
    public void GOVPS27965() {
        SoftAssert sa = new SoftAssert();
        data = DataRetriever.getSheetData(returnData("GOVPS_27965", "Searches"));
        if (driver != null && !data.isEmpty()) {
            logger.createTestCase("GOVPS_27965",
                    "[A1] Mobile Mode - Search Bar - LexID");

            _generic.navigateBackToHomePage();

            _generic.switchMode("Mobile");

            sa.assertTrue(_generic.areMobileItemsDisplayed());
            sa.assertTrue(_searches.isSearchBarDisplayed());

            _searches.enterSearchText(data.get("LEXID"));
            _searches.clickOnSearchBarSubmitButton();

            _searches.expandSearchResultTab("People");
            sa.assertTrue(_searches.searchBarResultsDisplayed("People"));

            _searches.closeSearchResultTab("People");

        }
        sa.assertAll();
    }

    /**************************************
     * @author Taha Kir
     * @Date: 11/19/2025
     * @description : GOVPS-27972 [A1] Mobile Mode - Search Bar - Results
     ******************************************/

    @Test(groups = {"regression","patch3","mobile","random"}, priority = 1)
    public void GOVPS27972() {
        SoftAssert sa = new SoftAssert();
        data = DataRetriever.getSheetData(returnData("GOVPS_27972", "Searches"));
        if (driver != null && !data.isEmpty()) {
            logger.createTestCase("GOVPS_27972",
                    "[A1] Mobile Mode - Search Bar - Results");

            _generic.switchMode("Mobile");

            _generic.navigateBackToHomePage();

            sa.assertTrue(_generic.areMobileItemsDisplayed());
            sa.assertTrue(_searches.isSearchBarDisplayed());

            _searches.enterSearchText(data.get("LEXID"));
            _searches.clickOnSearchBarSubmitButton();

            sa.assertTrue(_searches.searchResultsItemsDisplayed());
            _searches.expandSearchResultTab("People");
            sa.assertTrue(_searches.searchBarResultsDisplayed("People"));

            _searches.closeSearchResultTab("People");

        }
        sa.assertAll();
    }

    /**************************************
     * @author Taha Kir
     * @Date: 11/19/2025
     * @description : GOVPS-27974 [A1] Mobile Mode - Comprehensive Report - PR
     ******************************************/

    @Test(groups = {"regression","patch3","mobile","random"}, priority = 1)
    public void GOVPS27974() {
        SoftAssert sa = new SoftAssert();
        data = DataRetriever.getSheetData(returnData("GOVPS_27974", "Searches"));
        if (driver != null && !data.isEmpty()) {
            logger.createTestCase("GOVPS_27974",
                    "[A1] Mobile Mode - Comprehensive Report - PR");

            _generic.navigateBackToHomePage();

            _generic.switchMode("Mobile");

            sa.assertTrue(_generic.areMobileItemsDisplayed());
            sa.assertTrue(_searches.isSearchBarDisplayed());

            _searches.enterSearchText(data.get("LEXID"));
            _searches.clickOnSearchBarSubmitButton();

            sa.assertTrue(_searches.searchResultsItemsDisplayed());

            _searches.expandSearchResultTab("People");
            sa.assertTrue(_searches.searchBarResultsDisplayed("People"));

            _searches.clickOnSearchResultActionsFullExpandButton();
            sa.assertTrue(_searches.isComprehensiveReportHeaderDisplayed());
            sa.assertTrue(_searches.areComprehensiveReportSectionsDisplayed());



        }
        sa.assertAll();
    }

    /**************************************
     * @author Taha Kir
     * @Date: 11/19/2025
     * @description : GOVPS-28163 [A1] Mobile Mode - Phone Search
     ******************************************/

    @Test(groups = {"regression","patch3","mobile","random"}, priority = 1)
    public void GOVPS27978() {
        SoftAssert sa = new SoftAssert();
        data = DataRetriever.getSheetData(returnData("GOVPS_27978", "Searches"));
        if (driver != null && !data.isEmpty()) {
            logger.createTestCase("GOVPS_27978",
                    "[A1] Mobile Mode - Phone Search");

            _generic.navigateBackToHomePage();

            _generic.switchMode("Mobile");

            sa.assertTrue(_generic.areMobileItemsDisplayed());
            sa.assertTrue(_searches.isSearchBarDisplayed());

            _searches.enterSearchText(data.get("PhoneNumber"));
            _searches.clickOnSearchBarSubmitButton();

            _searches.expandSearchResultTab("Phones");
            sa.assertTrue(_searches.searchBarResultsDisplayed("Phones"));

            _searches.closeSearchResultTab("Phones");


        }
        sa.assertAll();
    }

    /**************************************
     * @author Taha Kir
     * @Date: 11/19/2025
     * @description : GOVPS-27986 [A1] Mobile Mode - SSN Search
     ******************************************/

    @Test(groups = {"regression","patch4","mobile","random"}, priority = 1)
    public void GOVPS27986() {
        SoftAssert sa = new SoftAssert();
        data = DataRetriever.getSheetData(returnData("GOVPS_27986", "Searches"));
        if (driver != null && !data.isEmpty()) {
            logger.createTestCase("GOVPS_27986",
                    "[A1] Mobile Mode - SSN Search");

            _generic.navigateBackToHomePage();

            _generic.switchMode("Mobile");

            sa.assertTrue(_generic.areMobileItemsDisplayed());
            sa.assertTrue(_searches.isSearchBarDisplayed());

            _searches.enterSearchText(data.get("SSN"));
            _searches.clickOnSearchBarSubmitButton();

            _searches.expandSearchResultTab("People");
            sa.assertTrue(_searches.searchBarResultsDisplayed("People"));

            _searches.closeSearchResultTab("People");


        }
        sa.assertAll();
    }


    /**************************************
     * @author Taha Kir
     * @Date: 11/19/2025
     * @description : GOVPS-27988 [A1] Mobile Mode - Address Search
     ******************************************/

    @Test(groups = {"regression","patch4","mobile","random"}, priority = 1)
    public void GOVPS27988() {
        SoftAssert sa = new SoftAssert();
        data = DataRetriever.getSheetData(returnData("GOVPS_27988", "Searches"));
        if (driver != null && !data.isEmpty()) {
            logger.createTestCase("GOVPS_27988",
                    "[A1] Mobile Mode - Address Search");

            _generic.navigateBackToHomePage();

            _generic.switchMode("Mobile");

            sa.assertTrue(_generic.areMobileItemsDisplayed());
            sa.assertTrue(_searches.isSearchBarDisplayed());

            _searches.enterSearchText(data.get("FullAddress"));
            _searches.clickOnSearchBarSubmitButton();

            _searches.expandSearchResultTab("People");
            sa.assertTrue(_searches.searchBarResultsDisplayed("People"));

            _searches.closeSearchResultTab("People");


        }
        sa.assertAll();
    }

    /**************************************
     * @author Taha Kir
     * @Date: 02/10/2026
     * @description : GOVPS-29316 [A1] Conduct Omni Search – Display Preview Page – Person Record - Launching_Preview_Page
     ******************************************/

    @Test(groups = {"regression","patch4","advanced"}, priority = 1)
    public void GOVPS29316() {
        SoftAssert sa = new SoftAssert();
        data = DataRetriever.getSheetData(returnData("GOVPS_29316", "Searches"));
        if (driver != null && !data.isEmpty()) {
            logger.createTestCase("GOVPS_29316",
                    "[A1] Conduct Omni Search – Display Preview Page – Person Record - Launching_Preview_Page");

            _generic.navigateBackToHomePage();

            _generic.switchMode("Advanced");

            sa.assertTrue(_generic.areAdvancedItemsDisplayed());

            _searches.enterSearchText(data.get("FullName"));
            _searches.clickOnSearchBarSubmitButton();

            _searches.expandSearchResultTab("People");
            sa.assertTrue(_searches.searchBarResultsDisplayed("People"));

            _searches.clickOnSearchResultActionsFullExpandButton();

            _searches.closeSearchResultTab("People");


        }
        sa.assertAll();
    }

    /**************************************
     * @author Taha Kir
     * @Date: 02/10/2026
     * @description : GOVPS-29317 [A1] Conduct Omni Search – Display Preview Page -Person Record-Header Options
     ******************************************/

    @Test(groups = {"regression","patch4","advanced"}, priority = 1)
    public void GOVPS29317() {
        SoftAssert sa = new SoftAssert();
        data = DataRetriever.getSheetData(returnData("GOVPS_29317", "Searches"));
        if (driver != null && !data.isEmpty()) {
            logger.createTestCase("GOVPS_29317",
                    "[A1] Conduct Omni Search – Display Preview Page -Person Record-Header Options");

            _generic.navigateBackToHomePage();

            _generic.switchMode("Advanced");

            sa.assertTrue(_generic.areAdvancedItemsDisplayed());

            _searches.enterSearchText(data.get("FullName"));
            _searches.clickOnSearchBarSubmitButton();

            _searches.expandSearchResultTab("People");
            sa.assertTrue(_searches.searchBarResultsDisplayed("People"));
            _searches.clickOnSearchResultActionsFullExpandButton();

            _searches.clickOnAddToCaseFromSearchResultsMenu();
            sa.assertTrue(_cases.isAddToCaseModalDisplayed());
            _cases.cancelAddToCaseModal();

            //Validate “Pin” link will be implemented later in the app.
            sa.assertTrue(_searches.isPinOptionDisplayedInSearchResultActionsMenu());

            //Verify ellipses icon
            sa.assertTrue(_searches.isEllipsesIconDisplayedInSearchResultActionsMenu());

            driver.navigate().back();

            _searches.closeSearchResultTab("People");


        }
        sa.assertAll();
    }
    /**************************************
     * @author Fahim Ahmed
     * @Date: 2/11/2026
     * @description : GOVPS-29318 [A1] Conduct Omni Search – Display Preview Page – Person Record - Copy paste Functionality
     ******************************************/

    @Test(groups = {"regression","patch2","advanced"}, priority = 1)
    public void GOVPS29318() throws IOException {
        SoftAssert sa = new SoftAssert();
        data = DataRetriever.getSheetData(returnData("GOVPS_29318", "Searches"));
        if (driver != null && !data.isEmpty()) {
            logger.createTestCase("GOVPS_29318",
                    "[A1] Conduct Omni Search – Display Preview Page – Person Record - Copy paste Functionality");

            _generic.switchMode("Advanced");

            // sa.assertTrue(_generic.areAdvancedItemsDisplayed());
            sa.assertTrue(_searches.isSearchBarDisplayed());

            _searches.enterSearchText(data.get("LEXID"));
            _searches.clickOnSearchBarSubmitButton();

            _searches.expandSearchResultTab("People");
            sa.assertTrue(_searches.verifyCopyFunction());

        }
        sa.assertAll();
    }

    /**************************************
     * @author Fahim Ahmed
     * @Date: 2/11/2026
     * @description : GOVPS-29319 [A1] Conduct Omni Search – Display Preview Page – Person Record-Image_Display
     ******************************************/

    @Test(groups = {"regression","patch2","advanced"}, priority = 1)
    public void GOVPS29319() throws IOException {
        SoftAssert sa = new SoftAssert();
        data = DataRetriever.getSheetData(returnData("GOVPS_29319", "Searches"));
        if (driver != null && !data.isEmpty()) {
            logger.createTestCase("GOVPS_29319",
                    "[A1] Conduct Omni Search – Display Preview Page – Person Record-Image_Display");

            _generic.switchMode("Advanced");

            //  sa.assertTrue(_generic.areAdvancedItemsDisplayed());
            sa.assertTrue(_searches.isSearchBarDisplayed());

            _searches.enterSearchText(data.get("LEXID"));
            _searches.clickOnSearchBarSubmitButton();

            _searches.expandSearchResultTab("People");
            sa.assertTrue(_searches.verifyImageDisplay());

        }
        sa.assertAll();
    }

    /**************************************
     * @author Fahim Ahmed
     * @Date: 2/11/2026
     * @description : GOVPS-29320 [A1] Conduct Omni Search – Display Preview Page – Person Record - Image Display
     *
     * N:B: Cases and WatchList tabs functionalities are not implemented yet.Those will be covered in future when the functionalities are implemented.
     ******************************************/

    @Test(groups = {"regression","patch2","advanced"}, priority = 1)
    public void GOVPS29320() throws IOException {
        SoftAssert sa = new SoftAssert();
        data = DataRetriever.getSheetData(returnData("GOVPS_29320", "Searches"));
        if (driver != null && !data.isEmpty()) {
            logger.createTestCase("GOVPS_29320",
                    "[A1] Conduct Omni Search – Display Preview Page – Person Record - Tab options");

            _generic.switchMode("Advanced");

            //  sa.assertTrue(_generic.areAdvancedItemsDisplayed());
            sa.assertTrue(_searches.isSearchBarDisplayed());

            _searches.enterSearchText(data.get("LEXID"));
            _searches.clickOnSearchBarSubmitButton();

            _searches.expandSearchResultTab("People");
            sa.assertTrue(_searches.verifyTabsInPreviewPage());
            sa.assertTrue(_searches.verifyRelatedEntitiesTabInPreviewPage());
            //   sa.assertTrue(_searches.verifyImageDisplay());

        }
        sa.assertAll();
    }

    /**************************************
     * @author Fahim Ahmed
     * @Date: 2/11/2026
     * @description : GOVPS-29131 [A1] Conduct Omni Search – Display Preview Page – Person Record - Image Display
     *
     * N:B: Cases and WatchList tabs functionalities are not implemented yet.Those will be covered in future when the functionalities are implemented.
     ******************************************/

    @Test(groups = {"regression","patch2","advanced"}, priority = 1)
    public void GOVPS29131() throws IOException {
        SoftAssert sa = new SoftAssert();
        data = DataRetriever.getSheetData(returnData("GOVPS_29131", "Searches"));
        if (driver != null && !data.isEmpty()) {
            logger.createTestCase("GOVPS_29131",
                    "[A1] Conduct Omni Search – Display Preview Page – LE Incident - Preview Page");

            _generic.switchMode("Advanced");

            //  sa.assertTrue(_generic.areAdvancedItemsDisplayed());
            sa.assertTrue(_searches.isSearchBarDisplayed());

            _searches.enterSearchText(data.get("LEXID"));
            _searches.clickOnSearchBarSubmitButton();

            _searches.expandSearchResultTab("LE Incidents");
            sa.assertTrue(_searches.verifyLEIncidentPreviewOptions());
            //   sa.assertTrue(_searches.verifyImageDisplay());

        }
        sa.assertAll();
    }


}
