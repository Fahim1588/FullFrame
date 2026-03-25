package com.lexisnexis.risk.a1.tests;

import com.lexisnexis.risk.a1.pages.*;
import com.lexisnexis.risk.a1.test.base.BaseTest;
import com.lexisnexis.risk.a1.utilities.DataRetriever;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.util.Map;

public class CaseTests extends BaseTest {
    Cases _cases = null;
    GenericMethods _generic = null;
    Searches _searches = null;
    MapPage _mapPage =null;
    Workspace _workspace = null;
    Login _login = null;



    public Map<String, String> data;

    @BeforeMethod(alwaysRun = true)
    public void beforeMethod() {

        _searches = new Searches(driver, logger);
        _cases = new Cases(driver, logger);
        _generic = new GenericMethods(driver, logger);
        _mapPage = new MapPage(driver, logger);
        _workspace = new Workspace(driver, logger);
        _login = new Login(driver, logger);


    }

    /**********************************************************************
     * Start Test Cases
     *******************************************************************/

    /**************************************
     * @author Taha Kir
     * @Date: 11/17/2025
     * @description : GOVPS-27991 [A1] Advanced Mode - Adding Case(s)
     ******************************************/

    @Test(groups = {"regression","patch1","advanced","random"}, priority = 1)
    public void GOVPS27991() {
        SoftAssert sa = new SoftAssert();
        data = DataRetriever.getSheetData(returnData("GOVPS_27991", "Cases"));
        if (driver != null && !data.isEmpty()) {
            logger.createTestCase("GOVPS_27991",
                    "[A1] Advanced Mode - Adding Case(s)");

            _generic.navigateBackToHomePage();

            _generic.switchMode("Advanced");
            sa.assertTrue(_generic.areAdvancedItemsDisplayed());

            _generic.clickOnCasesButton();
            sa.assertTrue(_cases.isCasesPageDisplayed());

            _cases.deleteAllTheCases();

            _cases.clickOnNewCaseButton();
            sa.assertTrue(_cases.isNewCaseModalDisplayed());
            sa.assertTrue(_cases.areNewCaseModalFieldsDisplayed());

            _cases.enterCaseName(data.get("CaseName"));
            _cases.enterCaseNumber(data.get("CaseNumber"));
            _cases.enterCaseDescription(data.get("CaseDescription"));
            _cases.enterCaseLabels(data.get("CaseLabels"));
            _cases.setMakeCaseConfidentialButton(false);
            _cases.selectCaseStatus(data.get("CaseStatus"));
            _cases.clickOnNewCaseNextButton();
            _cases.clickOnShareCasePrivateSelect();
            _cases.clickOnNewCaseDoneButton();

            _cases.deleteCreatedCase(data.get("CaseName"));


        }
        sa.assertAll();
    }


    /**************************************
     * @author Taha Kir
     * @Date: 11/17/2025
     * @description : GOVPS-27995 [A1] Advanced Mode - Adding Record(s) to Case
     ******************************************/

    @Test(groups = {"regression","patch1","advanced","random"}, priority = 1)
    public void GOVPS27995() {
        SoftAssert sa = new SoftAssert();
        data = DataRetriever.getSheetData(returnData("GOVPS_27995", "Cases"));
        if (driver != null && !data.isEmpty()) {
            logger.createTestCase("GOVPS_27995",
                    "[A1] Advanced Mode - Adding Record(s) to Case");

            _generic.navigateBackToHomePage();

            _generic.switchMode("Advanced");
            sa.assertTrue(_generic.areAdvancedItemsDisplayed());

            _generic.clickOnCasesButton();
            sa.assertTrue(_cases.isCasesPageDisplayed());

            _cases.deleteAllTheCases();
            //Create a Case
            _cases.clickOnNewCaseButton();
            sa.assertTrue(_cases.isNewCaseModalDisplayed());
            sa.assertTrue(_cases.areNewCaseModalFieldsDisplayed());

            _cases.enterCaseName(data.get("CaseName"));
            _cases.enterCaseNumber(data.get("CaseNumber"));
            _cases.enterCaseDescription(data.get("CaseDescription"));
            _cases.enterCaseLabels(data.get("CaseLabels"));
            _cases.setMakeCaseConfidentialButton(false);
            _cases.selectCaseStatus(data.get("CaseStatus"));
            _cases.clickOnNewCaseNextButton();
            _cases.clickOnShareCasePrivateSelect();
            _cases.clickOnNewCaseDoneButton();

            //Add Record to Case
            _searches.enterSearchText(data.get("LEXID"));
            _searches.clickOnSearchBarSubmitButton();

            //expand the people results
            _searches.expandSearchResultTab("People");
            sa.assertTrue(_searches.searchBarResultsDisplayed("People"));

            _searches.clickOnSearchResultActionsHalfExpandButton();
            _searches.clickOnAddToCaseFromSearchResultsMenu();

            _searches.selectCaseFromAddToCaseModal(data.get("CaseName"));
            _cases.clickOnNewCaseDoneButton();
            _generic.clickOnCasesButton();

            _cases.clickOnCreatedCase(data.get("CaseName"));
            _cases.clickOnCaseEntities("Persons");
            _cases.isAddedRecordDisplayedInCase(data.get("LEXID"));

            _cases.deleteCreatedCase(data.get("CaseName"));
            



        }
        sa.assertAll();
    }



}
