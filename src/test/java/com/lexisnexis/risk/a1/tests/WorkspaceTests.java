package com.lexisnexis.risk.a1.tests;

import com.lexisnexis.risk.a1.pages.*;
import com.lexisnexis.risk.a1.test.base.BaseTest;
import com.lexisnexis.risk.a1.utilities.DataRetriever;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.util.Map;

public class WorkspaceTests extends BaseTest {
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


    /**************************************
     * @author Taha Kir
     * @Date: 11/04/2025
     * @description : GOVPS-27962 [A1] Advanced Mode Items - Workspace-Build Dashboard
     ******************************************/

    @Test(groups = {"regression","patch3","advanced","random"}, priority = 1)
    public void GOVPS27962() {
        SoftAssert sa = new SoftAssert();
        data = DataRetriever.getSheetData(returnData("GOVPS_27962", "Workspace"));
        if (driver != null && !data.isEmpty()) {
            logger.createTestCase("GOVPS_27962",
                    "[A1] Advanced Mode Items - Workspace-Build Dashboard");

            _generic.navigateBackToHomePage();

            _generic.switchMode("Advanced");

            sa.assertTrue(_generic.areAdvancedItemsDisplayed());

            _generic.clickOnWorkspaceButton();
            sa.assertTrue(_workspace.areWorkspaceOptionsDisplayed());

//disabling for now until we make sure this will be on the app.
//            _workspace.clickOnBuildDashboardButton1();

//            sa.assertTrue(_workspace.bDBDataSourcesOptionsDisplayed());
//            sa.assertTrue(_workspace.bDBChartTypesOptionsDisplayed());


//            _workspace.enterDashboardName(data.get("DashboardName1"));
//            _workspace.selectSingleDbOption("RMS");
//            _workspace.selectSingleDbOption("CFS");
//            _workspace.selectSingleDbOption("Bar Chart");
//            _workspace.clickOnBuildDashboardButton2();
//
//            _workspace.isDashboardCreated(data.get("DashboardName1"));
//            _workspace.deleteMyDashboard(data.get("DashboardName1"));






        }
        sa.assertAll();
    }
}
