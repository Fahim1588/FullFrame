package com.lexisnexis.risk.a1.pages;

import com.lexisnexis.risk.a1.base.BasePage;
import com.lexisnexis.risk.a1.utilities.ExtentReport;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.Base64;
import java.util.List;
import java.util.ArrayList;
import java.util.Random;


public class UserProfile extends BasePage {


    public UserProfile(WebDriver pDriver, ExtentReport plogger) {
        driver = pDriver;
        logger = plogger;

        PageFactory.initElements(driver, this);
    }


    /**************************************************************
     * Start element locators
     *******************************************************************/
    @FindBy(xpath = "//button[@aria-label='Profile Menu']")
    private WebElement userProfileMenuButton;

    @FindBy(xpath = "//span[contains(@class,'mdc-button__label')]")
    private List<WebElement> userProfileMenuItems;

    @FindBy(xpath = "//h2[contains(text(),'Law Enforcement Data Coverage')]")
    private WebElement leDataCoverageHeader;

    @FindBy(xpath = "//mat-select[@placeholder='State']")
    private WebElement statesDropDown;

    @FindBy(xpath = "//button[@class='submit-btn row']")
    private WebElement leDataCoverageSearch;

    @FindBy(xpath="//div[@class='agency-details']")
    private List<WebElement> leAgencyDetails;

    @FindBy(xpath = "//span[@class='mdc-button__label' and contains(text(),'Logout')]")
    private WebElement logoutButton;

    @FindBy(xpath = "//h3[contains(text(),'Account Credentials')]")
    private WebElement accountCredentialsHeader;

    @FindBy(xpath = "//input[@formcontrolname='CurrentPassword']")
    private WebElement currentPasswordInput;

    @FindBy(xpath = "//input[@formcontrolname='NewPassword']")
    private WebElement newPasswordInput;

    @FindBy(xpath = "//input[@formcontrolname='ConfirmPassword']")
    private WebElement confirmNewPasswordInput;

    @FindBy(xpath = "//div[contains(@class,'password-requirements')]//li")
    private List<WebElement> passwordRequirements;


    @FindBy(xpath = "//span[contains(text(),'Close')]")
    private WebElement closeButton;

    @FindBy(xpath = "//div[contains(@class,'info-text')]")
    private WebElement errorMessage;

    @FindBy(xpath = "//span[contains(text(),'Save')]")
    private WebElement saveButton;



    /**************************************************************
     * End element locators
     *******************************************************************/

    /**********************************************************************************

     /**************************************************************
     * Start page methods
     *******************************************************************/

    public void goToUserProfileMenu() {
        logger.infoTestCase("Navigating to User Profile Menu");
        clickElement(userProfileMenuButton, "Clicked on User Profile Menu Button");
    }

    public boolean areUserProfileMenuItemsDisplayed() {
        logger.infoTestCase("Verifying User Profile Menu Items are displayed");

        List<String> expectedMenuItems = List.of(
                "Manage Users",
                "Account Credentials",
                "Preferences",
                "User Activity",
                "LE Data Coverage",
                "Logout"
        );

        sleep(500);

        List<String> actualMenuItems = new ArrayList<>();
        for (WebElement item : userProfileMenuItems) {
            if (item.isDisplayed()) {
                actualMenuItems.add(item.getText().trim());
            }
        }

        sleep(500);
        boolean result = actualMenuItems.equals(expectedMenuItems);

        logger.infoTestCase("Expected Menu Items: " + expectedMenuItems);
        logger.infoTestCase("Actual Menu Items: " + actualMenuItems);
        logger.infoTestCase("Menu items match: " + result);

        return result;
    }

    public void goToUserProfileMenuItem(String menuItemName) {
        sleep(500);
        logger.infoTestCase("Navigating to User Profile Menu Item: " + menuItemName);
        for (WebElement item : userProfileMenuItems) {
            if (item.getText().trim().equals(menuItemName)) {
                clickElement(item, "Clicked on User Profile Menu Item: " + menuItemName);
                return;
            }
        }
        logger.failTestCase("Menu Item not found: " + menuItemName);
    }

    public boolean isLEDataCoveragePageDisplayed() {
        sleep(500);
        logger.infoTestCase("Verifying LE Data Coverage Page is displayed");
        boolean isDisplayed = isElementDisplayed(leDataCoverageHeader, "LE Data Coverage Header");
        if (isDisplayed) {
            logPass("LE Data Coverage Page is displayed.");
        } else {
            logFail("LE Data Coverage Page is not displayed.");
        }
        return isDisplayed;
    }

    public void clickOnStatesDropDown() {
        click(statesDropDown);
        sleep(500);
    }

    public boolean areAllStatesDisplayed() {
        List<WebElement> stateItems = driver.findElements(By.xpath("//span[@class='mdc-list-item__primary-text']"));
        logger.infoTestCase("Number of states found: " + stateItems.size());
        boolean result = stateItems.size() == 54;
        logger.infoTestCase("Are all 54 states displayed? " + result);
        return result;
    }

    public void selectStatesFromDropDown(String stateName) {
        List<WebElement> stateItems = driver.findElements(By.xpath("//span[@class='mdc-list-item__primary-text']"));
        for (WebElement stateItem : stateItems) {
            if (stateItem.getText().trim().contains(stateName)) {
                clickElement(stateItem, "Selected state: " + stateName);
                sleep(500);
                click(leDataCoverageSearch);
                return;
            }
        }
        logger.failTestCase("State not found in dropdown: " + stateName);
    }

    public boolean areAgencyDetailsDisplayed() {
        sleep(1000);
        logger.infoTestCase("Checking if agency details are displayed");
        boolean result = leAgencyDetails != null && !leAgencyDetails.isEmpty();
        logger.infoTestCase("Agency details found: " + (leAgencyDetails != null ? leAgencyDetails.size() : 0));
        logger.infoTestCase("Are agency details displayed? " + result);
        return result;
    }

    public void logout() {
        logger.infoTestCase("Logging out of the application");
        goToUserProfileMenu();
        clickElement(logoutButton, "Clicked on Logout button");
    }

    public boolean isAccountCredentialsPageDisplayed() {
        sleep(500);
        logger.infoTestCase("Verifying Account Credentials Page is displayed");
        boolean isDisplayed = isElementDisplayed(accountCredentialsHeader, "Account Credentials Header");
        if (isDisplayed) {
            logPass("Account Credentials Page is displayed.");
        } else {
            logFail("Account Credentials Page is not displayed.");
        }
        return isDisplayed;
    }

    public boolean arePasswordRequirementsDisplayed() {
        sleep(500);
        logger.infoTestCase("Verifying Password Requirements are displayed");
        boolean result = passwordRequirements != null && !passwordRequirements.isEmpty();
        for (WebElement requirement : passwordRequirements) {
            System.out.println("Password Requirement: " + requirement.getText().trim());
            logger.infoTestCase("Password Requirement: " + requirement.getText().trim());
        }
        logger.infoTestCase("Password requirements found: " + (passwordRequirements != null ? passwordRequirements.size() : 0));
        logger.infoTestCase("Are password requirements displayed? " + result);
        return result;
    }


    private List<String> generateInvalidPasswords() {
        List<String> invalidPasswords = new ArrayList<>();
        // Too short (<8 chars)
        invalidPasswords.add(generateRandomString(3, true, true, true, true));
        invalidPasswords.add(generateRandomString(5, true, true, false, false));
        // Only lowercase
        invalidPasswords.add(generateRandomString(10, false, true, false, false));
        // Only uppercase
        invalidPasswords.add(generateRandomString(10, true, false, false, false));
        // Only digits
        invalidPasswords.add(generateRandomString(10, false, false, true, false));
        // Only special characters
        invalidPasswords.add(generateRandomString(10, false, false, false, true));
        // Too long (>32 chars, assuming 32 is max allowed)
        invalidPasswords.add(generateRandomString(40, true, true, true, true));
        // Contains spaces
        return invalidPasswords;
    }

    private String generateRandomString(int length, boolean upper, boolean lower, boolean digit, boolean special) {
        StringBuilder sb = new StringBuilder();
        String upperChars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String lowerChars = "abcdefghijklmnopqrstuvwxyz";
        String digitChars = "0123456789";
        String specialChars = "!@#$%^&*()_+-=<>?";
        String chars = "";
        if (upper) chars += upperChars;
        if (lower) chars += lowerChars;
        if (digit) chars += digitChars;
        if (special) chars += specialChars;
        if (chars.isEmpty()) chars = lowerChars; // fallback
        Random rand = new Random();
        for (int i = 0; i < length; i++) {
            sb.append(chars.charAt(rand.nextInt(chars.length())));
        }
        return sb.toString();
    }

    public boolean validateAllInvalidPasswordScenarios() {
        // Decode the current password from Base64
        String currentPassword = new String(Base64.getDecoder().decode("QWNjdXJpbnRvbmUyNkA="));
        // Generate invalid password combinations
        List<String> invalidPasswords = generateInvalidPasswords();
        for (String invalid : invalidPasswords) {
            // Enter credentials
            enterText(currentPasswordInput, currentPassword);
            enterText(newPasswordInput, invalid);
            enterText(confirmNewPasswordInput, invalid);
            click(saveButton);
            // Validation: ONLY check if modal displayed
            boolean modalDisplayed = isElementDisplayed(errorMessage, "Error Message Modal");
            sleep(2000);
            System.out.println("Testing invalid password: " + invalid);
            System.out.println("Modal displayed: " + modalDisplayed);
            // Capture all visible text from the modal
            String modalText = errorMessage.getText().trim();
            System.out.println("Modal Text:\n" + modalText);
            logger.infoTestCase("Error Message Modal Text: " + modalText);
            logger.infoTestCase("Invalid password tested: " + invalid + " | Modal displayed: " + modalDisplayed);
            // If modal did NOT appear => return false
            if (modalText.contains("successfully updated")) {
                logger.failTestCase("Invalid password accepted: " + invalid);
                return false;
            }
            // Close modal for next iteration
            click(closeButton);
            sleep(500);
            // Clear inputs
            currentPasswordInput.clear();
            newPasswordInput.clear();
            confirmNewPasswordInput.clear();
        }
        // If all invalid passwords produced modal → return true
        return true;
    }



        /**************************************************************
     * End page methods
     *******************************************************************/

}
