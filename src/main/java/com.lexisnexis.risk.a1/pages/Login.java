package com.lexisnexis.risk.a1.pages;

import com.lexisnexis.risk.a1.base.BasePage;
import com.lexisnexis.risk.a1.utilities.ExtentReport;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import javax.xml.stream.XMLInputFactory;
import javax.xml.stream.XMLStreamConstants;
import javax.xml.stream.XMLStreamReader;
import java.io.StringReader;
import java.text.ParseException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

public class Login extends BasePage {

    public Login(WebDriver pDriver, ExtentReport plogger) {

        driver = pDriver;
        logger = plogger;

        PageFactory.initElements(driver, this);
        _generic = new GenericMethods(pDriver, plogger);
    }

    @FindBy(xpath = "//input[@formcontrolname='uname']")
    private WebElement userId;

    @FindBy(xpath = "//input[@id='loginid']")
    private WebElement apploginId;

    @FindBy(xpath = "//input[@id='userid']")
    private WebElement appUserId;

    @FindBy(xpath = "//input[@id='companyid']")
    private WebElement CompanyId;

    @FindBy(xpath = "//nb-card-header[contains(text(),'SSO Response')]")
    private WebElement headerverification;

    @FindBy(xpath = "//input[@id='inputEmailAddress']")
    private WebElement msiEmailid;

    @FindBy(xpath = "//input[@id='password']")
    private WebElement msiPwd;

    @FindBy(xpath = "//input[@formcontrolname='password']")
    private WebElement password;

    @FindBy(xpath = "//span[contains(text(),'Sign In')]")
    private WebElement btnLogin;

    @FindBy(xpath = "//span[@id='signOnButtonSpan']")
    private WebElement signOn;

    @FindBy(xpath = "//a[@title='Next']")
    private WebElement MSINext;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement btnIAccept;

    @FindBy(xpath = "//nb-card-header[contains(text(),'SSO Response')]")
    private List<WebElement> SSOresponcePopup;

    @FindBy(xpath = "//span[contains(text(),'Dashboard')]")
    private WebElement dashboard;

    @FindBy(xpath = "(//div[contains(@class, 'mat-mdc-select-arrow')])[2]")
    private WebElement dppaSelector;

    @FindBy(xpath = "//div[@class='select-dppa-options']")
    private WebElement dppaOption;

    @FindBy(xpath = "//*[text()='Terms and Conditions']")
    private WebElement termsAndConditions;

    @FindBy(xpath = "//mat-label[contains(text(), 'Select a Permissible Use')]")
    private WebElement permissibleUse;

    @FindBy(xpath = "//header")
    private WebElement avccHeader;

    @FindBy(xpath = "(//div[contains(@class,'mat-select-arrow')])[1]")
    private WebElement selectArrow;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement getLink;

    @FindBy(xpath = "//nb-card-footer//button[@class='btn btn-sm btn-success']")
    private WebElement openApp1;

    @FindBy(xpath = "//div[@id='announcement']//em[@class='fa fa-times']")
    private WebElement msialertbox;

    @FindBy(xpath = "//app-user-type-modal//h2[contains(text(),'Select User Type')]")
    private List<WebElement> userTypeModal;

    @FindBy(xpath = "//mat-select[@formcontrolname='UserType']")
    private WebElement userTypeDD;

    @FindBy(xpath = "//mat-option/span[contains(text(),'Analyst')]")
    private WebElement userTypeAnalyst;

    @FindBy(xpath = "//span/span[contains(text(), 'Dashboard')]")
    private WebElement dashboardbutton;

    @FindBy(xpath = "//app-dashboard")
    private WebElement dashboardPage;

    @FindBy(xpath = "//h4[contains(text(),'Map Data Changed!')]")
    private WebElement dataGovernancePopup;

    @FindBy(xpath = "//span[contains(text(),'Refresh Data Grid')]")
    private WebElement refreshDGbutton;

    @FindBy(xpath = "//label[contains(text(),'Refresh Data Grid data automatically')]")
    private WebElement refreshDGcheckbox;

    @FindBy(xpath = "//span[text()=' Save ']")
    private WebElement saveButton;

    @FindBy(xpath = "(//div[@class='ng-scroll-content'])[1]")
    private WebElement landingContentTest;

    @FindBy(xpath = "//img[@alt='LexisNexis Logo']")
    private WebElement lexisNexisUpperLeftLogo;

    /****************************************************************
     * LOCATORS END
     * *******************************************************************
     */

    public void refreshDGpopup(){
        sleep(200);
        if (isElementDisplayedINFO(dataGovernancePopup, "Data Grid popup")) {
            clickElement(refreshDGcheckbox, "Clicked 'Automatically Refresh DG' checkbox");
            clickElement(refreshDGbutton, "Clicked 'Refresh DG' button");
            waitForSpinnerToDisappear();
        } else {
            logInfo("Refresh DG popup is not showing");
        }
    }

    public void navigateTo() {
        refreshDGpopup();
        waitForElementToAppearEle(dashboardbutton, 120);
        clickElement(dashboard, "Dashboard button clicked");
        waitForElementToAppearEle(dashboardPage, 120);
        logInfo("User navigated to the Dashboard page");
        waitForSpinnerToDisappear();
        sleep(500);
    }


    public void login(String userName, String pwd) throws InterruptedException {
        waitForElementToAppearEle(userId, 30);
        waitForElementToAppearEle(password, 30);
        enterText(userId, userName);
        enterText(password, pwd);
        click(btnLogin);

        TimeUnit.SECONDS.sleep(6);
        waitForElementToAppearEle(dppaSelector, 30);

        selectDPPA();
        click(btnIAccept);
        notice();
        selectUser();
        waitForElementToAppearEle(dashboard, 60);

        if(dashboard.isDisplayed()) {
            logWithTimestamp("Dashboard is displayed");
        } else {
            logWithTimestamp("Dashboard is not displayed");
        }

        TimeUnit.SECONDS.sleep(3);

    }


    public void selectEnvironment(String selecyEnv) {
        sleep(200);
        Select Envir = new Select(driver.findElement(By.xpath("//select[@id='env']")));
        Envir.selectByVisibleText(selecyEnv);
        logWithTimestamp("Selected Environment: " + selecyEnv);
    }

    public void selectDPPA() throws InterruptedException {
        sleep(1000);

        String dppaOption = "(//div[contains(@class, 'mat-mdc-select-arrow')])[2]";

        driver.findElement(By.xpath(dppaOption)).click();

        TimeUnit.SECONDS.sleep(3);
        String value = "None";
        selectDPPA(value).click();
        logWithTimestamp("Selected DPPA: " + value);

    }

    public void verifyheader() throws InterruptedException {
        waitForElementToAppearEle(openApp1, 15);

        boolean isPresent = !driver.findElements(By.xpath("//nb-card-header[contains(text(),'SSO Response')]")).isEmpty();
        if (!isPresent) {
            click(getLink);
            TimeUnit.SECONDS.sleep(1);

            boolean isPresent1 = !driver.findElements(By.xpath("//nb-card-header[contains(text(),'SSO Response')]")).isEmpty();
            if (!isPresent1)

                logWithTimestamp("SSO link is displayed on second click ");
            else
                logWithTimestamp("SSO link is not  displayed on second click ");
        } else {
            logWithTimestamp("SSO link is displayed ");
        }
    }

    public void waitForElementToAppearCustomEle(By locator, int timeout) {
        for (int i = 0; i < timeout; i++) {
            try {
                driver.findElement(locator).isDisplayed();
                break;
            } catch (Exception e) {
                sleep(1000);
            }
        }
    }

    public boolean getTabSize() {
        ArrayList<String> tabs = new ArrayList<String>(driver.getWindowHandles());
        if (tabs.size() > 1) {
            logWithTimestamp("tabs open: " +tabs.size());
            return true;
        } else {
            logWithTimestamp("tabs open: " +tabs.size());
            return false;
        }
    }
    public void directlogin(String appid, String appuserid, String Compid, String env) throws InterruptedException {

        setCredentialsSSO(appid, appuserid, Compid, env);
        ifPopupDisplayedClickOpenApp();

        ArrayList<String> tabs = new ArrayList<String>(driver.getWindowHandles());
        logWithTimestamp("No. of tabs: " + tabs.size());

        if (getTabSize()) {
            openAVCC();

        } else {
            logWithTimestamp("No new tab opened 1");
            String pageTitle = driver.getTitle();
            logWithTimestamp("Page title is: " + pageTitle);

            if (pageTitle.contains("Tools") && (!getTabSize())) {
                logWithTimestamp("SSO tab/window open and tab count is 1");
                _generic.pageRefreshNoWait();
                sleep(500);
                setCredentialsSSO(appid, appuserid, Compid, env);

                ifPopupDisplayedClickOpenApp();

                if (getTabSize()) {
                    openAVCC();


                } else if (!getTabSize()) {
                    logWithTimestamp("No new tab opened after 2 waits + refresh ");
                    logWithTimestamp("No. of tabs: " + tabs.size());

                    _generic.pageRefreshNoWait();
                    sleep(500);
                    setCredentialsSSO(appid, appuserid, Compid, env);

                    ifPopupDisplayedClickOpenApp();

                    if (getTabSize()) {
                        openAVCC();
                    } else{
                        logWithTimestamp("No new tab opened after 3 waits + refresh ");
                    }
                }

            } else if (SSOresponcePopup.isEmpty()) {
                logWithTimestamp("SSO Response modal is not displayed ");
                waitForElementToAppearEle(headerverification, 20);
                logWithTimestamp("Waited for SSO Response modal for up to 20 seconds ");
                if (!SSOresponcePopup.isEmpty()) {
                    ifPopupDisplayedClickOpenApp();

                    if (getTabSize()) {
                        openAVCC();
                    }

                } else {
                    logWithTimestamp("SSO Response modal is not displayed ");

                    _generic.pageRefreshNoWait();
                    sleep(500);
                    setCredentialsSSO(appid, appuserid, Compid, env);

                    ifPopupDisplayedClickOpenApp();

                    if (!SSOresponcePopup.isEmpty()) {
                        ifPopupDisplayedClickOpenApp();

                        if (getTabSize()) {
                            openAVCC();
                        }
                    }
                }
//                }
            }
            else if (getTabSize()) {
                openAVCC();
            } else {
                logWithTimestamp("Something went wrong, Tab size<=1, Page title is: " + pageTitle);
            }
        }
    }

    public void openAVCC() throws InterruptedException {
        sleep(700);
        String pagetitle = driver.getTitle();
        logWithTimestamp("Page title is: " + pagetitle);

        driver.switchTo().window(driver.getWindowHandles().toArray()[1].toString());
        String pagetitle1 = driver.getTitle();
        logWithTimestamp("Page title is: " + pagetitle1);

        waitforPagetoLoad();
        waitForElementToAppearEle(termsAndConditions, 90);
        logWithTimestamp("Terms and Conditions page is displayed");

        String url = driver.getCurrentUrl();
        logWithTimestamp("Current url is: " + url);

        if (url.contains("lexisnexisrisk.com")) {
            waitForElementToAppearEle(permissibleUse, 90);
            logWithTimestamp("DPPA DD is displayed");
            sleep(500);
            selectDPPA();
            click(btnIAccept);
            logWithTimestamp("Clicked I Accept button ");
            sleep(300);
            notice();
            selectUser();

            waitForElementToAppearEle(avccHeader, 120);
            logWithTimestamp("AVCC header is displayed ");
            sleep(100);
            TimeUnit.SECONDS.sleep(5);

            getParentWindowName_andCloseSSO();

        } else{
            logWithTimestamp("Something went wrong, Page title is: " + pagetitle);
        }
    }

    public void setCredentialsSSO(String appid, String appuserid, String Compid, String env){
        waitForElementToAppearEle(apploginId, 30);
        selectEnvironment(env);
        enterText(apploginId, appid);
        enterText(appUserId, appuserid);
        enterText(CompanyId, Compid);

        click(getLink);
        logWithTimestamp("Clicked 'Test' green button - SSO tool ");
        sleep(500);
    }


    public void ifPopupDisplayedClickOpenApp()throws InterruptedException{
        if (!SSOresponcePopup.isEmpty()) {
            click(openApp1);
            logWithTimestamp("clicked Open App in SSO tool ");
            TimeUnit.SECONDS.sleep(12);
        } else {
            logWithTimestamp("SSO Response modal is not displayed ");
            waitForElementToAppearEle(headerverification, 20);
            logWithTimestamp("Waited for SSO Response modal for up to 20 seconds ");
            if (!SSOresponcePopup.isEmpty()){
                click(openApp1);
                logWithTimestamp("SSO Response modal displayed, clicked 'Open App' in SSO tool ");
                TimeUnit.SECONDS.sleep(12);
            } else {
                logWithTimestamp("SSO Response modal is not displayed ");
                click(getLink);
                logWithTimestamp("Clicked 'Get Link' button again ");
                sleep(300);
                if (!SSOresponcePopup.isEmpty()) {
                    click(openApp1);
                    logWithTimestamp("clicked Open App in SSO tool ");
                    TimeUnit.SECONDS.sleep(12);
                }
            }
        }
        TimeUnit.SECONDS.sleep(12);
    }

    public void getParentWindowName_andCloseSSO() {
        String parentWindowName = driver.getWindowHandle();
        logWithTimestamp(" Parent Window Name: " + parentWindowName);
        switchTabAndCloseSSO(parentWindowName);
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
                logWithTimestamp("SSO tab/window open");

                driver.close();
                logWithTimestamp("Closed the  '" + pagetitle + "'");
                break;
            } else {
                logWithTimestamp("No SSO tab/window open");
            }
        }
        ArrayList<String> tabs = new ArrayList<String>(driver.getWindowHandles());
        logWithTimestamp("No. of tabs: " + tabs.size());

        driver.switchTo().window(parentWindowName);
        sleep(300);
    }


    public void notice() {
        sleep(1000);
        boolean isPresent = !driver.findElements(By.xpath("//h3[text()='Notice of Data Use Restrictions']")).isEmpty();
        if (isPresent) {
            click(driver.findElement(By.xpath("//button//span[contains(text(),' I accept ')]")));
            logWithTimestamp("Notice of Data Use Restriction page is displayed");
            logWithTimestamp("Clicked I Accept button - Notice of Data Use Restrictions page");
            selectUser();
        } else {
            logWithTimestamp("Notice of Data Use Restriction is not showing ");
        }
    }

    public void selectUser(){
        sleep(200);
        if(!userTypeModal.isEmpty()) {
            click(userTypeDD);
            click(userTypeAnalyst);
            click(saveButton);
            logWithTimestamp("User Type Modal selected: 'Analyst' ");
        } else {
            logWithTimestamp("User Type Modal is not displayed ");
        }
    }


    public void loginApi(String userName, String companyid, String url) throws Exception {

        logWithTimestamp("apiLogin method started - loginApi class");
        apiLogin(userName, companyid, url);

        waitForElementToAppearEle(dppaSelector, 30);

        selectDPPA();
        click(btnIAccept);
        notice();
        selectUser();
        waitForElementToAppearEle(dashboard, 60);

        if(dashboard.isDisplayed()) {
            logWithTimestamp("Dashboard is displayed");
        } else {
            logWithTimestamp("Dashboard is not displayed");
        }

        TimeUnit.SECONDS.sleep(3);

    }


    public void apiLogin(String loginid, String companyid, String url) throws Exception {
        logWithTimestamp("apiLogin method started - Login class");

        driver.get(urlReturned(loginid, companyid, url));

        sleep(200);
        String title = driver.getTitle();
        logWithTimestamp("Page Title: " + title);
        driver.manage().window().maximize();

        if(driver.getTitle().contains("Accurint")){
            logWithTimestamp("User is redirected to AVCC, page title is: "+title);
        }
        else{
            logWithTimestamp("User is not redirected to AVCC, page title is: " +title);
        }
    }


    public static String urlReturned (String loginid, String companyid, String url) throws Exception {
        logWithTimestamp("urlReturned method started - Login class");
        // Define your XML SOAP request
        String xml = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n" +
                "<SOAP-ENV:Envelope xmlns:SOAP-ENV=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:ns1=\""+url+"\" xmlns:xsd=\"http://www.w3.org/2001/XMLSchema\" " +
                "xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xmlns:SOAP-ENC=\"http://schemas.xmlsoap.org/soap/encoding/\" " +
                "SOAP-ENV:encodingStyle=\"http://schemas.xmlsoap.org/soap/encoding/\">\n" +
                "    <SOAP-ENV:Body>\n" +
                "        <ns1:createSession>\n" +
                "            <userid xsi:type=\"xsd:string\"></userid>\n" +
                "            <accurintSessionId xsi:type=\"xsd:string\">sso</accurintSessionId>\n" +
                "            <attributes SOAP-ENC:arrayType=\"ns1:SamlAttribute[7]\" xsi:type=\"ns1:ArrayOfSamlAttribute\">\n" +
                "                <item xsi:type=\"ns1:SamlAttribute\">\n" +
                "                    <key xsi:type=\"xsd:string\">loginid</key>\n" +
                "                    <value xsi:type=\"xsd:string\">"+loginid+"</value>\n" +
                "                </item>\n" +
                "                <item xsi:type=\"ns1:SamlAttribute\">\n" +
                "                    <key xsi:type=\"xsd:string\">companyid</key>\n" +
                "                    <value xsi:type=\"xsd:string\">"+companyid+"</value>\n" +
                "                </item>\n" +
                "            </attributes>\n" +
                "        </ns1:createSession>\n" +
                "    </SOAP-ENV:Body>\n" +
                "</SOAP-ENV:Envelope>";

        // Create a HttpClient
        CloseableHttpClient client = HttpClients.createDefault();
        HttpPost httpPost = new HttpPost(url);

        // Set the XML string as the entity of the HttpPost request
        StringEntity entity = new StringEntity(xml);
        httpPost.setEntity(entity);

        // Execute the request
        HttpResponse response = client.execute(httpPost);

        // Get the response body as a string
        String responseBody = EntityUtils.toString(response.getEntity());
//        logWithTimestamp("responseBody ===========>>>"+ responseBody);

        //  / Create a new XMLInputFactory
        XMLInputFactory factory = XMLInputFactory.newInstance();

        // Create a new XMLStreamReader
        XMLStreamReader reader = factory.createXMLStreamReader(new StringReader(responseBody));

        // Parse the XML response and extract the URL
        String url2= null;
        while(reader.hasNext()) {
            int event = reader.next();
            if(event == XMLStreamConstants.START_ELEMENT && reader.getLocalName().equals("Url")) {
                url2 = reader.getElementText();
                break;
            }

        }

        if(url2 != null) {
            logWithTimestamp("URL:  ========++++++++++++ " + url2);
        } else {
            logWithTimestamp("URL not found in the response");
        }
        return url2;
    }

    @FindBy(xpath = "//div/h3[contains(text(),'Select the version of Accurint')]")
    private WebElement versionSelectionText;

    @FindBy(xpath = "//div[contains(@class,'training-banner')]")
    private WebElement trainingDashboardBanner;

    public void avccVersionTraining() {
        if (versionSelectionText.isDisplayed()) {
            logWithTimestamp("Version Selection is displayed");
            // Select the desired version
            String training = String.format("//span[contains(@class,'button') and contains(text(),'Training')]");
            WebElement versionOption = driver.findElement(By.xpath(training));
            versionOption.click();
            logWithTimestamp("Selected version: " + training);
        } else {
            logWithTimestamp("Version Selection is not displayed");
        }
    }

    public void loginA1(String userName, String pwd) throws InterruptedException {
        waitForElementToAppearEle(userId, 30);
        waitForElementToAppearEle(password, 30);
        enterText(userId, userName);
        enterText(password, pwd);
        click(btnLogin);

        sleep(500);

        TimeUnit.SECONDS.sleep(6);

//        waitForElementToAppearEle(landingContentTest, 60);

        if (lexisNexisUpperLeftLogo.isDisplayed()) {
            logWithTimestamp("LN Logo is displayed");
        } else {
            logWithTimestamp("LN Logo is not displayed");
        }

    }
}
