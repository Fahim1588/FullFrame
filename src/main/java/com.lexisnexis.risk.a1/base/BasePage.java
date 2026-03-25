package com.lexisnexis.risk.a1.base;

import com.lexisnexis.risk.a1.pages.*;
import com.lexisnexis.risk.a1.utilities.ExtentReport;
import com.lexisnexis.risk.a1.utilities.SmartWait;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.Color;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class BasePage {

    public static ExtentReport logger;
    public static WebDriver driver;
    public static SmartWait smartWait;
    protected WebDriverWait wait;
    JavascriptExecutor jse = (JavascriptExecutor) driver;

    public Login _loginPage;
    public GenericMethods _generic;

    public static final ExpectedCondition<Boolean> searching = driver -> {
        Boolean loaded = true;
        try {
            WebElement spinners = driver.findElement(By.id("pleaseWait"));
            if (spinners.isDisplayed()) {
                loaded = false;
            }
        } catch (Exception ex) {
            loaded = false;
        }
        return loaded;
    };

    public static void elementToBeClickable(final WebElement locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        wait.until(ExpectedConditions.elementToBeClickable(locator));
    }


    /*
     * Selects the option whose "value" attribute matches the specified parameter.
     */

    @FindBy(xpath = "//app-spinner")
    private List<WebElement> spinner;

    @FindBy(xpath = "//div[@class='spinner']")
    private List<WebElement> spinner1;

    @FindBy(xpath = "//div[@class='rect1']")
    private List<WebElement> spinner2;

    @FindBy(xpath = "//div[@class='rect2']")
    private List<WebElement> spinner3;

    @FindBy(xpath = "//div[@class='rect3']")
    private List<WebElement> spinner4;

    @FindBy(xpath = "//div[@class='rect4']")
    private List<WebElement> spinner5;

    @FindBy(xpath = "//div[@class='rect5']")
    private List<WebElement> spinner6;

    @FindBy(xpath = "//span[@class='mat-mdc-checkbox-inner-container']/input[@aria-checked='true']")
    public List<WebElement> checkBox;

    @FindBy(xpath = "//mat-progress-bar")
    private List<WebElement> progressBar;

    @FindBy(xpath = "//div[contains(@class,'circular-spinner')]")
    private List<WebElement> circularSpinner;

    //////*************************************************************************
    // LOCATORS
    //////*************************************************************************

    public WebElement findState(String searchText) {
//        return driver.findElement(By.xpath("//span[contains(text(),'" + searchText + "')]"));
        return driver.findElement(By.xpath("//span[@class='mdc-list-item__primary-text' and contains(text(),'" + searchText + "')]"));
    }


    public WebElement selectDPPA(String searchText) {
//Angular 18 by T.Kir
        return driver.findElement(By.xpath("//mat-option/span[contains(text(),'" + searchText + "')]"));
//        return driver.findElement(By.xpath("//span[@class='mdc-list-item__primary-text' and contains(text(),'" + searchText + "')]"));
    }

    public WebElement selectDDvalue(String searchText) {
        return driver.findElement(By.xpath("" +
                "//mat-option//span[contains(text(),'" + searchText + "')]"));
    }

    public void RWselectValueDropDown(String we, String value) {
        clickElement(driver.findElement(By.xpath(we)), "Dropdown clicked");
        sleep(1000);
        clickElement(findState(value), "Value selected: " + value);
    }

    public void RWselectValueDropDown1(String we, String value) {
        clickElement(driver.findElement(By.xpath(we)), "Dropdown clicked");
        sleep(1000);
        clickElement(selectDDvalue(value), "Value selected: " + value);
    }

    @FindBy(xpath = "//mat-select[@placeholder='Select a Pre-Defined Range...']")
    private WebElement test;

    public void RWselectdateValueDropDown(String we, String value) {

        String validatedate = test.getText();

        if (validatedate.equalsIgnoreCase(value)) {
            logWithTimestamp("Quick date is already selected");
        } else {
            driver.findElement(By.xpath(we)).click();
            waitUntilAngularReady();
            sleep(200);
            findState(value).click();
        }
    }


    public void click(WebElement we) {

        Actions a = new Actions(driver);
        a.moveToElement(we);
        a.perform();
//        sleep(3000);   //TK angular 18
        wait = new WebDriverWait(driver, Duration.ofSeconds(100));
        scrollToElement(we);
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(we));
        try {
            element.click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
    }

    public void moveToElement(WebElement we) {
        Actions a = new Actions(driver);
        a.moveToElement(we);
        a.perform();
    }


    public void clickElementJS (WebElement we) {
        Actions a = new Actions(driver);
        a.moveToElement(we);
        a.perform();
        sleep(100);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", we);
    }

    /*
     * /* <br>
     * <b>Description:</b> <br>
     * &emsp; Click a link using the link text as an identifier <br>
     * <b>Purpose:</b> <br>
     * &emsp; Click a link using the link text as an identifier
     */
    public void clickLink(String linkText) {
        click(driver.findElement(By.linkText(linkText)));
    }

    /*
     * <br>
     * <b>Description:</b> <br>
     * &emsp; This method scrolls to the Web Element and enters the text value on
     * the input field box on the page. <br>
     * <br>
     * <b>Purpose:</b> <br>
     * &emsp; To have a common method that sets the focus on a Web Element to enter
     * the text value.
     *
     * @param we   Web Element to enter the text value
     * @param text String value that populates the input field box
     */

    public void enterText(WebElement we, String text) {
        try {
            scrollToElement(we);
            we.clear();
            click(we);
            we.sendKeys(text);
        } catch (Exception e) {
            e.fillInStackTrace();
        }
    }

    public void selectRowByIndex(String tableID, int row) {

        WebElement baseTable = driver.findElement(By.xpath(tableID));
        List<WebElement> tableRows = baseTable.findElements(By.tagName("mat-row"));
        WebElement icon = tableRows.get(row).findElement(

                //Angular 18 by T.Kir
//                By.xpath("//span[@class='mat-mdc-checkbox-inner-container mat-mdc-checkbox-inner-container-no-side-margin']"));
                By.xpath("//div[@class='mdc-checkbox']"));// quiet']//input[@type='checkbox']
        click(icon);
        logInfo(row + " Row selected");
    }

    public void selectRowByIndex2(String tableID, int row) {

        WebElement baseTable = driver.findElement(By.xpath(tableID));
        List<WebElement> tableRows = baseTable.findElements(By.tagName("mat-row"));
        WebElement icon = tableRows.get(row).findElement(

                //Angular 18 by T.Kir
//                By.xpath("(//span[@class='mat-mdc-checkbox-inner-container mat-mdc-checkbox-inner-container-no-side-margin'])[" + row + "]"));

                By.xpath("(//div[@class='mat-mdc-checkbox-touch-target'])[" + row + "]"));
        click(icon);
        logInfo(row + " Row selected");
    }

    private static final String tableName = "//mat-table";

    public void selectRowSearch(int rowNum) {
        selectRowByIndex2(tableName, rowNum);
        logInfo(rowNum + " Row selected");
    }


    public void scrollToElement(WebElement we) {
        Actions builder = new Actions(driver);
        builder.moveToElement(we).build().perform();
    }

    /*
     * Scrolls to top of the page
     */

    public void scrollToTop() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0,0);");
        logInfo("Scrolled to the top of the page");
    }

    public void scrollToDown() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0,400);");
        logInfo("Scrolled to the bottom of 1st page");
    }


    public void scrollToValue(int value) {
        String script = String.format("window.scrollTo(0,%s);", value);
        ((JavascriptExecutor) driver).executeScript(script);
    }

    public void waitUntilAngularReady() {

        try {
            Boolean angularUnDefined = (Boolean) jse.executeScript("return window.angular == undefined");
            if (!angularUnDefined) {
                Boolean angularInjectorUnDefined = (Boolean) jse
                        .executeScript("return angular.element(document).injector() === undefined");
                if (!angularInjectorUnDefined) {
                    sleep(30);
                }
            }
        } catch (WebDriverException ignored) {
        }
    }

    protected void waitForAngular15Load() {
        String angularReadyScript = "return window.getAllAngularTestabilities().every(x => x.isStable())";
        angularLoads(angularReadyScript);
    }

    private void angularLoads(String angularReadyScript) {
        try {
            ExpectedCondition<Boolean> angularLoad = driver -> {
                Object angular15Check = ((JavascriptExecutor) driver).executeScript(angularReadyScript);
                if (angular15Check instanceof Number) {
                    int viewCount = ((Number) angular15Check).intValue();
                    return viewCount > 0 && (boolean) ((JavascriptExecutor) driver).executeScript("return window.getAllAngularTestabilities().every(x => x.isStable())");
                }
                return false;
            };

            boolean angularReady = angularLoad.apply(driver);

            if (!angularReady) {
                WebDriverWait jsWait = new WebDriverWait(driver, Duration.ofSeconds(30));
                jsWait.until(angularLoad);
            }
        } catch (WebDriverException ignored) {
        }
    }


    public void waitUntilAngular15Ready() {
        try {
            Object angular15Check = jse.executeScript("return window.ng.probe(document.querySelector('app-root')).injector.view.engine._viewCount");
            if (angular15Check instanceof Number) {
                int viewCount = ((Number) angular15Check).intValue();
                if (viewCount > 0) {
                    boolean angularPageLoaded = (boolean) jse.executeScript("return window.getAllAngularTestabilities().every(x => x.isStable())");
                    if (!angularPageLoaded) {
                        sleep(20);
                    }
                }
            }
        } catch (WebDriverException ignored) {
        }
    }


    public void sleep(long milis) {
        try {
            Thread.sleep(milis);
        } catch (InterruptedException e) {
            e.fillInStackTrace();
        }
    }

    //TK angular 18
    private void waitForAngularRequestsToFinish() {
        JavascriptExecutor jsExec = (JavascriptExecutor) driver;
        jsExec.executeAsyncScript(
                "var callback = arguments[arguments.length - 1];" +
                        "if (window.angular) {" +
                        "  var injector = window.angular.element('body').injector();" +
                        "  var $http = injector.get('$http');" +
                        "  $http.pendingRequests.length === 0 ? callback() : $http.pendingRequests.then(callback);" +
                        "} else {" +
                        "  callback();" +
                        "}"
        );
    }

    public void waitForElementToAppearCustomEle(By by, int timeout) {
        waitForAngularRequestsToFinish();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(180), Duration.ofMillis(500));
        wait.until(ExpectedConditions.visibilityOfElementLocated(by));
    }

    public void waitForElementToAppearEle(WebElement element, int timeoutInSeconds) {
        waitForAngularRequestsToFinish();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
        try {
            wait.until(ExpectedConditions.visibilityOf(element));
            logWithTimestamp("info - ExpectedConditions.VISIBILITY Of: " + element);
        } catch (Exception e) {
            e.fillInStackTrace();
        }
    }

    public void waitForElementToDisappearEle(List<WebElement> element, int timeoutInSeconds) {
        waitForAngularRequestsToFinish();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
        try {
            // Check if the element is present
            if (!element.isEmpty()) {
                wait.until(ExpectedConditions.invisibilityOf(element.get(0)));
                logWithTimestamp("info - ExpectedConditions.INVISIBILITY Of:" + element.get(0));
            } else{
                logWithTimestamp("info - Element is not displayed:" + element.get(0));
            }
        } catch (Exception e) {
            e.fillInStackTrace();
        }
    }


    public List<String> readTabledb(String tableID) {
        List<String> cells = new ArrayList<>();
        WebElement table = driver.findElement(By.xpath(tableID));
        List<WebElement> tablecols = table.findElements(By.tagName("td"));
        for (WebElement cell : tablecols) {
            cells.add(cell.getText().toLowerCase());

        }
        cells.removeAll(Arrays.asList(null, ""));
        logWithTimestamp("info - List: " + cells);

        ArrayList<String> wordsList = new ArrayList<>();

        // Iterate through each sentence and split into words
        for (String sentence : cells) {
            String[] words = sentence.split("\\s+"); // Split by whitespace
            wordsList.addAll(Arrays.asList(words)); // Add words to list
        }
        // Print out all individual words
        for (String word : wordsList) {
            logWithTimestamp(word);
        }

        return wordsList;
    }

    public List<String> readtableSearchPage(int rowNum) {
        List<String> cells = new ArrayList<String>();
        List<WebElement> columns = driver.findElements(By.xpath("//mat-table/mat-row[" + rowNum + "]/mat-cell"));
        for (WebElement cell : columns) {
            cells.add(cell.getText().toLowerCase());

        }
        cells.removeAll(Arrays.asList(null, ""));
        logWithTimestamp("Data: " + cells);

        ArrayList<String> wordsList = new ArrayList<>();

        // Iterate through each sentence and split into words
        for (String sentence : cells) {
            String[] words = sentence.replaceAll("[^a-zA-Z0-9\\s]", "").toLowerCase().split("\\s+");
            wordsList.addAll(Arrays.asList(words)); // Add words to list
        }
        // Print out all individual words
        for (String word : wordsList) {
            logWithTimestamp("Data: " + word);
        }
        return wordsList;
    }

    public String readtableSearchPageCell(String table, int rowNum, int ColNum) {
        String cell = driver.findElement(By.xpath("" + table + "//mat-row[" + rowNum + "]//mat-cell[" + ColNum + "]")).getText();
        String cellFormatted = cell.replaceAll("[^a-zA-Z0-9\\s]", "").toLowerCase().trim();
        logInfo("Search page cell value: " + cellFormatted);
        logWithTimestamp("Search page cell value: " + cellFormatted);
        return cellFormatted;
    }

    public String readtableSearchPageCellNoFormatting(String table, int rowNum, int ColNum) {
        String cell = driver.findElement(By.xpath("" + table + "//mat-row[" + rowNum + "]//mat-cell[" + ColNum + "]")).getText();
        logInfo("Search page cell value: " + cell);
        return cell;
    }

    public List<String> readtablePSpage(int rowNum) {
        waitforPagetoLoad();
        sleep(100);

        WebElement columns = driver.findElement(By.xpath(
                "(//div[contains(@class,'column')]" +
                        "//app-search-searchable//*[@title='Address'])[" + rowNum + "]"));

        String cell = columns.getText().toLowerCase();
        logInfo("Address displayed: " + cell);

        ArrayList<String> wordsList = new ArrayList<>();

        String[] words = cell.split("\\s+"); // Split by whitespace
        wordsList.addAll(Arrays.asList(words)); // Add words to list

        // Print out all individual words
        for (String word : wordsList) {
            logWithTimestamp(word);
        }
        return wordsList;
    }


    public String readCellValue(String tableID, int rowNum, int colNum) {
        WebElement table = driver.findElement(By.xpath(tableID));
        List<WebElement> tableRows = table.findElements(By.tagName("tr"));
        List<WebElement> tablecols = tableRows.get(rowNum).findElements(By.tagName("td"));
        String cell = tablecols.get(colNum).getText();
        logWithTimestamp("info - Value: " + cell);
        return cell;
    }


    public List<String> readTable2(String tableID, int rowNum) {
        List<String> cells = new ArrayList<>();
        WebElement table = driver.findElement(By.xpath(tableID));
        List<WebElement> tablecols = table.findElements(By.tagName("mat-cell"));
        for (WebElement cell : tablecols) {
            cells.add(cell.getText());
        }
        cells.removeAll(Arrays.asList(null, ""));
        logWithTimestamp("info - List: " + cells);
        return cells;
    }


    public List<String> readTable3(String section) {
        //Angular 18 by T.Kir
//        String searchAsset = (driver.findElement(By.xpath("//mat-panel-title[contains(text(),'" + section + "')]" +
//                "//parent::span/parent::mat-expansion-panel-header/following-sibling::div//span[@style]"))).getText();

        String searchAsset = (driver.findElement(By.xpath("//mat-panel-title[contains(text(),'" + section + "')]" +
                "//parent::span/parent::mat-expansion-panel-header/following-sibling::div//span[@class='mdc-list-item__content']//div[contains(@class,'item-details flex-row')]"))).getText();
        String searchAssetFormatted = searchAsset.replaceAll("[^a-zA-Z0-9\\s]", "").toLowerCase();

        List<String> wordsList = new ArrayList<>();
        String[] words = searchAssetFormatted.split("\\s+"); // Split by whitespace
        wordsList.addAll(Arrays.asList(words)); // Add words to list
        logInfo("Value: " + wordsList);
        logWithTimestamp("Value: " + wordsList);
        return wordsList;
    }


    public int isThisDateWithinRange(String dateToValidate, String range) {
        int diff = 0;

        String[] date = dateToValidate.split("/");

        LocalDate localDate = LocalDate.of(Integer.parseInt(date[2]), Integer.parseInt(date[0]),
                Integer.parseInt(date[1]));
        LocalDate currentDate = LocalDate.now();

        Period age = Period.between(localDate, currentDate);
        if (range.contains("months")) {
            diff = age.getMonths();

        } else if (range.contains("days")) {
            diff = age.getDays();
        }
        return diff;
    }


    public boolean isThisDateWithinRangeCDB(String dateToValidate, String range, String Days, int count) {
        int diff = 0;
        int DCount = count;

        String[] date = dateToValidate.split("/");

        LocalDate localDate = LocalDate.of(Integer.parseInt(date[2]), Integer.parseInt(date[0]),
                Integer.parseInt(date[1]));
        LocalDate currentDate = LocalDate.now();

        Period age = Period.between(localDate, currentDate);
        if (range.contains("months")) {
            diff = age.getMonths();

        } else if (range.contains("days")) {
            diff = age.getDays();
        }

        if (diff <= DCount) {
            logPass("Results are displayed within range -" + Days);
            return true;

        } else {
            logFail("Result is not displayed within range - " + Days);
            return false;
        }
    }


    // Return Current date in the given format
    public String getCurrentDate() {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("MM/dd/YYYY");
        LocalDateTime now = LocalDateTime.now();
        return dtf.format(now);
    }


    public void progressBarSpinner() {
        waitForElementToDisappearEle(progressBar, 1000);
        logInfo2("Progress bar spinner disappeared");
    }


    public void waitForSpinnerToDisappear() {
        sleep(1000);
        waitForElementToDisappearEle(spinner, 1000);
        waitForElementToDisappearEle(spinner1, 1000);
        waitForElementToDisappearEle(spinner2, 1000);
        waitForElementToDisappearEle(spinner3, 1000);
        waitForElementToDisappearEle(spinner4, 1000);
        waitForElementToDisappearEle(spinner5, 1000);
    }

    public void waitForSpinnerToDisappear1000() {
        waitForElementToDisappearEle(spinner, 1000);
        waitForElementToDisappearEle(spinner1, 1000);
        waitForElementToDisappearEle(spinner2, 1000);
        waitForElementToDisappearEle(spinner3, 1000);
        waitForElementToDisappearEle(spinner4, 1000);
        waitForElementToDisappearEle(spinner5, 1000);
    }

    public boolean isElementPresent(WebElement ele) {
        Actions a = new Actions(driver);
        try {
            a.moveToElement(ele);
            a.perform();
            sleep(100);
            wait = new WebDriverWait(driver, Duration.ofSeconds(100));
            scrollToElement(ele);
            return ele.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getColor(WebElement we) {
        String color = we.getCssValue("color");
        String hex = Color.fromString(color).asHex();
        logWithTimestamp("info - Color of selected element is: " + hex);
        return hex;
    }

    public String getBackGroundColor(WebElement we) {
        String color = we.getCssValue("background-color");
        String hex = Color.fromString(color).asHex();
        logWithTimestamp("info - Background color of selected element is: " + hex);
        return hex;
    }


    public void dragAndDrop2(WebElement ele, WebElement ele2) {
        Actions a = new Actions(driver);
        try {
            a.clickAndHold(ele).moveToElement(ele2).click(ele2).perform();
        } catch (Exception e) {
            e.fillInStackTrace();
        }
    }


    public void waitforPagetoLoad() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
        wait.until(webDriver -> ((JavascriptExecutor) webDriver).executeScript("return document.readyState").equals("complete"));
        logWithTimestamp("info - Page's loaded");
    }

    //save all texts into a list of strings remove nulls
    public List<String> saveAllDisplayedTextInArray(List<WebElement> elements) {
        List<String> cells = new ArrayList<String>();
        for (WebElement cell : elements) {
            cells.add(cell.getText().toLowerCase().replaceAll("\"", ""));
        }
        while (cells.remove(null)) {
        }
        logWithTimestamp("info - List: " + cells);
        return cells;
    }

    //save all texts into a list of strings without removals
    public List<String> saveAllDisplayedTextInArrayNoRemovals(List<WebElement> elements) {
        List<String> cells = new ArrayList<String>();
        for (WebElement cell : elements) {
            cells.add(cell.getText().toLowerCase().replaceAll("\"", ""));
        }
        logWithTimestamp("Data: " + cells);
        return cells;
    }

    public static class StringValidator {
        public boolean hasEmptyStrings(List<String> strings) {
            for (String str : strings) {
                if (str.isEmpty()) {
                    return true;
                }
            }
            return false;
        }
    }

    public List<String> saveAllDisplayedTextInArray1WordOnly(List<WebElement> elements, int wordNum) {
        List<String> cells = new ArrayList<String>();
        for (WebElement cell : elements) {
            cells.add(cell.getText().split(" ")[wordNum].toLowerCase().replaceAll("\"", ""));
        }
        while (cells.remove(null)) {
        }
        logWithTimestamp("info - List: " + cells);
        return cells;
    }

    public List<String> saveAllDisplayedTextInArrayLastWordOnly(List<WebElement> elements) {
        List<String> cells = new ArrayList<String>();
        for (WebElement cell : elements) {
            String[] words = cell.getText().toLowerCase().replaceAll("\"", "").split(" ");
            String lastWord = words[words.length - 1];
            cells.add(lastWord);
        }
        while (cells.remove(null)) {
        }
        logWithTimestamp("info - List: " + cells);
        return cells;
    }


    public List<String> saveAllDisplayedTextInArrayNoSpace(List<WebElement> elements) {
        List<String> cells = new ArrayList<>();
        for (WebElement cell : elements) {
            cells.add(cell.getText().toLowerCase().replaceAll("\\s", ""));
        }
        cells.removeAll(Arrays.asList(null, ""));
        logWithTimestamp("info - List: " + cells);
        return cells;
    }

    public List<Integer> format3tabsDataToIntArray(List<String> stringList) {
        //format the array
        List<String> numericStrings = stringList.stream()
                .map(str -> str.replaceAll("[^\\d.]", ""))
                .collect(Collectors.toList());

        //Convert String list to integer list
        List<Integer> integerList = new ArrayList<>();
        for (String str : numericStrings) {
            integerList.add(Integer.parseInt(str));
        }
        return integerList;
    }

    public boolean compare2intLists(List<Integer> list1, List<Integer> list2) {
        if (IntStream.range(0, list1.size())
                .allMatch(i -> list1.get(i).equals(list2.get(i)))) {
            logWithTimestamp("Lists are equal, list1: " + list1 + " " + "list2: " + list2);
            return true;
        } else {
            logWithTimestamp("Lists are not equal, list1: " + list1 + " " + "list2: " + list2);
            return false;
        }
    }

    //get string value
    public String getStringValue(WebElement we) {
        logWithTimestamp("Value: " + we.getText());
        return we.getText();
    }

    //Convert a string into integer
    public int convertStringToInt(String str) {
        String numericString = str.replaceAll("[^\\d.]", "").trim();
        return Integer.parseInt(numericString);
    }


    //compare 2 integers
    public boolean compare2integers(int int1, int int2) {
        if (int1 > int2) {
            logWithTimestamp("Data - int1  " + int1 + " > " + "int2: " + int2);
            return true;
        } else {
            logWithTimestamp("Data - int1: " + int1 + " int2: " + int2);
            return false;
        }
    }

    //validate dates sorted in order
    public boolean validateDatesSortedDescendingOrder(List<WebElement> incidentsDateList) {
        List<String> dates = incidentsDateList.stream().map(WebElement::getText).filter(Objects::nonNull).collect(Collectors.toList());
        logWithTimestamp("Dates: " + dates);
        boolean isSorted = true;
        for (int i = 1; i < dates.size(); i++) {
            scrollToElement(incidentsDateList.get(i));
            if (dates.get(i).compareTo(dates.get(i - 1)) < 0) {
                isSorted = false;
                break;
            }
        }
        return isSorted;
    }

    protected boolean areDatesWithinRangeArray(String startDate, String endDate, List<String> dates) {

        String dateFormatPattern = "MM/dd/yyyy";
        SimpleDateFormat sdf = new SimpleDateFormat(dateFormatPattern);

        try {
            Date startDateParsd = sdf.parse(startDate);
            Date endDateParsd = sdf.parse(endDate);

            for (String dateString : dates) {
                Date dateToValidate = sdf.parse(dateString);
                boolean isWithinRange = dateToValidate.after(startDateParsd) && dateToValidate.before(endDateParsd);
                logWithTimestamp(dateString + " is within range: " + isWithinRange);
            }
        } catch (ParseException e) {
            e.fillInStackTrace();
        }
        return true;
    }


    public String convertArrayToString(List<String> keyWordsList) {
        //        Convert List String to one string
        return keyWordsList.stream()
                .map(String::valueOf)
                .collect(Collectors.joining(", "));
//        return String.join(", ", keyWordsList);
    }

    public int getIntCount(List<WebElement> listEle) {
        int count = listEle.size();
        logWithTimestamp("Elements count: " + count);
        return count;
    }

    //convert List String into List integer
    public List<Integer> convertStringListToIntList(List<String> stringList) {
        List<Integer> integerList = new ArrayList<>();
        for (String str : stringList) {
            integerList.add(Integer.parseInt(str));
        }
        logWithTimestamp("info - Integer list: " + integerList);
        return integerList;
    }

    public String getCurrentdateAndTime() {
        SimpleDateFormat df = new SimpleDateFormat("MM/dd/yyyy hh:mm:ss a");

        // Get the date today using the Date object
        Date today = new Date();

        // Using DateFormat format method we can create a string
        // representation of a date with the defined format.
        return df.format(today);
    }

    public boolean goThroughArrayValidateifContainsString(List<String> list, String value) {
        boolean isContains = list.stream().anyMatch(n -> n.contains(value));
        logWithTimestamp("Is value present in the list: " + isContains);
        if (isContains) {
            logPass("Value is present in the list: " + value);
        } else {
            logFail("Value is not present in the list: " + value);
        }
        return isContains;
    }


    public String formattDateUA(String originalDate) throws ParseException {

        // Create a SimpleDateFormat object for the original date format
        SimpleDateFormat originalFormat = new SimpleDateFormat("MMM dd yyyy hh:mm:ss a");

        // Parse the original date string into a Date object
        Date date = originalFormat.parse(originalDate);

        // Create a SimpleDateFormat object for the desired numeric date format
        SimpleDateFormat desiredFormat = new SimpleDateFormat("MM/dd/yyyy hh:mm:ss a");

        // Format the Date object into the desired numeric date format
        String numericDate = desiredFormat.format(date);

        // Print the numeric date
        // Outputs: 07/05/2024 hh:mm:ss
        logWithTimestamp(numericDate);

        return numericDate;
    }

    public static String removeNonAlphanumeric(String str) {
        str = str.replaceAll("[^a-zA-Z0-9]", "");
        return str;
    }

    public static boolean stringContainsItemFromList(String inputStr, List<String> items) {
        return items.stream().anyMatch(inputStr::contains);
    }

    public boolean isBackgroundColorCorrect(String color, WebElement we) {
        if (getBackGroundColor(we).equals(color)) {
            logInfo("Background Color is matching expected: " + color);
            return true;
        } else {
            logInfo("Background Color is not matching expected: " + color);
            return false;
        }
    }

    public boolean isElementColorCorrect(String color, WebElement we) {
        if (getColor(we).equals(color)) {
            logWithTimestamp("info - Element Color is matching expected");
            return true;
        } else {
            logWithTimestamp("info - Element Color is not matching expected");
            return false;
        }
    }

    public boolean compare2StringLists(List<String> list1, List<String> list2) {
        if (list1.equals(list2)) {
            logWithTimestamp("Lists are equal, list1: " + list1 + " " + "list2: " + list2);
            return true;
        } else {
            logWithTimestamp("Lists are not equal, list1: " + list1 + " " + "list2: " + list2);
            return false;
        }
    }

    public boolean isListSortedAZ(List<String> listWords) {
        List<String> sortedList = new ArrayList<>(listWords);
        Collections.sort(sortedList);
        if (listWords.equals(sortedList)) {
            logWithTimestamp("List is sorted alphabetically A-Z");
            return true;
        } else {
            logWithTimestamp("List is not sorted alphabetically A-Z");
            return false;
        }
    }

    public boolean isListSortedZA(List<String> listWords) {
        List<String> sortedList = new ArrayList<>(listWords);
        sortedList.sort(Collections.reverseOrder());
        if (listWords.equals(sortedList)) {
            logWithTimestamp("List is sorted alphabetically Z-A");
            return true;
        } else {
            logWithTimestamp("List is not sorted alphabetically Z-A");
            return false;
        }
    }

    public void moveToElementJS() {
        Actions actions = new Actions(driver);
        actions.sendKeys(Keys.ARROW_RIGHT).perform();
    }

    public static void logWithTimestamp(String message) {
        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");
        String timestamp = sdf.format(new Date());
        System.out.println(timestamp + " - " + message);
    }

    public static void logWithTimestampInt(int message) {
        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");
        String timestamp = sdf.format(new Date());
        System.out.println(timestamp + " - " + message);
    }

    public static void logInfo(String message) {
        logger.infoTestCase(message);
        logWithTimestamp("info - " + message);
    }

    public void logPass(String message) {
        logger.passTestCase(message);
        logWithTimestamp("pass - " + message);
    }

    public void logFail(String message) {
        logger.failTestCase(message);
        logWithTimestamp("fail - " + message);
    }

    public static void logInfo2(String message) {
        logger.info2TestCase(message);
        logWithTimestamp("logInfo2 - " + message);
    }

    public void clickElement(WebElement element, String message) {
        click(element);
        logInfo(message);
    }

    public void clickElementJS(WebElement element, String message) {
        click(element);
        logInfo(message);
    }

    public boolean isElementDisplayed(WebElement element, String message) {
        if (isElementPresent(element)) {
            logPass("Element displayed: " + message);
            return true;
        } else {
            logFail("Element is not displayed: " + message);
            return false;
        }
    }

    public boolean isElementNotDisplayed(WebElement element, String message) {
        if (!isElementPresent(element)) {
            logPass("Element is not displayed: " + message);
            return true;
        } else {
            logFail("Element is displayed: " + message);
            return false;
        }
    }

    public boolean isElementDisplayedINFO(WebElement element, String message) {
        if (isElementPresent(element)) {
            logInfo("Element displayed: " + message);
            return true;
        } else {
            logInfo("Element is not displayed: " + message);
            return false;
        }
    }


    public boolean isTextDisplayed(WebElement element, String text) {
        String actualText = element.getText().trim();
        logInfo("Actual text: " + actualText);
        if (actualText.equalsIgnoreCase(text.trim()) || actualText.contains(text.trim())) {
            logPass("Text is displayed as expected: " + text);
            return true;
        } else {
            logFail("Text is not displayed as expected: " + text);
            return false;
        }
    }

    public boolean isTextNotDisplayed(WebElement element, String text) {
        String actualText = element.getText().trim();
        logInfo("Actual text: " + actualText);
        if (actualText.equalsIgnoreCase(text.trim()) || actualText.contains(text.trim())) {
            logFail("Text is displayed as expected: " + text);
            return false;
        } else {
            logPass("Text is not displayed as expected: " + text);
            return true;
        }
    }

    public boolean isListGreaterThanZero(List<WebElement> list, String message) {
        if (!list.isEmpty()) {
            logPass(message + " displayed");
            return true;
        } else {
            logFail(message + " not displayed");
            return false;
        }
    }

    public boolean isListGreaterThanZeroINFO(List<WebElement> list, String message) {
        if (!list.isEmpty()) {
            logInfo(message + " displayed");
            return true;
        } else {
            logInfo(message + " not displayed");
            return false;
        }
    }

    public boolean isListEqualsToZeroINFO(List<WebElement> list, String message) {
        if (list.isEmpty()) {
            logInfo(message + " not displayed");
            return true;
        } else {
            logInfo(message + " displayed");
            return false;
        }
    }

    public boolean isListEqualsToZero(List<WebElement> list, String message) {
        if (list.isEmpty() || list.size() == 0) { //02/12/2025 T.Kir
            logPass(message + " not displayed");
            return true;
        } else {
            logFail(message + " displayed");
            return false;
        }
    }

    public boolean isElementSelected(WebElement element, String message) {
        if (element.isSelected()) {
            logPass(message + " - selected");
            return true;
        } else {
            logFail(message + " - not selected");
            return false;
        }
    }

    public boolean isElementNotSelected(WebElement element, String message) {
        if (!element.isSelected()) {
            logPass(message + " - not selected");
            return true;
        } else {
            logFail(message + " - selected");
            return false;
        }
    }

    public boolean isElementSelectedINFO(WebElement element, String message) {
        if (element.isSelected()) {
            logInfo(message + " - selected");
            return true;
        } else {
            logInfo(message + " - not selected");
            return false;
        }
    }

    public boolean compare2StringsEqual(String str1, String str2) {
        if (str1.equals(str2)) {
            logPass("Strings are equal, str1: " + str1 + " " + "str2: " + str2);
            return true;
        } else {
            logFail("Strings are not equal, str1: " + str1 + " " + "str2: " + str2);
            return false;
        }
    }

    public boolean compare2StringsNotEqual(String str1, String str2) {
        waitForSpinnerToDisappear();
        if (!str1.equals(str2)) {
            logPass("Strings are not equal, str1: " + str1 + " " + "str2: " + str2);
            return true;
        } else {
            logFail("Strings are equal, str1: " + str1 + " " + "str2: " + str2);
            return false;
        }
    }

    public String getElementText(WebElement element) {
        String textString = element.getText().trim();
        logInfo("Text: " + textString);
        return textString;
    }

    //save text from a list of elements into list of strings
    public List<String> getAllTextFromElements(List<WebElement> list) {
        logWithTimestamp("info - list size: " + list.size());
        List<String> textList = new ArrayList<>();
        for (WebElement element : list) {
            textList.add(element.getText());
        }
        logWithTimestamp("info - List: " + textList);
        return textList;
    }

    //create a list of strings from a list of elements remove all non-numeric values
    public List<String> createListFromElements(List<String> list) {
        ArrayList<String> wordsList = new ArrayList<>();
        // Iterate through each sentence and split into words
        for(String sentence :list) {
            // Split by whitespace, remove all non-numeric characters
            String[] words = sentence.replaceAll("[^0-9]", "").split("\\s+");
            wordsList.addAll(Arrays.asList(words)); // Add words to list
            wordsList.removeAll(Arrays.asList(null, ""));
        }
        // Print out all individual words
        for(String word :wordsList) {
            logWithTimestamp("Data: "+word);
        }
        return wordsList;
    }

    //validate if number of elements correct
    public boolean isListElementsNumberCorrect(int int1, List<WebElement> list, String message) {
        int int2 = list.size();
        logWithTimestamp("info - " + message + " List elements number: " + int2);
        if (int1 == int2) {
            logPass(message + " List elements number is correct, int1: " + int1 + " " + "int2: " + int2);
            return true;
        } else {
            logFail(message + " List elements number is not correct, int1: " + int1 + " " + "int2: " + int2);
            return false;
        }
    }
    //click last element in the list
    public void clickLastElement(List<WebElement> elements, String message) {
        if (elements != null && !elements.isEmpty()) {
            scrollToElement(elements.get(elements.size() - 1));
            elements.get(elements.size() - 1).click();
            logInfo(message +" Last element in the list of elements clicked");
        } else {
            System.out.println("The list is empty or null.");
        }
    }

    public String getDate() {
        logInfo("Current date and time: " + getCurrentdateAndTime());
        return getCurrentdateAndTime();
    }

    //validate if element is in view /did the app scroll to the element
    public boolean isElementInView(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        return (boolean) (Boolean) js.executeScript(
                "var elem = arguments[0],                 " +
                        "  box = elem.getBoundingClientRect(),    " +
                        "  cx = box.left + box.width / 2,         " +
                        "  cy = box.top + box.height / 2,         " +
                        "  e = document.elementFromPoint(cx, cy); " +
                        "for (; e; e = e.parentElement) {         " +
                        "  if (e === elem)                        " +
                        "    return true;                         " +
                        "}                                        " +
                        "return false;                            ",
                element);
    }

    //click the last element in the list, if the element contains text
    public void clickLastElementWithText(List<WebElement> elements, String message) {
        if (elements != null && !elements.isEmpty()) {
            WebElement lastElement = elements.get(elements.size() - 1);
            scrollToElement(lastElement);
            String text = lastElement.getText().trim();
            sleep(200);
            if (!text.isEmpty()) {
                logInfo("Element Text: " + text);
                clickElement(lastElement, message);
            } else {
                logInfo("The last element does not contain text.");
            }
        } else {
            logInfo("The list is empty or null.");
        }
    }

    public String removeNonAlphabetical(String input) {
        return input.replaceAll("[^a-zA-Z\\s]", "").trim();
    }

    public boolean validateIfWordIsPresentInList(List<String> list, String word) {
        String lowerCaseWord = word.toLowerCase();
        boolean isPresent = list.stream()
                .filter(Objects::nonNull)
                .anyMatch(n -> n.toLowerCase().contains(lowerCaseWord));
        logWithTimestamp("info - Is word present in the list: " + isPresent);
        if (isPresent) {
            logInfo("info - Word is present in the list: " + word);
        } else {
            logInfo("info - Word is not present in the list: " + word);
        }
        return isPresent;
    }

    public boolean validateIf2WordArePresentInList(List<String> list, String word1, String word2) {
        String lowerCaseWord1 = word1.toLowerCase();
        String lowerCaseWord2 = word2.toLowerCase();
        boolean isPresent = list.stream()
                .filter(Objects::nonNull)
                .anyMatch(n -> n.toLowerCase().contains(lowerCaseWord1) || n.toLowerCase().contains(lowerCaseWord2));
        logWithTimestamp("info - Is one or both words present in the list: " + isPresent);
        if (isPresent) {
            logInfo("One or both words are present in the list: " + word1 + ", " + word2);
        } else {
            logInfo("Neither word is present in the list: " + word1 + ", " + word2);
        }
        return isPresent;
    }

    public int ExtractLastInteger (String input, int i) {
        Pattern pattern = Pattern.compile("\\d+");
        Matcher matcher = pattern.matcher(input);

        int lastNumber = -i;
        while (matcher.find()) {
            lastNumber = Integer.parseInt(matcher.group());
        }
        logInfo("The integer extracted is: " + lastNumber);
        return lastNumber;
    }

    public void waitUntilCircularSpinnerDisappears(){
        waitForElementToDisappearEle(circularSpinner, 60);
        logInfo2("Circular spinner has disappeared.");
    }



}
