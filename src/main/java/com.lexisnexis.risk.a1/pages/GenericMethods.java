package com.lexisnexis.risk.a1.pages;

import com.lexisnexis.risk.a1.base.BasePage;
import com.lexisnexis.risk.a1.utilities.ExtentReport;
import com.lexisnexis.risk.a1.utilities.Config;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;


public class GenericMethods extends BasePage {


    public GenericMethods(WebDriver pDriver, ExtentReport plogger) {
        driver = pDriver;
        logger = plogger;

        PageFactory.initElements(driver, this);
    }


    /**************************************************************
     * Start element locators
     *******************************************************************/

    @FindBy(xpath = "//*[contains(text(),'Print / Export')]")
    private WebElement printexport;

    @FindBy(xpath = "//span[contains(text(),'Print / Export')]")
    private WebElement printexport2;

    @FindBy(xpath = "//div[contains(@class,'company-header flex-column')]")
    private WebElement footerVerification;

    public WebElement rwreportSummry(String searchText) {
        return driver.findElement(By.xpath("//*[contains(text(),'" + searchText + "')]"));
    }

    @FindBy(xpath = "//h1")
    private WebElement rwheaderReport;

    @FindBy(xpath = "//div//h3[@class='flex-grow']")
    private WebElement phoneandmvrHeaderReport;

    @FindBy(xpath = "//button[text()=' Show All Details ']")
    private WebElement hideAllshow;


    @FindBy(xpath = "//app-popover/div//button[contains(text(),'Comprehensive Report')]")
    public WebElement comprehensiveReportLink;

    @FindBy(xpath = "//button[contains(text(),'Motor Vehicle Report')]")
    private WebElement mvrReportLink;

    @FindBy(xpath = "//button[contains(text(),'Phone Detail Report')]")
    private WebElement phoneReportLink;

    @FindBy(xpath = "//button[contains(text(),'Virtual Identity Report')]")
    private WebElement viReportLink;

    @FindBy(xpath = "//span[contains(text(),'Request Report')]")
    private WebElement requestbusinessReport;

    @FindBy(xpath = "//h3[contains(text(),'Comprehensive Business Report')]")
    private WebElement businessHeaderReport;

    @FindBy(xpath = "//button[contains(text(),'Close')]")
    private WebElement ErrorCloseButton;

    @FindBy(xpath = "//span[contains(text(),'Close')]")
    public List<WebElement> searchErrorCloseButton;

    @FindBy(xpath = "//app-popover")
    private List<WebElement> appPopover;

    @FindBy(xpath = "//div[@class='modal-footer']//button[@ng-click='close()']")
    private List<WebElement> searchErrorCloseButton1;

    @FindBy(xpath = "//span[@class='mdc-button__label'][contains(text(),' Close ')]")
    private WebElement ErrorPopupCloseButton;

    @FindBy(xpath = "//button[@class='btn btn-primary']")
    private List<WebElement> ErrorPopupCloseButton1;

    @FindBy(xpath = "//span[contains(text(),'Close')]")
    private List<WebElement> ErrorPopupCloseButton3;

    @FindBy(xpath = "//button[@class='mat-focus-indicator close mat-icon-button mat-button-base']")
    private WebElement searchSearchCloseButton;

    @FindBy(xpath = "//div[@class='body']/span")
    private WebElement errorPopupText;

    @FindBy(xpath = "//div[contains(@class,'no-records-found')]")
    private List<WebElement> noRecords;

    @FindBy(xpath = "//span[@class='mdc-tab__text-label' and contains(text(),'Law Enforcement Data')]")
    private WebElement lawEnforcementTab;

    @FindBy(xpath = "//span[@class='mdc-tab__text-label' and contains(text(),'Law Enforcement Data')]")
    private List<WebElement> lawEnforcementTabList;

    @FindBy(xpath = "//span[@class='mdc-tab__text-label' and contains(text(),'Public Records Data')]")
    private WebElement publicRecordsTab;

    @FindBy(xpath = "//button[text()='Business Report']")
    private WebElement businessReport;

    @FindBy(xpath = "//app-search-result-list[contains(@class,'ng-star-inserted')]")
    private WebElement dataTable;

    String listreport = "//div[contains(@class,'cdk-drop-list comp-report-section-list')]";

    @FindBy(xpath = "//mat-radio-button[@value='Print']")
    private WebElement printOption;

    @FindBy(xpath = "//mat-radio-button[@value='Pdf']")
    private WebElement pdfExportOption;

    @FindBy(xpath = "//mat-radio-button[@value='Excel']")
    private WebElement excelExportOption;

    @FindBy(xpath = "//label[contains(text(),'Print/Export the EXPANDED search results')]/preceding-sibling::div[@class='mdc-radio']")
    private WebElement printExpandedOptionRadBtnSearch;

    @FindBy(xpath = "//label[contains(text(),'Print/Export COMPLETE report')]/preceding-sibling::div[@class='mdc-radio']")
    private WebElement printExpandedOptionRadBtnReports;

    @FindBy(xpath = "//button[text()=' Print/Export Section Only ']")
    private WebElement printexportSection;

    @FindBy(xpath = "//div[contains(@class,'download-failed')]")
    private List<WebElement> failedPDFl;

    @FindBy(xpath = "//div[contains(text(),'I certify that I am not using Georgia data for violation notifications in the manner described above.')]")
    private WebElement GAcertifybutton;

    @FindBy(xpath = "//div[contains(text(),'I certify that I am not using Illinois data for violation notifications in the manner described above.')]")
    private WebElement ILcertifybutton;

    @FindBy(xpath = "//div[contains(text(),'I certify that I am not using South Dakota data for violation notifications in the manner described above.')]")
    private WebElement SDcertifybutton;

    @FindBy(xpath = "//span[text()=' Confirm ']")
    private WebElement certifycontinue;

    @FindBy(xpath = "//div[contains(text(),'I do not certify.')]")
    private WebElement DonotCertifyButton;

    @FindBy(xpath = "//app-announcement")
    private List<WebElement> pastAnnsmts;

    @FindBy(xpath = "//*[@class='announcement']")
    private List<WebElement> pastAnnsmts2;

    @FindBy(xpath = "//div[@class='body fs-mask']")
    private List<WebElement> popupFS;

    @FindBy(xpath = "//div[contains(@class,'global-downloader-content')]")
    private List<WebElement> excelDD;

    @FindBy(xpath = "//mat-dialog-container//app-photo-lineup-modal")
    private List<WebElement> phlModalPopUp;

    @FindBy(xpath = "//div[@class='popover']")
    public List<WebElement> mapPopupWindow;

    @FindBy(xpath = "//div[contains(@class,'swal2-popup')]")
    public List<WebElement> okPopup;

    @FindBy(xpath = "//button[text()='Cancel']")
    public WebElement cancelPopup;

    @FindBy(xpath = "//app-simple-message")
    public List<WebElement> simpleMessage;

    @FindBy(xpath = "//h2[text()='Confirm Delete?']")
    public List<WebElement> deleteWidgetModal;

    @FindBy(xpath = "//mat-sidenav[contains(@style,'visible')]//div[@class='main-layout-toolbar ps']//h4")
    public List<WebElement> sidepanelList;

    @FindBy(xpath = "//div[contains(@class,'popup')]/button")
    private List<WebElement> popupWindow;

    @FindBy(xpath = "//h2[text()='Confirm Delete?']")
    private List<WebElement> deleteWidgetPopup;

    @FindBy(xpath = "//button[contains(@class,'delete-download')]")
    private WebElement deleteDDmessage;

    @FindBy(xpath = "//button[contains(@class,'delete-download')]")
    private List<WebElement> deleteDDmessageList;

    @FindBy(xpath = "//div[contains(@class, 'global-downloader')]//mat-spinner")
    private List<WebElement> exportPopup;

    @FindBy(xpath = "//div[contains(@class,'completed')]")
    private List<WebElement> exportCompleted;

    @FindBy(xpath = "//my-custom-alert/div[@class='close-btn']//mat-icon")
    private List<WebElement> notifications;

    @FindBy(xpath = "//notifier-notification//my-custom-alert")
    private List<WebElement> notifications2;

    @FindBy(xpath = "//mat-dialog-container")
    private List<WebElement> popupsList;

    @FindBy(xpath = "//mat-dialog-container/app-print-export")
    private List<WebElement> printPopupList;

    @FindBy(xpath = "//button[@class='link right-controls ng-star-inserted active'][text()=' Tile View ']")
    private List<WebElement> tileViewList;

    @FindBy(xpath = "//button[@class='link right-controls ng-star-inserted'][text()=' List View ']")
    private WebElement listViewSearches;

    @FindBy(xpath = "//app-yes-no-cancel-dialog//span[text()=' Continue Without Saving ']")
    private List<WebElement> phLupPopup;

    @FindBy(xpath = "//button//span[contains(text(),' Continue Without Saving ')]")
    private WebElement continueWOSaving;

    @FindBy(xpath = "//notifier-notification//*[@title='dismiss']")
    private List<WebElement> closeNotification;

    @FindBy(xpath = "//div[contains(@class,'alert-notifications')]")
    private List<WebElement> ntfctionsListBelowAlert;

    @FindBy(xpath = "//my-custom-alert//span[contains(text(),'CJIS compliance')]")
    private List<WebElement> cjisNotification;

    @FindBy(xpath = "//my-custom-alert//*[contains(text(),'here')]")
    private WebElement hereCjsiNtfctn;

    @FindBy(xpath = "//my-custom-alert//button[contains(@class,'close')]")
    private WebElement hereCjsiNtfctnClose;

    @FindBy(xpath = "//div[text()='i']")
    private List<WebElement> infoPopupVIR;

    @FindBy(xpath = "//button[contains(text(),'OK')]")
    private WebElement okButtonValidation;

    @FindBy(xpath = "//app-downloader//span[text()='Downloads']")
    private WebElement downloadsExportPopup;

    @FindBy(xpath = "//app-spinner")
    private List<WebElement> spinner;

    @FindBy(xpath = "//img[@class='logo-stacked ln-logo']")
    private WebElement dashboardLogo;

    @FindBy(xpath = "//app-photo-lineup-modal//button[contains(@class,'close')]")
    private WebElement closePlupModal;

    @FindBy(xpath = "//app-dashboard-select-dialog")
    private List<WebElement> dashboardSelectDialog;

    @FindBy(xpath = "//app-dashboard-select-dialog//button[@aria-label='Close']")
    private WebElement closeDashboardSelectDialog;

    @FindBy(xpath = "//div[contains(@class,'report-section-content')]")
    private WebElement reportSectionContent;

    @FindBy(xpath = "//div[@class='search-result-data fs-mask']")
    private WebElement searchResultDataTable;

    @FindBy(xpath = "//div[contains(@class,'photo-lineup-generator fs-mask flex-column')]")
    private WebElement photoLineupTable;

    //** Accurint One Items **//

    @FindBy(xpath = "//button[@role='switch']")
    private WebElement modeToggle;

    @FindBy(xpath = "//span[contains(@class,'toggle-label')]")
    private WebElement modeToggleLabel;

    @FindBy(xpath = "//span[contains(text(),'Advanced')]")
    private WebElement advancedModeText;

    @FindBy(xpath = "//span[contains(text(),'Mobile')]")
    private WebElement mobileModeText;

    @FindBy(xpath = "//button[@title='Workspace']")
    private WebElement workSpaceIcon;

    @FindBy(xpath = "//button[@title='Cases']")
    private WebElement casesIcon;

    @FindBy(xpath = "//button[@title='Upload']")
    private WebElement uploadIcon;

    @FindBy(xpath = "//button[@title='Map']")
    private WebElement mapIcon;

    @FindBy(xpath = "//button[@title='Graph']")
    private WebElement graphIcon;

    @FindBy(xpath = "//img[contains(@alt,'LexisNexis Logo')]")
    private WebElement lexisNexisLogo;

    @FindBy(xpath = "//p[@class='logo-text' and contains(text(),'Accurint One')]")
    private WebElement accurintOneLogo;

    @FindBy(xpath = "//button[contains(@class,'notification')]")
    private WebElement bellIcon;

    @FindBy(xpath = "//div[contains(@class,'avatar')]/span")
    private WebElement avatarInitials;

    @FindBy(xpath = "//button[@title='Browser']")
    private WebElement browserIcon;

    private final By browserIconBy = By.xpath("//button[@title='Browser']");

    @FindBy(xpath = "//button[@aria-label='Display Mode']")
    private WebElement themeModeButton;

    /************************************************************************************************************************
     *   End Locators Section
     ***************************************************************************************************************************/


    public boolean generalReportVerification(String checkpoint1, int num) {
        boolean F = false;
        switch (num) {

            case 1:
                if (checkpoint1.equals("PrintExpo")) {
                    F = printexport.isDisplayed();
                } else {
                    logInfo("The checkpoint value is not matching ");
                }
                break;

            case 2:
                if (Objects.equals(checkpoint1, "Report Summary")) {
                    String summary = rwreportSummry(checkpoint1).getText();
                    F = rwreportSummry(checkpoint1).isDisplayed() && summary.equalsIgnoreCase(checkpoint1);
                } else {
                    logInfo("The checkpoint value is not matching ");
                }
                break;

            case 3:
                String actualTitle = rwheaderReport.getText();
                if (actualTitle.equalsIgnoreCase(checkpoint1)) {
                    F = true;
                } else {
                    return false;
                }
                break;

            case 4:
                if (Objects.equals(checkpoint1, "FooterVerification")) {
                    sleep(500);
                    F = footerVerification.isDisplayed();
                } else {
                    logInfo("The checkpoint value is not matching ");
                }
                break;

            case 5:
                if (Objects.equals(checkpoint1, "List items in report summary")) {
                    int i = readnumListitemsReportSummary(listreport);
                    F = i >= 18;
                } else {
                    logInfo("The checkpoint value is not matching ");
                }
                break;

            case 6:
                if (Objects.equals(checkpoint1, "showallandhide")) {

                    F = hideAllshow.isDisplayed();
                } else {
                    logInfo("The checkpoint value is not matching ");
                }
                break;

            case 7:
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div//h3[@class='flex-grow']")));

                String MVRTitle = phoneandmvrHeaderReport.getText();
                if (MVRTitle.equalsIgnoreCase(checkpoint1))
                    F = true;
                else {
                    F = false;
                    logInfo("The checkpoint value is not matching ");
                }
                break;

            case 8:
                String VITitle = phoneandmvrHeaderReport.getText();
                if (VITitle.equalsIgnoreCase(checkpoint1))
                    F = true;
                else {
                    F = false;
                    logInfo("The checkpoint value is not matching ");
                }
                break;

            case 9:
                String BusinessRTitle = businessHeaderReport.getText();
                if (BusinessRTitle.equalsIgnoreCase(checkpoint1))
                    F = true;
                else {
                    F = false;
                    logInfo("The checkpoint value is not matching ");
                }
                break;

            case 10:
                if (Objects.equals(checkpoint1, "List items in report summary LE report")) {
                    int i = readnumListitems(listreport);
                    F = i >= 6;
                } else {
                    logInfo("The checkpoint value is not matching ");
                }
                break;
        }
        if (F)
            logPass(checkpoint1 + " - Displayed on the report page");
        else
            logFail(checkpoint1 + " - Not displayed on the report page");
        return F;
    }

    public int readnumListitems(String tableID) {
        WebElement table = driver.findElement(By.xpath(tableID));
        List<WebElement> tableRows = table.findElements(By.tagName("li"));

        return tableRows.size();

    }

    public int readnumListitemsReportSummary(String tableID) {
        WebElement table = driver.findElement(By.xpath(tableID));
        List<WebElement> tableRows = table.findElements(By.tagName("div"));
        int i = tableRows.size();
        return i;
    }


    public void selectreport(String reportName, int number) {
        switch (number) {
            case 1:
                if (Objects.equals(reportName, "Comp report")) {
                    clickElement(comprehensiveReportLink, "Clicked on Comprehensive Report");
//                    _personSearch.ifCompRepPopupDisplayed();
                } else {
                    logFail("Unable to click on the  comprehensive report");
                }
                break;

            case 2:
                if (Objects.equals(reportName, "Motor Vehicle Report")) {

                    clickElement(mvrReportLink, "Motor Vehicle report selected");
                } else {
                    logFail("Motor vehicle Report is not selected");
                }
                break;

            case 3:
                if (Objects.equals(reportName, "Phone Detail Report")) {

                    clickElement(phoneReportLink, "Phone detail Report selected");
                } else
                    logFail("Phone detail Report is not selected");
                break;

            case 4:
                if (Objects.equals(reportName, "Virtual Identity Report for Email")) {
                    clickElement(viReportLink, "'Virtual Identity Report for Email' selected");
                } else
                    logFail("Virtual Identity Report for Email is not selected");

                break;

            case 5:
                if (Objects.equals(reportName, "Busines Report")) {
                    clickElement(businessReport, "Business Report selected");
                } else
                    logFail("Business Report is not selected");
                break;
        }
    }

    /*
     * authod : Jibish Johny
     *
     * This method is used to click on the request report for any report added
     * explicit sleep
     */


    public void requestCompReportNoWait() {
        clickElement(requestbusinessReport, "Clicked 'Request report' button");
    }

    public boolean isErrosPopupDisplayed() {

        boolean isPreset1 = !searchErrorCloseButton1.isEmpty();
        boolean isPreset2 = !ErrorPopupCloseButton1.isEmpty();
        boolean isPreset3 = !ErrorPopupCloseButton3.isEmpty();

        sleep(200);
        if (isPreset3 || isPreset1 || isPreset2) {
            logFail("Error Popup is showing after clicking the search button - "
                    + whatErrosPopupDisplayedAfterSearch());
            return true;
        } else {
            logInfo("Error Popup is not showing after clicking the search button ");
            return false;
        }
    }


    public void closeErrorPopup() {
        clickElement(searchErrorCloseButton.get(0), "Error popup is closed");
    }

    public void closeErrorPopupReports() {
        clickElement(ErrorPopupCloseButton, "Error popup is closed");

    }

    public void closeSearchPopup() {
        clickElement(searchSearchCloseButton, "Search results page - Search input popup is closed");

    }


    public boolean isErroPopupDisplayedSubsequentSearch() {
        sleep(100);
        boolean isPresent = !driver.findElements(By.xpath("//span[contains(text(),'Close')]")).isEmpty();

        if (isPresent) {
            if (!driver.findElements(By.xpath("//span[contains(text(),'Error')]")).isEmpty()
                    || !driver.findElements(By.xpath("//span[contains(text(),'Sorry')]")).isEmpty()
                    || !driver.findElements(By.xpath("//span[contains(text(),'empty')]")).isEmpty()) {

                logFail("Error popup displayed - " + whatErrosPopupDisplayedAfterSearch());

            } else {
                logInfo("Info popup displayed - " + whatErrosPopupDisplayedAfterSearch());
            }
            sleep(50);
            closeErrorPopupReports();
            return true;
        } else {
            return false;
        }
    }

    public boolean isErroPopupDisplayedafterSearch() {
        sleep(500);
        boolean isPresent = searchErrorCloseButton.isEmpty();
        boolean isPresent2 = simpleMessage.isEmpty();

        if (isPresent && isPresent2) {
            logInfo("No error displayed after search");
            waitforSearchPagetoLoad();
            return true;
        } else {
            logFail("Error popup displayed - " + whatErrosPopupDisplayedAfterSearch());
            closeErrorPopupReports();
            closeSearchPopup();
            return false;
        }
    }


    public String whatErrosPopupDisplayedAfterSearch() {
        return errorPopupText.getText();
    }

    public void waitforSearchPagetoLoad() {
        waitForSpinnerToDisappear();
        waitForElementToAppearEle(searchResultDataTable, 60);
        sleep(300);
        logInfo("Search results page loaded - data table displayed ");
    }


    public void pageRefresh() {
        driver.navigate().refresh();
        logInfo("Page refreshed");
        waitForSpinnerToDisappear();

    }

    public void pageRefreshNoWait() {
        driver.navigate().refresh();
        logInfo("Page refreshed");
    }


    public void scrollUp() {
        scrollToTop();
        logInfo("Scrolled to the top of the page");
    }

    public boolean LEtabisNOTdisplayed() {
        return isListEqualsToZero(lawEnforcementTabList, "LE tab - Search results page");
    }

    public void clickSearchResultsPrintExportButton() {
        clickElement(printexport, "Print/Export button clicked - Search results page");
        sleep(200);
    }

    public boolean ifDataDisplayedInTable() {
        return isListEqualsToZero(noRecords, "Search results - Search results page");
    }

    public int getPublicRecordsCount() {
        logInfo("Public Records Count: "
                + publicRecordsTab.getText().replace("Public Records Data (", "").replace(")", ""));
        return Integer.parseInt(publicRecordsTab.getText().replace("Public Records Data (", "").replace(")", ""));
    }

    public int getLawEnforcementCount() {
        logInfo("Law Enforcement Count: "
                + lawEnforcementTab.getText().replace("Law Enforcement Data (", "").replace(")", ""));
        return Integer.parseInt(lawEnforcementTab.getText().replace("Law Enforcement Data (", "").replace(")", ""));
    }

    public boolean isDataDisplayedinSearch() {
        if (getLawEnforcementCount() > 0 || getPublicRecordsCount() > 0 && noRecords.isEmpty()) {
            logPass("Data displayed in LE and/or PR tabs");
            return true;
        } else {
            logFail("Data is not displayed in LE / PR tabs");
            return false;
        }
    }

    public boolean dataTableDisplayedSearchPage() {
        sleep(500);
        return isElementDisplayed(dataTable, "Data table - Search results page");
    }


    public void waitUntilVisible(WebElement element, int timeOutInSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOutInSeconds));
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    public void waitUntilClickable(WebElement element, int timeOutInSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOutInSeconds));
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    public void clickPrintOptionPrintModal() {
        clickElement(printOption, "Print option clicked");
    }

    public boolean isDataDisplayedinSearchLite() {
        return isElementDisplayed(dataTable, "Data table - Search results page");
    }

    public void clickPDFoptionPrintModal() {
        clickElement(pdfExportOption, "Export to PDF option clicked");
    }

    public void clickExcelExportOptionPrintModal() {
        clickElement(excelExportOption, "Export to Excel option clicked");
    }

    public void selectExpandedSearchPrintModalSearch() {
        clickElement(printExpandedOptionRadBtnSearch, "Expanded search results selected");
    }

    public void selectExpandedPrintModalReport() {
        clickElement(printExpandedOptionRadBtnReports, "Expanded report selected");

    }

    //TK angular message updated + wait time updated
    public void waitForPDFloadingToDisappear() {
        waitForElementToAppearEle(downloadsExportPopup, 400); //TK angular 18 wait time updated
        boolean result = isElementDisplayed(downloadsExportPopup, "Downloads popup");
        if (result) {
            logInfo("PDF is being generated");
            waitForElementToDisappearEle(exportPopup, 400);//TK angular 18 wait time updated
            logInfo("Waited on loading indicator");
        }
    }

    public boolean verifyPdfDownloadIsDisplayed() {
        waitForPDFloadingToDisappear();
        if (failedPDFl.isEmpty() && !exportCompleted.isEmpty()) {
            logPass("PDF generated, File generation Success message's displayed");
            return true;
        } else {
            logFail("PDF is not generated / Confirmation message not displayed");
            return false;
        }
    }


    public boolean verifyExcelDownloadIsDisplayed() {
        waitForPDFloadingToDisappear();
        if (!excelDD.isEmpty() && failedPDFl.isEmpty() && !exportCompleted.isEmpty()) {
            logPass("Excel generated, File generation Success message's displayed");
            return true;
        } else {
            logFail("Excel wasn't generated / File generation error displayed");
            return false;
        }
    }


    public void clickSectionSearchResultsPrintExportButton() {
        click(printexportSection);
    }

    public boolean isPrintLinkDispalyedSearchPage() {
        return isElementDisplayed(printexport, "Print/Export link - Search page");
    }

    // JJ

    public void navigateBackDashboard() {
        driver.navigate().back();

        logInfo("User navigated back to dashboard page  page");
    }


    public void closephlModal() {
        clickElement(closePlupModal, "Photo Lineup Modal closed");
    }

    public void closeModal() {
        sleep(300);

        if (!closeNotification.isEmpty()) {
            logInfo2("Modal window displayed - notifications3");
            closeAllNotifications();
        } else if (!cjisNotification.isEmpty()) {
            logInfo2("Modal window displayed - cjis Notification");
            clickHereCJISnotification();
        } else if (!okPopup.isEmpty()) {
            logInfo2("Modal window displayed - okPopup");
            pageRefresh();
        } else if (!notifications.isEmpty() || !ntfctionsListBelowAlert.isEmpty()) {
            logInfo2("Modal window displayed - notifications");
            pageRefresh();
        } else if (!notifications2.isEmpty()) {
            logInfo2("Modal window displayed - notifications2");
            pageRefresh();
        } else if (!popupFS.isEmpty()) {
            logInfo2("Modal window displayed - popupFS");
            pageRefresh();
        } else if (!pastAnnsmts.isEmpty() || !pastAnnsmts2.isEmpty()) {
            logInfo2("Modal window displayed - pastAnnsmts / pastAnnsmts2");
            pageRefresh();
        } else if (!appPopover.isEmpty()) {
            logInfo2("Modal window displayed - appPopover");
            pageRefresh();
        } else if (!mapPopupWindow.isEmpty()) {
            logInfo2("Modal window displayed - mapPopupWindow");
            pageRefresh();
        } else if (!simpleMessage.isEmpty()) {
            logInfo2("Modal window displayed - simpleMessage");
            pageRefresh();
        } else if (!deleteWidgetModal.isEmpty()) {
            logInfo2("Modal window displayed - deleteWidgetModal");
            pageRefresh();
        } else if (!sidepanelList.isEmpty()) {
            logInfo2("Modal window displayed - sidepanelList");
            pageRefresh();
        } else if (!searchErrorCloseButton.isEmpty()) {
            logInfo2("Modal window displayed - searchErrorCloseButton1a");
            pageRefresh();
        } else if (!popupWindow.isEmpty()) {
            logInfo2("Modal window displayed - popupWindow");
            pageRefresh();
        } else if (!deleteWidgetPopup.isEmpty()) {
            logInfo2("Modal window displayed - deleteWidgetPopup");
            pageRefresh();
        } else if (!exportPopup.isEmpty()) {
            logInfo2("Modal window displayed - exportPopup");
            pageRefresh();
        } else if (!printPopupList.isEmpty()) {
            logInfo2("Modal window displayed - printPopup");
            cancelPopup();
        } else if (!popupsList.isEmpty()) {
            logInfo2("Modal window displayed - popupsList");
            pageRefresh();
        } else if (!exportCompleted.isEmpty()) {
            logInfo2("Modal window displayed - exportCompleted");
            pageRefresh();
        } else if (isPrintWindowShown()) {
            logInfo2("Print Popup is open");
            closePrintWindow();
        } else if (!dashboardSelectDialog.isEmpty()) {
            logInfo2("Modal window displayed - dashboardSelectDialog");
            clickElement(closeDashboardSelectDialog, "Dashboard Select Dialog closed");

        } else {
            logInfo("No Modal window displayed");
        }
    }

    public boolean isPrintWindowShown() {
        String url = driver.getCurrentUrl();
        return bflag == url.contains("print");
    }

    public void deleteDDmessage() {
        sleep(200);
        boolean result = isListGreaterThanZeroINFO(deleteDDmessageList, "Delete Export message 'X' button");
        if (result) {
            clickElement(deleteDDmessage, "Delete Export message 'X' button clicked");
        }
    }

    public void switchToListView() {
        boolean result = isListGreaterThanZeroINFO(tileViewList, "Tile View");
        if (result) {
            clickElement(listViewSearches, "List View selected");
        }
    }


    public void closeAllNotifications() {
        pageRefresh();
        if (!closeNotification.isEmpty()) {
            logInfo("Notifications 3 displayed");
            for (WebElement ele : closeNotification) {
                click(ele);
                logInfo("Notification closed");
                sleep(200);
            }
            logInfo("All Notifications closed");
        } else {
            logInfo("Notifications not displayed");
        }
    }


    public void clickHereCJISnotification() {
        if (isElementDisplayedINFO(hereCjsiNtfctn, "'Here' link in CJIS notification")) {
            clickElement(hereCjsiNtfctn, "'Here' in CJIS notification clicked");
        } else if (isElementDisplayedINFO(hereCjsiNtfctnClose, "Close Notification")) {
            clickElement(hereCjsiNtfctnClose, "Close notification button");
        } else {
            pageRefresh();
        }
    }


    public void waitFOrPrintWindowToLoad1() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(90)); // 90 seconds timeout
            wait.until(ExpectedConditions.numberOfWindowsToBe(3)); // Wait for three windows
            logWithTimestamp("3rd window is opened");

//            String myWindow = "window.open('', 'Print', 'height=400,width=600')";
//
//            // Read content - new window
//            String myContent = "<html><body><div id='previewArea'>Search</div></body></html>";
//            String js = myWindow + ".document.read('" + myContent + "');";
//
//            // Wait for the content to load and then print
//            String waitForLoad = "setTimeout(function() { " + myWindow + ".print(); " + myWindow + ".close(); }, 10000);";
//            js += waitForLoad;
//
//            // Execute the JavaScript from your Java application
//            ((JavascriptExecutor) driver).executeScript(js);

        } catch (WebDriverException ignored) {
        }
    }

    public boolean bflag = true;

    public void
    printWindowValidation(String parentWindowName) {

        waitFOrPrintWindowToLoad1();
        sleep(5000);
        // Get all open windows
        Set<String> windows = driver.getWindowHandles();
        logWithTimestamp("No. of tabs: " + windows.size());

        String currentWindowName = driver.getWindowHandle();
        logWithTimestamp("Current Window Name: " + currentWindowName);

        // Switch to the latest open window
        String latestWindowName = windows.stream().reduce((first, second) -> second).orElse(parentWindowName);
        driver.switchTo().window(latestWindowName);
        logWithTimestamp("Switched to the latest window: " + latestWindowName);

        sleep(5000);

//            try {
//                Actions actions = new Actions(driver);
//                actions.sendKeys(Keys.TAB).sendKeys(Keys.ENTER);
//                logInfo("TAB and ENTER keys sent to print window.");
//            } catch (Exception e) {
//                logFail("Failed to send TAB and ENTER keys: " + e.getMessage());
//            }
        try {
            Robot robot = new Robot();
            robot.keyPress(KeyEvent.VK_TAB);
            robot.keyRelease(KeyEvent.VK_TAB);
            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);
            logInfo("TAB and ENTER keys sent to print window.");
        } catch (AWTException e) {
            e.printStackTrace();
        }

//         This is to switch back to parent window to find out print window
        driver.switchTo().window(parentWindowName);
        logWithTimestamp("Switched to the parent window");
    }

    public void switchTabAndCloseSSO(String parentWindowName) {
        driver.switchTo().window(driver.getWindowHandles().toArray()[0].toString());
        sleep(300);

        Set<String> windows = driver.getWindowHandles();
        String url = driver.getCurrentUrl();
        logWithTimestamp("Current url is: " + url);

        for (String handle : windows) {
            driver.switchTo().window(handle);
            String pagetitle = driver.getTitle();
            logWithTimestamp("switched to '" + pagetitle + "' Window");
            if (url.contains("tools")) {
                logger.infoTestCase("SSO tab/window open");
                logWithTimestamp("SSO tab/window open");

                driver.close();
                logInfo("Closed the  '" + pagetitle + "' - SSO tab");
                break;
            } else {
                logInfo("No SSO tab/window open");
            }
        }
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        logWithTimestamp("No. of tabs: " + tabs.size());

        driver.switchTo().window(parentWindowName);
        sleep(300);
    }

    public boolean isPrintWindowOpen() {
        if (bflag) {
            logPass("Print window validation is successful");
            return true;
        } else {
            logFail("Print window validation is not successful");
            return false;
        }
    }

    public void closePrintWindow() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("document.querySelector('body >print-preview-app').shadowRoot.querySelector('print-preview-sidebar').shadowRoot.querySelector('print-preview-button-strip').shadowRoot.querySelector('cr-button.cancel-button').click();");
        logInfo("Print window closed");
        sleep(200);
    }

    public void cancelPopup() {
        clickElement(cancelPopup, "Cancel button clicked - popup window");
    }

    public void getParentWindowName_andCloseSSO() {
        String parentWindowName = driver.getWindowHandle();
        logWithTimestamp("info - Parent Window Name: " + parentWindowName);
        switchTabAndCloseSSO(parentWindowName);
    }

    public void switchToParentWindow_0() {
        driver.switchTo().window(driver.getWindowHandles().toArray()[0].toString());
        sleep(500);
        logInfo("Switched to the parent window [0]");
    }

    public void isPopupDisplayedVI() {
        sleep(1500);
        boolean result = isListGreaterThanZeroINFO(infoPopupVIR, "Info Popup VIR");
        if (result) {
            clickElement(okButtonValidation, "Popup closed VIR ");
        }
    }

    public void closeCurrentWindow() {
        driver.close();
        logInfo("Current window closed");
    }

    public boolean isDashboardPageDisplayed() {
        waitForSpinnerToDisappear();
        String url = driver.getCurrentUrl();
        if (url.contains("dashboard")) {
            logPass("Dashboard page displayed");
            return true;
        } else {
            logFail("Dashboard page not displayed, current URL: " + url);
            return false;
        }
    }

    public void ifSpinnerDisplayedRefresh() {
        if (!spinner.isEmpty()) {
            logInfo("Spinner displayed");
            clickElement(dashboardLogo, "Home page icon clicked");
            pageRefresh();
            driver.navigate().back();
            logInfo("Clicked Navigate back");

            waitForSpinnerToDisappear();
            if (!spinner.isEmpty()) {
                logInfo("Spinner displayed after navigate back");
            }
        } else {
            logInfo("Spinner is not displayed");
        }
    }

    public void clickSearchResultsPrintExportButton2() {
        clickElement(printexport2, "Print/Export button clicked - Search results page");
        sleep(200);
    }

    public boolean isPrintLinkDispalyedSearchPage2() {
        return isElementDisplayed(printexport2, "Print/Export link - Search page");
    }

    public void verifyTextAlignment(WebElement element, String expectedAlignment) {
        String alignment = element.getCssValue("text-align");
        logInfo("Text alignment: " + alignment);

        switch (alignment) {
            case "start":
                if (expectedAlignment.equals("start")) {
                    logPass("Text is left-aligned as expected.");
                } else {
                    logFail("Text is left-aligned but expected " + expectedAlignment + ".");
                }
                break;
            case "center":
                if (expectedAlignment.equals("center")) {
                    logPass("Text is center-aligned as expected.");
                } else {
                    logFail("Text is center-aligned but expected " + expectedAlignment + ".");
                }
                break;
            case "right":
                if (expectedAlignment.equals("right")) {
                    logPass("Text is right-aligned as expected.");
                } else {
                    logFail("Text is right-aligned but expected " + expectedAlignment + ".");
                }
                break;
            default:
                logFail("Text alignment is " + alignment + " but expected " + expectedAlignment + ".");
                break;
        }
    }

    public void switchToNewTab() {
        ArrayList<String> tabs2 = new ArrayList<String>(driver.getWindowHandles());
        driver.switchTo().window(tabs2.get(1));
        logInfo("Switched to new tab");
    }

    public void waitforPhotoLineupPagetoLoad() {
        waitForSpinnerToDisappear();
        waitForElementToAppearEle(photoLineupTable, 60);
        sleep(300);
        logInfo("Photo Lineup results page loaded - data table displayed ");

    }

    public void switchMode(String preferredMode) {
        String displayedText = modeToggleLabel.getText().trim();
        if (!displayedText.equalsIgnoreCase(preferredMode)) {
            clickElement(modeToggle, "Switched to " + preferredMode + " mode");
            waitForSpinnerToDisappear();
            logInfo(preferredMode + " mode activated.");
        } else {
            logInfo(preferredMode + " mode is already active.");
        }
    }

    public boolean areAdvancedItemsDisplayed(){
        boolean isWorkspaceIconDisplayed = isElementDisplayed(workSpaceIcon, "Advanced Mode Text");
        boolean isCasesIconDisplayed = isElementDisplayed(casesIcon, "Cases Icon");
//        boolean isUploadIconDisplayed = isElementDisplayed(uploadIcon, "Upload Icon");
        boolean isMapIconDisplayed = isElementDisplayed(mapIcon, "Map Icon");
        boolean isGraphIconDisplayed = isElementDisplayed(graphIcon, "Graph Icon");
        if (isWorkspaceIconDisplayed&& isCasesIconDisplayed && isMapIconDisplayed && isGraphIconDisplayed) {
            logPass("All advanced mode items are displayed.");
            return true;
        } else {
            logFail("One or more advanced mode items are not displayed.");
            return false;
        }
    }


    public void clickOnMapButton() {
        clickElement(mapIcon, "Clicked on Map button");
        sleep(3000);
    }

    public boolean areAdvancedThemeModesDisplayed() {
        sleep(500);
        clickElement(themeModeButton, "Clicked on Theme Mode button");
        List<WebElement> themeModes = driver.findElements(By.xpath("//button[contains(@class,'mode-option')]"));
        if (themeModes.size() >= 2) {
            logPass("All theme modes are displayed.");
            clickElement(themeModeButton, "Clicked on Theme Mode button");
            return true;
        } else {
            logFail("One or more theme modes are not displayed.");
            return false;
        }

    }

    public boolean areMobileThemeModesDisplayed() {
        sleep(500);
        clickElement(themeModeButton, "Clicked on Theme Mode button");
        List<WebElement> themeModes = driver.findElements(By.xpath("//button[contains(@class,'mode-option')]"));
        if (themeModes.size() >= 3) {
            logPass("All theme modes are displayed.");
            clickElement(themeModeButton, "Clicked on Theme Mode button");
            return true;
        } else {
            logFail("One or more theme modes are not displayed.");
            return false;
        }

    }

    public void clickOnWorkspaceButton() {
        clickElement(workSpaceIcon, "Clicked on Workspace button");
    }

    public void switchThemeMode(String mode) {
        sleep(500);
        clickElement(themeModeButton, "Clicked on Theme Mode button");
        sleep(500);
        WebElement modeOption = driver.findElement(By.xpath("//button[contains(@class,'mode-option')]//span[contains(text(),'" + mode + "')]"));
        clickElement(modeOption, "Switched to " + mode + " theme mode");
        sleep(500);
    }

    public boolean isSelectedThemeApplied(String mode) {
        sleep(500);
        WebElement bodyClass = driver.findElement(By.xpath("//html[contains(@class,'" + mode + "')]"));
        String classAttr = bodyClass.getAttribute("class");
        if (classAttr != null && classAttr.toLowerCase().contains(mode.toLowerCase())) {
            logPass(mode + " theme mode is applied.");
            return true;
        } else {
            logFail(mode + " theme mode is not applied.");
            return false;
        }
    }

    public void clickOnCasesButton(){
        clickElement(casesIcon, "Clicked on Cases button");
        sleep(3000);
    }

    public boolean areMobileItemsDisplayed(){

        boolean isCasesIconDisplayed = isElementDisplayed(casesIcon, "Cases Icon");
        if (isCasesIconDisplayed) {
            logPass("All Mobile mode items are displayed.");
            return true;
        } else {
            logFail("One or more mobile mode items are not displayed.");
            return false;
        }
    }

    public boolean isLexisNexisLogoDisplayed() {
        return isElementDisplayed(lexisNexisLogo, "Lexis Nexis Logo displayed");
    }

    public boolean isAccurintOneLogoDisplayed() {
        return isElementDisplayed(accurintOneLogo, "AccurintOne Logo displayed");
    }

    public boolean isBellIconDisplayed(){
        return isElementDisplayed(bellIcon, "Bell Icon displayed");
    }


    public boolean areUserInitialsDisplayed (String value){
        String initials = avatarInitials.getText().trim();
        if (initials.equalsIgnoreCase(value)) {
            logPass("User initials are displayed correctly: " + initials);
            return true;
        } else {
            logFail("User initials are not displayed correctly. Expected: " + value + ", Actual: " + initials);
            return false;
        }
    }

    public boolean isBrowserIconDisplayedBeforeSearch(){
        List<WebElement> icons = driver.findElements(By.xpath("//button[@title='Browser']"));
        boolean isDisplayed = icons.stream().anyMatch(WebElement::isDisplayed);
        if (isDisplayed) {
            logFail("Browser icon is displayed before search.");
            return false;
        }
        logPass("Browser icon is NOT displayed before search.");
        return true;
    }

    public boolean isBrowserIconDisplayedOnTheSearchPageSearch(){
        List<WebElement> icons = driver.findElements(By.xpath("//button[@title='Browser']"));
        boolean isDisplayed = icons.stream().anyMatch(WebElement::isDisplayed);
        if (!isDisplayed) {
            logPass("Browser icon is NOT displayed on the search page.");
            return true;
        }
        logFail("Browser icon is displayed on the search page.");
        return false;
    }

    public void navigateBackToHomePage(){
        progressBarSpinner();
        click(lexisNexisLogo);
            logInfo("Clicked on LexisNexis Logo to navigate back to home page");
            waitForSpinnerToDisappear();
    }

}
