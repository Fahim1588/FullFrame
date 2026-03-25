package com.lexisnexis.risk.a1.pages;

import com.lexisnexis.risk.a1.base.BasePage;
import com.lexisnexis.risk.a1.utilities.ExtentReport;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class Workspace extends BasePage {

    public Workspace(WebDriver pDriver, ExtentReport plogger){
        driver=pDriver;
        logger=plogger;
        PageFactory.initElements(driver, this);
    }

    /**************************************************************
     * Start element locators
     *******************************************************************/

    @FindBy(xpath = "(//button//span[contains(@class,'mdc-button') and contains(text(),'Build Dashboard')])[1]")
    private WebElement buildDashboardButtonUpper;

    @FindBy(xpath = "(//button//span[contains(@class,'mdc-button') and contains(text(),'Build Dashboard')])[2]")
    private WebElement buildDashboardButtonLower;

    @FindBy(xpath="//span[contains(@class,'mdc-tab') and contains(text(),'My Dashboard')]")
    private WebElement myDashboardTab;

    @FindBy(xpath = "//span[contains(@class,'mdc-tab') and contains(text(),'Shared')]")
    private WebElement sharedDashboardTab;

    @FindBy(xpath="//input[contains(@placeholder,'Enter dashboard name')]")
    private WebElement enterDashboardNameField;

    @FindBy(xpath="//div//label[contains(text(),'RMS')]")
    private WebElement dBDataSourcesRMSOption;

    @FindBy(xpath="//div//label[contains(text(),'CFS')]")
    private WebElement dBDataSourcesCFSOption;

    @FindBy(xpath="//div//label[contains(text(),'Jail Booking')]")
    private WebElement dBDataSourcesJailBookingOption;

    @FindBy(xpath="//div//label[contains(text(),'Citations')]")
    private WebElement dBDataSourcesCitationsOption;

    @FindBy(xpath="//div//label[contains(text(),'Bar Chart')]")
    private WebElement dBChartTypesBarOption;

    @FindBy(xpath="//div//label[contains(text(),'Line Chart')]")
    private WebElement dBChartTypesLineOption;

    @FindBy(xpath="//div//label[contains(text(),'Pie Chart')]")
    private WebElement dBChartTypesPieOption;

    @FindBy(xpath="//div//label[contains(text(),'Table')]")
    private WebElement dBChartTypesTableOption;

    @FindBy(xpath="//h3[@class='dashboard-title']")
    private List<WebElement> myDashboardTitles;

    @FindBy(xpath = "//button//span[contains(text(),'Delete')]")
    private WebElement dbCardDeleteButton;

    @FindBy(xpath = "//span[contains(@class,'mdc-tab') and contains(text(),'Uploads')]")
    private WebElement wsUploadsOption;

    @FindBy(xpath = "//span[contains(@class,'mdc-tab') and contains(text(),'Visualization')]")
    private WebElement wsVisualizationOption;

    @FindBy(xpath = "//span[contains(@class,'mdc-tab') and contains(text(),'Photo')]")
    private WebElement wsPLUOption;

    @FindBy(xpath = "//span[contains(@class,'mdc-tab') and contains(text(),'Watchlist')]")
    private WebElement wsWatchlistOption;





    /**************************************************************
     * End element locators
     *******************************************************************/

    public boolean areWorkspaceOptionsDisplayed(){
//Keeping these previous options for now
//        waitForElementToAppearEle(buildDashboardButtonUpper,10);
//        boolean isBuildDashboardButtonDisplayed = isElementDisplayed(buildDashboardButtonUpper,"Build Dashboard button displayed");
//        logPass("Build Dashboard button is displayed: " + isBuildDashboardButtonDisplayed);

//        boolean isMyDashboardTabDisplayed = isElementDisplayed(myDashboardTab,"My Dashboard tab displayed");
//        logPass("My Dashboard tab is displayed: " + isMyDashboardTabDisplayed);

//        boolean isSharedDashboardTabDisplayed = isElementDisplayed(sharedDashboardTab,"Shared Dashboard tab displayed");
//        logPass("Shared Dashboard tab is displayed: " + isSharedDashboardTabDisplayed);

        sleep(500);
        boolean isUploadsOptionDisplayed = isElementDisplayed(wsUploadsOption,"Uploads option displayed");
        logPass("Uploads option is displayed: " + isUploadsOptionDisplayed);

        boolean isVisualizationOptionDisplayed = isElementDisplayed(wsVisualizationOption,"Visualization option displayed");
        logPass("Visualization option is displayed: " + isVisualizationOptionDisplayed);

        boolean isPLUOptionDisplayed = isElementDisplayed(wsPLUOption,"Photo option displayed");
        logPass("Photo option is displayed: " + isPLUOptionDisplayed);

        boolean isWatchlistOptionDisplayed = isElementDisplayed(wsWatchlistOption,"Watchlist option displayed");
        logPass("Watchlist option is displayed: " + isWatchlistOptionDisplayed);


        return isUploadsOptionDisplayed && isVisualizationOptionDisplayed && isPLUOptionDisplayed && isWatchlistOptionDisplayed;
    }

    public void clickOnBuildDashboardButton1(){
        clickElement(buildDashboardButtonUpper,"Build Dashboard button clicked");
    }

    public void clickOnBuildDashboardButton2(){
        clickElement(buildDashboardButtonLower,"Build Dashboard button clicked");
    }

    public boolean checkbox(String value) {
        boolean isPresent = !driver.findElements(By.xpath(value)).isEmpty();
        if (isPresent) {
            logInfo("Checked");
            return true;
        } else {
            logInfo("Not Checked");
            return false;
        }
    }

    public String selectIndividualLocatorChecked(String type) {
        return "//label[contains(text(),'"+type+"')]//ancestor::mat-checkbox[contains(@class,'checked')]";
    }

    public void selectSingleDbOption(String option){
        WebElement optionCheckbox = driver.findElement(
                By.xpath("//div//label[contains(text(),'"+option+"')]")
        );
        if (!checkbox(selectIndividualLocatorChecked(option))){
            clickElement(optionCheckbox, option + " Data Source option selected");
            sleep(500);
        } else {
            logInfo(option + " Data Source option is already selected");
        }
    }

    public boolean bDBDataSourcesOptionsDisplayed(){
        boolean isRMSOptionDisplayed = isElementDisplayed(dBDataSourcesRMSOption,"RMS Data Source option displayed");
        logPass("RMS Data Source option is displayed: " + isRMSOptionDisplayed);

        boolean isCFSOptionDisplayed = isElementDisplayed(dBDataSourcesCFSOption,"CFS Data Source option displayed");
        logPass("CFS Data Source option is displayed: " + isCFSOptionDisplayed);

        boolean isJailBookingOptionDisplayed = isElementDisplayed(dBDataSourcesJailBookingOption,"Jail Booking Data Source option displayed");
        logPass("Jail Booking Data Source option is displayed: " + isJailBookingOptionDisplayed);

        boolean isCitationsOptionDisplayed = isElementDisplayed(dBDataSourcesCitationsOption,"Citations Data Source option displayed");
        logPass("Citations Data Source option is displayed: " + isCitationsOptionDisplayed);

        return isRMSOptionDisplayed && isCFSOptionDisplayed && isJailBookingOptionDisplayed && isCitationsOptionDisplayed;
    }

    public boolean bDBChartTypesOptionsDisplayed(){
        boolean isBarOptionDisplayed = isElementDisplayed(dBChartTypesBarOption,"Bar Chart option displayed");
        logPass("Bar Chart option is displayed: " + isBarOptionDisplayed);

        boolean isLineOptionDisplayed = isElementDisplayed(dBChartTypesLineOption,"Line Chart option displayed");
        logPass("Line Chart option is displayed: " + isLineOptionDisplayed);

        boolean isPieOptionDisplayed = isElementDisplayed(dBChartTypesPieOption,"Pie Chart option displayed");
        logPass("Pie Chart option is displayed: " + isPieOptionDisplayed);

        boolean isTableOptionDisplayed = isElementDisplayed(dBChartTypesTableOption,"Table option displayed");
        logPass("Table option is displayed: " + isTableOptionDisplayed);

        return isBarOptionDisplayed && isLineOptionDisplayed && isPieOptionDisplayed && isTableOptionDisplayed;
    }

    public void enterDashboardName(String dashboardName){
        enterText(enterDashboardNameField,dashboardName);
        logInfo("Entered dashboard name: " + dashboardName);
    }

    public boolean isDashboardCreated(String dashboardName){
        waitForElementToAppearEle(myDashboardTitles.get(0),10);
        for (WebElement titleElement : myDashboardTitles){
            String titleText = getElementText(titleElement);
            if (titleText.equalsIgnoreCase(dashboardName)){
                logPass("Dashboard with name '" + dashboardName + "' is created and displayed.");
                return true;
            }
        }
        logFail("Dashboard with name '" + dashboardName + "' is not found.");
        return false;
    }

    public void deleteMyDashboard(String dashboardName) {
        for (WebElement titleElement : myDashboardTitles) {
            String titleText = getElementText(titleElement);
            if (titleText.equalsIgnoreCase(dashboardName)) {
                // Locate the menu section for the specific dashboard card
                WebElement menuSection = driver.findElement(By.xpath(
                        "//h3[@class='dashboard-title' and contains(text(),'" + dashboardName + "')]/ancestor::mat-card//div[@class='menu-section']"
                ));

                menuSection.click();

                WebElement deleteButton = driver.findElement(By.xpath(
                        "//h3[@class='dashboard-title' and contains(text(),'" + dashboardName + "')]/ancestor::mat-card//button//span[contains(text(),'Delete')]"
                ));
                clickElement(deleteButton, "Delete button clicked for dashboard: " + dashboardName);
                // Confirm deletion in the dialog
                WebElement confirmDeleteButton = driver.findElement(By.xpath("//button//span[contains(text(),'Delete')]"));
                clickElement(confirmDeleteButton, "Confirmed deletion of dashboard: " + dashboardName);
                logPass("Dashboard with name '" + dashboardName + "' has been deleted.");
                return;
            }
        }
        logFail("Dashboard with name '" + dashboardName + "' not found for deletion.");
    }

}
