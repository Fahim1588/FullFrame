package com.lexisnexis.risk.a1.pages;

import com.lexisnexis.risk.a1.base.BasePage;
import com.lexisnexis.risk.a1.utilities.ExtentReport;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class Cases extends BasePage {

    public Cases(WebDriver pDriver, ExtentReport plogger){
        driver=pDriver;
        logger=plogger;
        PageFactory.initElements(driver, this);
    }

    /**************************************************************
     * Start element locators
     *******************************************************************/

    @FindBy(xpath = "//div[contains(@class,'cases-landing')]")
    private WebElement casesPageLanding;

    @FindBy(xpath="//span[contains(text(),'New Case')]")
    private WebElement newCaseButton;

    @FindBy(xpath = "//app-modal-header[@title='New Case']")
    private WebElement newCaseModalHeader;

    @FindBy(xpath = "//input[@id='caseName']")
    private WebElement caseNameInputField;

    @FindBy(xpath = "//input[@id='caseNumber']")
    private WebElement caseNumberInputField;

    @FindBy(xpath="//textarea[@id='caseDescription']")
    private WebElement caseDescriptionInputField;

    @FindBy(xpath = "//input[@id='labelInput']")
    private WebElement caseLabelsInputField;

    @FindBy(xpath = "(//button[contains(@class,'mdc-switch')])[2]")
    private WebElement makeCaseConfidentialButton;

    @FindBy(xpath = "//mat-select[@id='statusSelect']")
    private WebElement caseStatusDropdown;

    @FindBy(xpath = "//button//span[contains(text(),'Next')]")
    private WebElement newCaseNextButton;

    @FindBy(xpath = "//div[contains(text(),'Private')]")
    private WebElement shareCasePrivateSelect;

    @FindBy(xpath = "//button//span[contains(text(),'Done')]")
    private WebElement newCaseDoneButton;

    @FindBy(xpath = "//button//span[contains(@class,'label') and contains(text(),'Delete')]")
    private WebElement deleteCaseButton;

    @FindBy(xpath = "//app-modal-header[@title='Add to Case']")
    private WebElement addToCaseModal;

    @FindBy(xpath = "//button//span[contains(text(),'Cancel')]")
    private WebElement cancelButtonOnAddToCaseModal;

    /**************************************************************
     * End element locators
     *******************************************************************/

    public boolean isCasesPageDisplayed(){

        boolean isCasesPageDisplayed = isElementDisplayed(casesPageLanding, "Cases Page Landing Displayed");
        if(isCasesPageDisplayed){
            logPass("Cases Page is displayed successfully");
            return true;
        } else {
            logFail("Cases Page is not displayed");
            return false;
        }
    }

    public void clickOnNewCaseButton(){
        clickElement(newCaseButton, "New Case Button");
        sleep(500);
    }

    public boolean isNewCaseModalDisplayed() {
        boolean isNewCaseModalDisplayed = isElementDisplayed(newCaseModalHeader, "New Case Modal Header Displayed");
        if (isNewCaseModalDisplayed) {
            logPass("New Case Modal is displayed successfully");
            return true;
        } else {
            logFail("New Case Modal is not displayed");
            return false;
        }
    }

    public boolean areNewCaseModalFieldsDisplayed() {
        boolean isCaseNameFieldDisplayed = isElementDisplayed(caseNameInputField, "Case Name Input Field Displayed");
        boolean isCaseNumberFieldDisplayed = isElementDisplayed(caseNumberInputField, "Case Number Input Field Displayed");
        boolean isCaseDescriptionFieldDisplayed = isElementDisplayed(caseDescriptionInputField, "Case Description Input Field Displayed");
        boolean isCaseLabelsFieldDisplayed = isElementDisplayed(caseLabelsInputField, "Case Labels Input Field Displayed");
        boolean isMakeCaseConfidentialButtonDisplayed = isElementDisplayed(makeCaseConfidentialButton, "Make Case Confidential Button Displayed");
        boolean isCaseStatusDropdownDisplayed = isElementDisplayed(caseStatusDropdown, "Case Status Dropdown Displayed");

        if (isCaseNameFieldDisplayed && isCaseNumberFieldDisplayed && isCaseDescriptionFieldDisplayed &&
                isCaseLabelsFieldDisplayed && isMakeCaseConfidentialButtonDisplayed && isCaseStatusDropdownDisplayed) {
            logPass("All New Case Modal fields are displayed successfully");
            return true;
        } else {
            logFail("One or more New Case Modal fields are not displayed");
            return false;
        }
    }

    public void enterCaseName(String caseName) {
        enterText(caseNameInputField, caseName);
        logInfo2("Entered Case Name: " + caseName);
    }

    public void enterCaseNumber(String caseNumber) {
        enterText(caseNumberInputField, caseNumber);
        logInfo2("Entered Case Number: " + caseNumber);
    }

    public void enterCaseDescription(String caseDescription) {
        enterText(caseDescriptionInputField, caseDescription);
        logInfo2("Entered Case Description: " + caseDescription);
    }

    public void enterCaseLabels(String caseLabels) {
        enterText(caseLabelsInputField, caseLabels);
        logInfo2("Entered Case Labels: " + caseLabels);
    }

    public void setMakeCaseConfidentialButton(boolean makeConfidential) {
        boolean isSelected = makeCaseConfidentialButton.getAttribute("class").contains("mdc-switch--checked");
        if (makeConfidential != isSelected) {
            clickElement(makeCaseConfidentialButton, "Make Case Confidential Button");
            logInfo2("Set Make Case Confidential to: " + makeConfidential);
        }
    }

    public void selectCaseStatus(String status) {
        clickElement(caseStatusDropdown, "Case Status Dropdown");
        sleep(500);
        WebElement statusOption = driver.findElement(By.xpath("//mat-option//span//span//span[contains(text(),'" + status + "')]"));
        clickElement(statusOption, "Case Status Option: " + status);
        logInfo2("Selected Case Status: " + status);
    }

    public void clickOnShareCasePrivateSelect(){
        clickElement(shareCasePrivateSelect, "Share Case Private Select");
        sleep(500);
    }

    public void clickOnNewCaseNextButton(){
        clickElement(newCaseNextButton, "New Case Next Button");
        sleep(500);
    }

    public void clickOnCreatedCaseMenu(int caseIndex){
        WebElement createdCaseMenu = driver.findElement(By.xpath("(//button[@aria-label='Case actions'])[" + (caseIndex + 1) + "]"));
        clickElement(createdCaseMenu, "Created Case Menu Button at index: " + caseIndex);
        sleep(300);
    }

    public void selectCreatedCaseMenuItems(String itemName){
        WebElement menuItem = driver.findElement(By.xpath("//button[@role='menuitem']//mat-icon[contains(text(),'"+itemName+"')]"));
        clickElement(menuItem, "Menu Item: " + itemName);
        sleep(300);
    }

    public void deleteCreatedCaseButton(){
        clickElement(deleteCaseButton, "Delete Case Button");
        sleep(300);
    }

    public void deleteCreatedCase(String caseName){
        clickOnCreatedCaseMenu(0);
        selectCreatedCaseMenuItems("delete");
        deleteCreatedCaseButton();
        logInfo2("Deleted Case: " + caseName);
    }

    public void deleteAllTheCases() {
        By caseNameLocator = By.xpath("(//app-case-actions-menu//button[@aria-label='Case actions'])//../../../preceding-sibling::div/div[contains(@class,'case-name')]");
        boolean deletedAny = false;
        while (true) {
            List<WebElement> caseNames = driver.findElements(caseNameLocator);
            if (caseNames.isEmpty()) {
                logInfo2("No Cases Present");
                break;
            }
            String caseName = caseNames.get(0).getText();
            deleteCreatedCase(caseName);
            sleep(300);
            deletedAny = true;
        }
        if (deletedAny) {
            logInfo2("Deleted all Cases");
        }
    }

    public void clickOnNewCaseDoneButton(){
        clickElement(newCaseDoneButton, "New Case Done Button");
        sleep(500);
    }

    public void clickOnCreatedCase(String caseName){
        WebElement createdCase = driver.findElement(By.xpath("//div//span[@class='case-number' and contains(text(),'" + caseName + "')]"));
        clickElement(createdCase, "Created Case: " + caseName);
        sleep(500);
    }

    public void clickOnCaseEntities(String entityName){
        WebElement caseEntitiesTab = driver.findElement(By.xpath("//mat-panel-title//span[@class='type-label' and contains(text(),'" + entityName + "')]"));
        clickElement(caseEntitiesTab, "Case Entities Tab: " + entityName);
        sleep(500);
    }

    public boolean isAddedRecordDisplayedInCase(String dataFileValue) {

        String[] dataParts = dataFileValue.trim().split("\\s+");
        String lastDataPiece = dataParts[dataParts.length - 1].toLowerCase();
        System.out.println("Last piece from data: " + lastDataPiece);

        WebElement recordElement = driver.findElement(By.xpath("//div[@class='sub']"));
        String[] recordParts = recordElement.getText().trim().split("\\s+");
        String lastRecordPiece = recordParts[recordParts.length - 1].toLowerCase();
        System.out.println("Last piece from record: " + lastRecordPiece);

        boolean isMatch = lastDataPiece.equals(lastRecordPiece);
        if (isMatch) {
            logPass("Last piece matches: " + lastDataPiece);
        } else {
            logFail("Last piece does not match. Data: " + lastDataPiece + ", Record: " + lastRecordPiece);
        }
        return isMatch;
    }



    public boolean isAddToCaseModalDisplayed() {
        sleep(1000);
        boolean isDisplayed = isElementDisplayed(addToCaseModal, "Add to Case Modal Header Displayed");
        if (isDisplayed) {
            logPass("Add to Case Modal is displayed successfully");
            return true;
        } else {
            logFail("Add to Case Modal is not displayed");
            return false;
        }


    }


    public void cancelAddToCaseModal (){
        clickElement(cancelButtonOnAddToCaseModal, "Cancel Button on Add to Case Modal");
        sleep(500);
    }






}
