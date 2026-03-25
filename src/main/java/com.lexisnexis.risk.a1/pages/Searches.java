package com.lexisnexis.risk.a1.pages;

import com.lexisnexis.risk.a1.base.BasePage;
import com.lexisnexis.risk.a1.utilities.ExtentReport;
import org.openqa.selenium.*;
import org.openqa.selenium.Point;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.awt.*;
import java.awt.datatransfer.DataFlavor;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.List;
import java.util.regex.Pattern;

public class Searches extends BasePage {

    public Searches(WebDriver pDriver, ExtentReport plogger){
        driver=pDriver;
        logger=plogger;
        PageFactory.initElements(driver, this);
    }

    /**************************************************************
     * Start element locators
     *******************************************************************/

    @FindBy(xpath = "//input[contains(@class,'search')]")
    private WebElement searchBar;

    @FindBy(xpath = "//button[contains(@class,'submit-btn')]")
    private WebElement searchBarSubmitButton;

    @FindBy(xpath = "(//div[@class='actions']/button)[3]")
    private WebElement actionsButtonHalfExpanded;

    @FindBy(xpath = "//app-comp-report-header")
    private WebElement halfCompReportHeader;

    @FindBy(xpath = "(//div[@class='actions']/button)[2]")
    private WebElement actionsButtonFullExpanded;

    @FindBy(xpath = "//div[@class='header-container']")
    private WebElement compReportHeader;

    @FindBy(xpath = "(//div[@class='actions']//mat-icon[contains(text(),'open_in_new')])[1]")
    private WebElement previewButton;

    @FindBy(xpath = "(//mat-icon[contains(text(),'content_copy')])[1]")
    private WebElement copyButton;

    @FindBy(xpath = "(//mat-icon[contains(text(),'content_copy')])[3]//parent::button")
    private WebElement copyButtonLexId;

    @FindBy(xpath = "(//mat-icon[contains(text(),'content_copy')])[4]//parent::button")
    private WebElement copyButtonNameVariation;

    @FindBy(xpath = "//strong[contains(text(),'LexID')]//parent::div//following-sibling::div")
    private WebElement lexIdValue;

    @FindBy(xpath = "//strong[contains(text(),'Name Variation')]//parent::div//following-sibling::div")
    private WebElement nameVariationValue;

    @FindBy(xpath = "(//mat-icon[contains(text(),'keyboard_backspace')])[1]")
    private WebElement backButton;

    @FindBy(xpath = "//span[contains(@class,'mdc-tab__content')]//span")
    private List<WebElement> tabsInPreviewPage;

    private List<WebElement> relatedEntitiesSectionsCountAndName(int ind) {
        return driver.findElements(By.xpath("(//mat-expansion-panel)["+ind+"]//mat-panel-title//span"));}
    private List<WebElement> records (int ind){
        return driver.findElements(By.xpath("(//mat-expansion-panel)["+ind+"]//tr"));}

    @FindBy(xpath = "//div[@class='current-image']//img")
    private WebElement profileImage;

    @FindBy(xpath = "//div[@class='info-row']//div[@class='date']")
    private WebElement imageDate;

    @FindBy(xpath = "//div[@class='thumb-row']")
    private WebElement imageThumbnail;

    @FindBy(xpath = "//mat-icon[contains(text(),'folder_open')]")
    private WebElement folderIconInPreviewPage;

    @FindBy(xpath = "//*[contains(text(),'Add to Case')]")
    private WebElement addToCaseLabelInPreviewPage;

    @FindBy(xpath = "//*[contains(text(),'Pin')]")
    private WebElement pinLabelInPreviewPage;

    @FindBy(xpath = "//mat-icon[contains(text(),'push_pin')]")
    private WebElement pinIconInPreviewPage;

    @FindBy(xpath = "//mat-icon[contains(text(),'more_horiz')]")
    private WebElement elipesIconInPreviewPage;

    @FindBy(xpath = "//*[contains(@class,'header-row')]//h3")
    private WebElement recordHeader;



    /**************************************************************
     * End element locators
     *******************************************************************/


    public boolean isSearchBarDisplayed() {
        boolean isSearchBarDisplayed = isElementDisplayed(searchBar, "Search Bar");
        boolean isSearchBarPlaceHolderDisplayed = searchBar.getAttribute("placeholder").equalsIgnoreCase("Search or Drop Image");
        if (isSearchBarDisplayed && isSearchBarPlaceHolderDisplayed) {
            logPass("Search bar and placeholder are displayed.");
            return true;
        } else {
            logFail("Search bar or placeholder is not displayed.");
            return false;
        }
    }

    public void enterSearchText(String searchText) {
        enterText(searchBar, searchText);
        String maskedId = searchText.replaceAll("\\d", "*");
        logInfo("Search Text: " + maskedId);
    }

    public void clickOnSearchBarSubmitButton() {
        clickElement(searchBarSubmitButton,"Clicked on Search Bar Submit button.");
        progressBarSpinner();
        sleep(5000);

    }

    public void expandSearchResultTab(String tab) {
        progressBarSpinner();
        List<WebElement> allTabs = driver.findElements(By.xpath("//span[contains(@class,'mat-expansion-indicator')]/preceding-sibling::span//span[contains(text(),'" + tab + "')]"));
        for (WebElement searchResultsTab : allTabs) {
            if (searchResultsTab.getText().equalsIgnoreCase(tab)) {
                List<WebElement> expandedHeader = searchResultsTab.findElements(
                        By.xpath("./ancestor::mat-expansion-panel-header[@aria-expanded='true']")
                );
                if (!expandedHeader.isEmpty()) {
                    logInfo(tab + " tab is already expanded.");
                    break;
                }
                clickElement(searchResultsTab, "Clicked on " + tab + " tab in search results.");
                progressBarSpinner();
                break;
            }
        }
    }

    public void closeSearchResultTab(String tab) {
        progressBarSpinner();
        List<WebElement> allTabs = driver.findElements(By.xpath("//span[contains(@class,'mat-expansion-indicator')]/preceding-sibling::span//span[contains(text(),'" + tab + "')]"));
        for (WebElement searchResultsTab : allTabs) {
            if (searchResultsTab.getText().equalsIgnoreCase(tab)) {
                List<WebElement> expandedHeader = searchResultsTab.findElements(
                        By.xpath("./ancestor::mat-expansion-panel-header[@aria-expanded='true']")
                );
                if (expandedHeader.isEmpty()) {
                    logInfo(tab + " tab is already collapsed.");
                    break;
                }
                clickElement(searchResultsTab, "Closed " + tab + " tab in search results.");
                progressBarSpinner();
                break;
            }
        }
    }

    public boolean searchBarResultsDisplayed(String tab) {
        progressBarSpinner();
        List<WebElement> resultsCount = driver.findElements(By.xpath(
                "//mat-panel-title[contains(@class,'mat-expansion-panel-header-title')]//span[contains(text(),'" + tab + "')]/preceding-sibling::span[contains(text(),'')]"
        ));
        int countInt = 0;
        for (WebElement count : resultsCount) {
            String countStr = count.getText().replaceAll("[^0-9]", "");
            if (!countStr.isEmpty()) {
                countInt += Integer.parseInt(countStr);
                System.out.println("Count for " + tab + ": " + countStr);
            }
        }

        if (countInt > 0) {
            logPass("Search results for " + tab + " tab.");
            return true;
        } else {
            logFail("No search results for " + tab + " tab.");
            return false;
        }
    }

    public boolean searchResultsItemsDisplayed() {
        String[] expectedItems = {
                "People", "LE Incidents", "Locations", "Phones", "Vehicles",
                 "Firearms"
        };
        //"LPR Reads","Properties", "Shadow Dragon ,"BYOD" These items were removed for now as per the new design,
        // can be added back when they are added in the application again.
        boolean allDisplayed = true;

        for (String item : expectedItems) {
            List<WebElement> elements = driver.findElements(By.xpath(
                    "//mat-panel-title[contains(@class,'mat-expansion-panel-header-title')]//span[contains(text(),'" + item + "')]"
            ));
            boolean isDisplayed = elements.stream().anyMatch(WebElement::isDisplayed);
            if (isDisplayed) {
                logPass(item + " is displayed in search results.");
            } else {
                logFail(item + " is NOT displayed in search results.");
                allDisplayed = false;
            }
        }
        return allDisplayed;
    }


    public void clickOnSearchResultActionsHalfExpandButton(){
        clickElement(actionsButtonHalfExpanded, "Clicked on Actions button for record expansion");
        sleep(500);
    }


    @FindBy(xpath = "//span[contains(@class,'mdc-button')]/span[contains(text(),'Add to Case')]")
    private WebElement addToCaseButton;

    public void clickOnAddToCaseFromSearchResultsMenu(){
        waitForElementToAppearEle(halfCompReportHeader,45);
        clickElement(addToCaseButton, "Clicked on Add to Case from Search Results Menu");
        sleep(500);
    }

    public void selectCaseFromAddToCaseModal(String caseName){
        WebElement caseNameElement = driver.findElement(By.xpath("//div[@class='case-name' and @title='" + caseName + "']"));
        clickElement(caseNameElement, "Selected Case: " + caseName + " from Add to Case Modal");
        sleep(500);
    }

    public void clickOnSearchResultActionsFullExpandButton(){
        clickElement(actionsButtonFullExpanded, "Clicked on Actions button for record expansion");
    }

    public boolean isComprehensiveReportHeaderDisplayed() {
        waitUntilCircularSpinnerDisappears();
        boolean isHeaderDisplayed = isElementDisplayed(compReportHeader, "Comprehensive Report Header");
        if (isHeaderDisplayed) {
            logPass("Comprehensive Report Header is displayed.");
            return true;
        } else {
            logFail("Comprehensive Report Header is not displayed.");
            return false;
        }
    }

    public boolean areComprehensiveReportSectionsDisplayed() {
        String expectedSections[] = {"Related Entites", "Cases", "Watchlist"};
        boolean allDisplayed = true;
        for (String section : expectedSections) {
            List<WebElement> elements = driver.findElements(By.xpath(
                    "//span[@class='mdc-tab__text-label']"
            ));
            boolean isDisplayed = elements.stream().anyMatch(WebElement::isDisplayed);
            if (isDisplayed) {
                logPass(section + " section is displayed in Comprehensive Report.");
            } else {
                logFail(section + " section is NOT displayed in Comprehensive Report.");
                allDisplayed = false;
            }
        }
        return allDisplayed;
    }

    public boolean verifySearchResults(String value) {
        progressBarSpinner();
        String lowerValue = value.toLowerCase();
        String xpath = "//div[@class='results-layout']//*[contains(translate(text(),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'" + lowerValue + "')]";
        List<WebElement> searchResults = driver.findElements(By.xpath(xpath));
        if (!searchResults.isEmpty()) {
            logPass("Search results table contains : " + value);
            return true;
        } else {
            logFail("No search results table contains : " + value);
            return false;
        }
    }

    @FindBy(xpath = "//button//mat-icon[contains(text(),'pin')]")
    private WebElement pushPinIcon;

    public boolean isPinOptionDisplayedInSearchResultActionsMenu() {
        sleep(500);
        boolean isDisplayed = isElementDisplayed(pushPinIcon, "Push Pin Icon in Search Result Actions Menu");
        if (isDisplayed) {
            logPass("Pin option is displayed in Search Result Actions Menu");
            return true;
        } else {
            logFail("Pin option is NOT displayed in Search Result Actions Menu");
            return false;
        }
    }

    @FindBy(xpath = "//button[@aria-label='More options']")
    private WebElement moreOptionsButtonEllipses;

    public boolean isEllipsesIconDisplayedInSearchResultActionsMenu(){
        sleep(500);
        boolean isDisplayed = isElementDisplayed(moreOptionsButtonEllipses, "Ellipses Icon in Search Result Actions Menu");
        if (isDisplayed) {
            logPass("Ellipses icon is displayed in Search Result Actions Menu");
            return true;
        } else {
            logFail("Ellipses icon is NOT displayed in Search Result Actions Menu");
            return false;
        }
    }

    public void clickOnOpenPreviewIcon(String section,int recordRowNumber) {
        progressBarSpinner();
        List<WebElement> allActions = driver.findElements(By.xpath("//*[contains(@ng-reflect-config-key,'"+section+"')]//div[contains(@class,'wrap')]//*[contains(@class,'actions')]//button//mat-icon[contains(text(),'open')]"));
        for (int i=0;i<allActions.size();i++) {
            if(i==recordRowNumber-1) {
                clickElement(allActions.get(i), "Clicked on " + section +" : "+recordRowNumber+" in search results.");
                progressBarSpinner();
                break;
            }
        }
    }


    // Click your app's Copy button and read the system clipboard
    public void clickCopyAndPaste(WebElement copyBtn) throws Exception {
        click(copyBtn);
        click(searchBar);
        searchBar.clear();// allow clipboard write to complete
        Actions ac= new Actions(driver);
        ac.keyDown(Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).perform();
        searchBar.clear();
    }


    public boolean verifyCopyFunction() {
        try {
            click(previewButton);
            sleep(6000);
            // Read copied text from the clipboard
            clickCopyAndPaste(copyButtonLexId);
            sleep(2000);
            String pastedTextLexId = searchBar.getAttribute("ng-reflect-model").trim();
            sleep(2000);
            clickCopyAndPaste(copyButtonNameVariation);
            sleep(2000);
            String pastedTextNameVariation = searchBar.getAttribute("ng-reflect-model").trim();
            // Compare clipboard text with saved file text
            System.out.println("Pasted LexID: " + pastedTextLexId);
            System.out.println("Pasted name: " + pastedTextNameVariation);
            boolean lexIdMatches = pastedTextLexId.contains(lexIdValue.getText().trim());
            boolean nameVariationMatches = pastedTextNameVariation.contains(nameVariationValue.getText().trim());
            if (lexIdMatches && nameVariationMatches) {
                logger.passTestCase("Copy buttons work successfully."+ ", Copied LexID: " + pastedTextLexId +
                        ". Expected Name Variation: " + nameVariationValue.getText().trim() +
                        ", Copied Name Variation: " + pastedTextNameVariation);
                return true;
            } else {
                logger.failTestCase("Copy button did not copy the expected text. Expected LexID: " + lexIdValue.getText().trim() +
                    ", Copied LexID: " + pastedTextLexId +
                    ". Expected Name Variation: " + nameVariationValue.getText().trim() +
                    ", Copied Name Variation: " + pastedTextNameVariation);
                return false;
            }
        } catch (Exception e) {
            logger.failTestCase("Error during copy verification: " + e.getMessage());
            return false;
        }

    }

    public boolean verifyTabsInPreviewPage() {
        click(previewButton);
        sleep(6000);
        scrollToElement(tabsInPreviewPage.get(1));
        String[] expectedTabs = {"Related Entites", "Cases", "Watchlist"};
        boolean allTabsPresent = true;

        for(WebElement tab : tabsInPreviewPage) {
            System.out.println("Tab found: " + tab.getText().trim());
        }

        for (String expectedTab : expectedTabs) {
            boolean tabFound = tabsInPreviewPage.stream()
                    .anyMatch(tab -> tab.getText().trim().equalsIgnoreCase(expectedTab));
            if (tabFound) {
                logger.passTestCase("Tab '" + expectedTab + "' is displayed in the preview page.");
            } else {
                logger.failTestCase("Tab '" + expectedTab + "' is NOT displayed in the preview page.");
                allTabsPresent = false;
            }
        }
        return allTabsPresent;
    }

    public boolean verifyRelatedEntitiesTabInPreviewPage() {
        sleep(4000);
        List<WebElement> relatedEntities = driver.findElements(By.xpath("(//mat-expansion-panel)"));
        System.out.println("Number of Related Entity Sections: " + relatedEntities.size());

        boolean allMatched = true;
        for (int i = 1; i <= relatedEntities.size(); i++) {
            List<WebElement> sections = relatedEntitiesSectionsCountAndName(i);
            System.out.println("Number of sections in Related Entity " + i + ": " + sections.size());
            boolean countMatched = false;
            boolean sectionDisplayed = false;
            for (int j = 0; j < sections.size(); j++) {
                String sectionText = sections.get(j).getText().trim();
                if (!sectionText.isEmpty() && j == 0 && sectionText.equalsIgnoreCase(String.valueOf(records(i).size() - 1))) {
                    logger.passTestCase("Count is displayed and Records are also matched with the count " + sectionText);
                    System.out.println("Section " + sectionText + " with count: " + sectionText);
                    countMatched = true;
                } else if (!sectionText.isEmpty() && j == 1) {
                    logger.passTestCase("Sections are displayed : " + sectionText);
                    System.out.println("Sections are displayed : " + sectionText);
                    sectionDisplayed = true;
                }
            }
            if (!countMatched) {
                logger.failTestCase("Count is not displayed or does not match records for Related Entity " + i);
                System.out.println("Count is not displayed or does not match records for Related Entity " + i);
                allMatched = false;
            }
            if (!sectionDisplayed) {
                logger.failTestCase("Section name is not displayed for Related Entity " + i);
                System.out.println("Section name is not displayed for Related Entity " + i);
                allMatched = false;
            }
        }
        return allMatched;
    }

    public boolean verifyImageDisplay() {
        click(previewButton);
        sleep(6000);
        scrollToDown();
        scrollToElement(tabsInPreviewPage.get(1));
        boolean flag = false;
        if (isElementDisplayed(profileImage, "Profile Image")) {
            // Check if the image is on the left side
            try {
                Point imageLocation = profileImage.getLocation();
                int x = imageLocation.getX();
                if (x < 50) { // 50px margin from the left edge
                    logger.passTestCase("Image is displayed and is on the left side of the page");
                } else {
                    logger.failTestCase("Image is displayed but is not on the left side of the page (x=" + x + ")");
                }
            } catch (Exception e) {
                logger.failTestCase("Could not determine image position: " + e.getMessage());
            }
            flag = true;
        }
        if (isElementDisplayed(imageDate, "Image Date")) {
            flag = true;
            logger.passTestCase("Date is present in the image");
        }
        if (isElementDisplayed(imageThumbnail, "Image Thumbnail")) {
            flag = true;
            logger.passTestCase("Thumbnail is present under the image");
        }
        if(!flag) {
            logger.failTestCase("Image or its details are not displayed");
        }
        return flag;
    }


    public boolean verifyLEIncidentPreviewOptions() {
        clickOnOpenPreviewIcon("incidents",1);
        sleep(6000);
        boolean flag = false;

        // 1. Validate element order
        if (isElementDisplayed(folderIconInPreviewPage, "Folder Icon in Preview Page") &&
            isElementDisplayed(addToCaseLabelInPreviewPage, "Add to Case label in Preview Page") &&
            isElementDisplayed(pinIconInPreviewPage, "Pin Icon in Preview Page") &&
            isElementDisplayed(pinLabelInPreviewPage, "Pin label in Preview Page") &&
            isElementDisplayed(elipesIconInPreviewPage, "Elipes Icon in Preview Page")) {
            try {
                int folderLocation = folderIconInPreviewPage.getLocation().getX();
                int addToCaseLocation = addToCaseLabelInPreviewPage.getLocation().getX();
                int pinLocation = pinIconInPreviewPage.getLocation().getX();
                int pinLabelLocation = pinLabelInPreviewPage.getLocation().getX();
                int elipesLocation = elipesIconInPreviewPage.getLocation().getX();
                if (folderLocation < addToCaseLocation && pinLocation < pinLabelLocation && pinLabelLocation < elipesLocation) {
                    logger.passTestCase("Folder icon is to the left of 'Add to Case', pin icon is to the left of Pin label, and Elipse icon is to the right of the Pin label.");
                } else {
                    logger.failTestCase("Element order is incorrect: folderX=" + folderLocation + ", addToCaseX=" + addToCaseLocation + ", pinX=" + pinLocation);
                }
            } catch (Exception e) {
                logger.failTestCase("Could not determine element positions: " + e.getMessage());
            }
            flag = true;
        }

        // 2. Validate record header
        if (isElementDisplayed(recordHeader, "Record Header")) {
            logger.passTestCase("Record Header"+recordHeader.getText()+ "is present in the image");
            flag = true;
        }

        // 3. Validate copy button
        if (isElementDisplayed(copyButton, "Copy Button in Preview Page")) {
            logger.passTestCase("Copy button is present in the preview page");
            flag = true;
        }

        // If none of the above, log failure
        if (!flag) {
            logger.failTestCase("All the expected elements in the LE Incident preview are not displayed.");
        }
        return flag;
    }









}
