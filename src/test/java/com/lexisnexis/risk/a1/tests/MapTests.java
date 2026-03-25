package com.lexisnexis.risk.a1.tests;

import com.lexisnexis.risk.a1.pages.*;
import com.lexisnexis.risk.a1.test.base.BaseTest;
import com.lexisnexis.risk.a1.utilities.DataRetriever;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.util.Map;

public class MapTests extends BaseTest {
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
     * @Date: 11/07/2025
     * @description : GOVPS-28022 [A1] Advanced Mode - Map - Events Layers
     ******************************************/

    @Test(groups = {"regression","patch1","advanced","random"}, priority = 1)
    public void GOVPS28022() {
        SoftAssert sa = new SoftAssert();
        data = DataRetriever.getSheetData(returnData("GOVPS_28022", "Map"));
        if (driver != null && !data.isEmpty()) {
            logger.createTestCase("GOVPS_28022",
                    "[A1] Advanced Mode - Map - Events Layers");

            _generic.navigateBackToHomePage();

            _generic.switchMode("Advanced");

            sa.assertTrue(_generic.areAdvancedItemsDisplayed());

            _generic.clickOnMapButton();
            _mapPage.isMapContainerDisplayed();
//            sa.assertTrue(_mapPage.areEventLayersDisplayed());
            sa.assertTrue(_mapPage.areMapTabsDisplayed());

        }
        sa.assertAll();
    }

    //Disabled these tests below until we have a concrete plan on how to handle the layers in map.
    // We can enable them once we have a clear strategy on how to validate the layers in map.

    /**************************************
     * @author Taha Kir
     * @Date: 11/07/2025
     * @description : GOVPS-28033 [A1] Advanced Mode - Map - CFS Layers
     ******************************************/

//    @Test(groups = {"regression","patch1","advanced","random"}, priority = 1)
//    public void GOVPS28033() {
//        SoftAssert sa = new SoftAssert();
//        data = DataRetriever.getSheetData(returnData("GOVPS_28033", "Map"));
//        if (driver != null && !data.isEmpty()) {
//            logger.createTestCase("GOVPS_28033",
//                    "[A1] Advanced Mode - Map - CFS Layers");
//
//            _generic.navigateBackToHomePage();
//
//            _generic.switchMode("Advanced");
//
//            sa.assertTrue(_generic.areAdvancedItemsDisplayed());
//
//            _generic.clickOnMapButton();
//            _mapPage.isMapContainerDisplayed();
////            sa.assertTrue(_mapPage.areCFSLayersDisplayed());
//
//
//        }
//        sa.assertAll();
//    }
//
//    /**************************************
//     * @author Taha Kir
//     * @Date: 11/07/2025
//     * @description : GOVPS-28034 [A1] Advanced Mode - Map - Offenders Layers
//     ******************************************/
//
//    @Test(groups = {"regression","patch1","advanced","random"}, priority = 1)
//    public void GOVPS28034() {
//        SoftAssert sa = new SoftAssert();
//        data = DataRetriever.getSheetData(returnData("GOVPS_28034", "Map"));
//        if (driver != null && !data.isEmpty()) {
//            logger.createTestCase("GOVPS_28034",
//                    "[A1] Advanced Mode - Map - Offenders Layers");
//
//            _generic.navigateBackToHomePage();
//
//            _generic.switchMode("Advanced");
//
//            sa.assertTrue(_generic.areAdvancedItemsDisplayed());
//
//            _generic.clickOnMapButton();
//            _mapPage.isMapContainerDisplayed();
////            sa.assertTrue(_mapPage.areOffendersLayersDisplayed());
//
//
//        }
//        sa.assertAll();
//    }




}
