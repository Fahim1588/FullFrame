package com.lexisnexis.risk.a1.test.base;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.lexisnexis.risk.a1.base.BasePage;
import com.lexisnexis.risk.a1.pages.Login;
import com.lexisnexis.risk.a1.utilities.Browsers;
import com.lexisnexis.risk.a1.utilities.Config;
import com.lexisnexis.risk.a1.utilities.DataRetriever;
import com.lexisnexis.risk.a1.utilities.ExtentReport;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.io.*;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.*;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

import static com.lexisnexis.risk.a1.utilities.ExtentReport.cfg;

public class BaseTest {

    protected static WebDriver driver;
    public static final String FLD_ID = "TestCaseName";
    protected static final String PROJECT_NAME = "A1";
    public static int failedSteps = 0;
    private String varURL, varUNAME, varEmail, varMsipassword, varPASSWORD, varLayer, varBROWSER, varENV, varApplicationid, varApplicationUser, varCompid;
    public static ExtentReport logger;


    @AfterClass(alwaysRun = true)
    public void afterClass() {

        try {
            // Flush ExtentReport to save reports to disk
            if (ExtentReport.extent != null) {
                ExtentReport.extent.flush();
                BasePage.logWithTimestamp("✓ ExtentReport flushed successfully");
            }
        } catch (Exception e) {
            BasePage.logWithTimestamp("Error flushing ExtentReport: " + e.getMessage());
        }

        try {
            if (driver != null) {
                RemoteWebDriver remoteDriver = (RemoteWebDriver) driver;
                if (remoteDriver.getSessionId() != null) {
                    driver.quit();
                }
                driver = null;
            }
        } catch (Exception e) {
            BasePage.logWithTimestamp("Error during driver quit: " + e.getMessage());
        }

    }

    @BeforeClass(alwaysRun = true)
    public void beforeClass() throws Exception {
        BasePage.logWithTimestamp("@BeforeClass: Starting test class initialization");

        Config cfg = new Config();

        // Initialize Extent Report early for setup logging
        if (ExtentReport.extent == null) {
            String reportPath = System.getProperty("user.dir") + "/target/reports/"
                    + PROJECT_NAME + "-" + format() + "-Setup-" + cfg.getProperty("browser") + ".html";
            cfg.setProperty("extent.report.pathname", reportPath);
            BasePage.logWithTimestamp("Initializing ExtentReport at: " + reportPath);
            logger = new ExtentReport(cfg);
            logger.ensureTestExists("Test Setup and Initialization");
            BasePage.logWithTimestamp("✓ ExtentReport initialized successfully");
        } else {
            BasePage.logWithTimestamp("ExtentReport already initialized, reusing existing instance");
        }

        try {

            if (System.getProperty("url") != null) {
                varURL = System.getProperty("url");
                BasePage.logWithTimestamp("env_Url is: " + varURL);
            } else {
                varURL = cfg.getProperty("url");
                BasePage.logWithTimestamp("Config_Url is: " + varURL);
            }

            if (System.getProperty("browser") != null)
                varBROWSER = System.getProperty("browser");
            else
                varBROWSER = cfg.getProperty("browser");

            if (System.getProperty("Layer") != null)
                varLayer = System.getProperty("Layer");
            else
                varLayer = cfg.getProperty("Layer");

            if (System.getProperty("userName") != null) {
                varUNAME = System.getProperty("userName");
            } else
                varUNAME = cfg.getProperty("userName");

            if (System.getProperty("password") != null) {
                varPASSWORD = System.getProperty("password");
            } else
                varPASSWORD = cfg.getProperty("password");

            if (System.getProperty("Environment") != null)
                varENV = System.getProperty("Environment");
            else
                varENV = cfg.getProperty("Environment");

            if (System.getProperty("applicationLoginid") != null) {
                varApplicationid = System.getProperty("applicationLoginid");
            } else {
                varApplicationid = cfg.getProperty("applicationLoginid");
            }

            if (System.getProperty("applicationUser") != null) {
                varApplicationUser = System.getProperty("applicationUser");
            } else {
                varApplicationUser = cfg.getProperty("applicationUser");
            }
            if (System.getProperty("Companyid") != null) {
                varCompid = System.getProperty("Companyid");
            } else {
                varCompid = cfg.getProperty("Companyid");
                BasePage.logWithTimestamp("cfg_compReportortanyid is: " + varApplicationUser);
            }

            // Log browser initialization BEFORE driver creation
            if (logger != null) {
                logger.setupStepLog("Browser Initialization",
                        "Initializing " + varBROWSER + " browser for environment: " + varENV + "<br>" +
                                "Headless Mode: " + System.getProperty("headless", "auto-detected") + "<br>" +
                                "CI/CD Mode: " + System.getProperty("CiCd", "false"));
            }

            // Create driver first (without loading URL) - WRAPPED IN TRY-CATCH
            try {
                BasePage.logWithTimestamp("Creating WebDriver instance...");
                driver = Browsers.getDriver(varBROWSER, varURL,
                        System.getProperty("CiCd"), System.getProperty("SeleniumGrid"), System.getProperty("headless"));

                if (driver == null) {
                    throw new RuntimeException("Browsers.getDriver() returned null - WebDriver initialization failed");
                }

                BasePage.logWithTimestamp("✓ WebDriver created successfully");

                // IMPORTANT: Set driver for screenshots immediately after creation
                ExtentReport.driver = driver;
            } catch (Exception driverException) {
                BasePage.logWithTimestamp("❌ Driver creation failed: " + driverException.getMessage());
                driverException.printStackTrace();

                // Log to ExtentReport
                if (logger != null && ExtentReport.test != null) {
                    ExtentReport.test.fail(
                            "WebDriver Initialization Failed: " + driverException.getClass().getSimpleName() + "<br>" +
                                    "Error: " + driverException.getMessage() + "<br>" +
                                    "Browser: " + varBROWSER + "<br>" +
                                    "Selenium Grid: " + System.getProperty("SeleniumGrid", "false") + "<br>" +
                                    "Headless: " + System.getProperty("headless", "auto-detected"));
                }

                throw new RuntimeException("Failed to initialize WebDriver: " + driverException.getMessage(),
                        driverException);
            }

            // Now try to load the URL
            try {
                BasePage.logWithTimestamp("Loading URL: " + varURL);
                driver.get(varURL);
                driver.manage().window().maximize();
                TimeUnit.SECONDS.sleep(3);
                BasePage.logWithTimestamp("URL loaded successfully");
            } catch (Exception urlException) {
                // Capture screenshot if URL loading failed
                BasePage.logWithTimestamp("❌ URL loading failed: " + urlException.getMessage());

                // Capture ONE screenshot with error message
                if (logger != null && ExtentReport.test != null) {
                    try {
                        String screenshot = ExtentReport.getBase64Screenshot();
                        if (screenshot != null) {
                            // Single failure log with screenshot
                            ExtentReport.test.fail("URL Loading Failed: " + urlException.getMessage(),
                                    MediaEntityBuilder
                                            .createScreenCaptureFromBase64String(screenshot).build());
                            BasePage.logWithTimestamp("Screenshot captured and attached to report");
                        }
                    } catch (Exception screenshotEx) {
                        BasePage.logWithTimestamp("Failed to capture screenshot: " + screenshotEx.getMessage());
                    }
                }

                // Close browser after screenshot
                try {
                    BasePage.logWithTimestamp("Closing browser after URL load failure");
                    driver.quit();
                    BasePage.logWithTimestamp("Browser closed successfully");
                } catch (Exception quitEx) {
                    BasePage.logWithTimestamp("Error closing browser: " + quitEx.getMessage());
                }
                driver = null;

                throw urlException; // Re-throw to fail the test
            }

            // Initialize SmartWait with driver
            BasePage.smartWait = new com.lexisnexis.risk.a1.utilities.SmartWait(driver);


            // Log URL navigation WITH screenshot
            if (logger != null) {
                logger.setupStepLog("URL Navigation",
                        "Navigating to application URL: " + varURL + "<br>" +
                                "Browser: " + varBROWSER + "<br>" +
                                "Window maximized: Yes");
            }

            if (varENV.contains("Prod") || varENV.contains("ProdLite") || varENV.contains("DR")
                    || varENV.contains("Stage")) {
                BasePage.logWithTimestamp("Running @beforeClass in - " + varENV + " environment");

                // Log login attempt
                if (logger != null) {
                    logger.setupStepLog("API Login - " + varENV,
                            "Attempting API login for environment: " + varENV + "<br>" +
                                    "Application ID: " + varApplicationid + "<br>" +
                                    "Company ID: " + varCompid);
                }

                Login _loginPage = new Login(driver, logger);
                try {
                    BasePage.logWithTimestamp("Starting API login with URL: " + varURL);
                    _loginPage.loginApi(varApplicationid, varCompid, varURL);

                    // Verify login was successful by checking URL or page state
                    String currentUrl = driver.getCurrentUrl();
                    BasePage.logWithTimestamp("After login, current URL: " + currentUrl);

                    if (currentUrl.contains("login") || currentUrl.contains("auth") || currentUrl.contains("error")) {
                        throw new Exception("Login appeared to fail - still on login/auth page: " + currentUrl);
                    }

                    // Log successful login
                    if (logger != null) {
                        logger.setupStepLog("Login Successful",
                                "API login completed successfully<br>" +
                                        "Current URL: " + currentUrl + "<br>" +
                                        "User is authenticated and ready to execute tests");
                    }
                    BasePage.logWithTimestamp("✅ Login successful, user authenticated");
                } catch (Exception loginException) {
                    BasePage.logWithTimestamp("❌ Login failed: " + loginException.getMessage());
                    BasePage.logWithTimestamp("Current URL: " + driver.getCurrentUrl());
                    BasePage.logWithTimestamp("Page Title: " + driver.getTitle());

                    // Capture screenshot
                    String screenshot = ExtentReport.getBase64Screenshot();
                    if (screenshot != null && !screenshot.isEmpty()) {
                        ExtentReport.test.fail("Login Failed: " + loginException.getMessage(),
                                MediaEntityBuilder.createScreenCaptureFromBase64String(screenshot).build());
                        BasePage.logWithTimestamp("Screenshot captured and attached to report");
                    } else {
                        ExtentReport.test.fail("Login Failed: " + loginException.getMessage());
                    }

                    // Close browser
                    if (driver != null) {
                        try {
                            driver.quit();
                            BasePage.logWithTimestamp("Browser closed successfully");
                        } catch (Exception quitEx) {
                            BasePage.logWithTimestamp("Error closing browser: " + quitEx.getMessage());
                        }
                        driver = null;
                    }

                    throw new RuntimeException("Login failed: " + loginException.getMessage(), loginException);
                }
            } else {
                try {
                    if (driver == null || ((RemoteWebDriver) driver).getSessionId() == null) {
                        boolean isHeadless = Boolean.parseBoolean(System.getProperty("headless", "true"));
                        driver = Browsers.getDriver(varBROWSER, varURL,
                                System.getProperty("CiCd"), System.getProperty("SeleniumGrid"),
                                String.valueOf(isHeadless));
                        int retryCount = 5;
                        while (driver == null && retryCount > 0) {
                            try {
                                driver = Browsers.getDriver(varBROWSER, varURL, System.getProperty("CiCd"),
                                        System.getProperty("SeleniumGrid"), String.valueOf(isHeadless));
                                if (driver == null) {
                                    ChromeOptions options = new ChromeOptions();
                                    if (isHeadless) {
                                        options.addArguments("--headless=new");
                                        options.addArguments("--disable-gpu");
                                        options.addArguments("--window-size=1920,1080");
                                        // if you have above arguments in your chrome options, then remove them
                                    }
                                    driver = new ChromeDriver(options);
                                }
                            } catch (Exception e) {
                                System.err.println("Driver initialization failed. Retrying...");
                                retryCount--;
                            }
                        }
                        if (driver == null) {
                            throw new RuntimeException("Failed to initialize driver after multiple attempts");
                        }
                        BasePage.logWithTimestamp(
                                "Created new WebDriver session: " + ((RemoteWebDriver) driver).getSessionId());

                        // Set driver for screenshots
                        ExtentReport.driver = driver;
                    }

                    // driver.get(varURL);
                    TimeUnit.SECONDS.sleep(3);
                    driver.manage().window().maximize();
                    TimeUnit.SECONDS.sleep(3);
                } catch (InterruptedException e) {
                    e.fillInStackTrace();
                }

                BasePage.logWithTimestamp("Running @beforeClass in - " + varENV + " environment");

                // Log training/QA login attempt WITH screenshot
                if (logger != null) {
                    logger.setupStepLog("Training Login - " + varENV,
                            "Attempting training environment login<br>" +
                                    "Environment: " + varENV + "<br>" +
                                    "Username: " + varUNAME);
                }

                Login _loginPage = new Login(driver, logger);
                try {
                    _loginPage.loginA1(varUNAME, varPASSWORD);

                    // Log successful login WITH screenshot
                    if (logger != null) {
                        logger.setupStepLog("Login Successful",
                                "Training environment login completed<br>" +
                                        "Dashboard should be visible");
                    }
                } catch (Exception loginException) {
                    BasePage.logWithTimestamp("❌ Login failed: " + loginException.getMessage());

                    // Capture screenshot
                    String screenshot = ExtentReport.getBase64Screenshot();
                    if (screenshot != null && !screenshot.isEmpty()) {
                        ExtentReport.test.fail("Login Failed: " + loginException.getMessage(),
                                MediaEntityBuilder.createScreenCaptureFromBase64String(screenshot).build());
                        BasePage.logWithTimestamp("Screenshot captured and attached to report");
                    } else {
                        ExtentReport.test.fail("Login Failed: " + loginException.getMessage());
                    }

                    // Close browser
                    if (driver != null) {
                        try {
                            driver.quit();
                            BasePage.logWithTimestamp("Browser closed successfully");
                        } catch (Exception quitEx) {
                            BasePage.logWithTimestamp("Error closing browser: " + quitEx.getMessage());
                        }
                        driver = null;
                    }

                    throw new RuntimeException("Login failed: " + loginException.getMessage(), loginException);
                }
            }

        } catch (Exception e) {
            // Don't capture screenshot again if already handled in URL load failure
            // Just close browser if it wasn't already closed
            if (driver != null) {
                try {
                    BasePage.logWithTimestamp("Closing browser in outer exception handler");
                    driver.quit();
                    BasePage.logWithTimestamp("Browser closed in outer handler");
                } catch (Exception quitEx) {
                    BasePage.logWithTimestamp("Error closing browser in outer handler: " + quitEx.getMessage());
                }
                driver = null;
            }

            BasePage.logWithTimestamp("❌ Setup failed: " + e.getMessage());
            throw e; // Re-throw to ensure TestNG marks it as configuration failure
        }

        // ExtentReport already initialized earlier in this method - no need to create
        // again
        BasePage.logWithTimestamp("✓ @BeforeClass setup completed successfully");
    }


    @BeforeTest(alwaysRun = true)
    public void beforeTest(ITestContext testContext) {
        Config cfg = new Config();
        String testName = testContext.getName();
        BasePage.logWithTimestamp("@BeforeTest: Initializing test '" + testName + "'");
        if (ExtentReport.extent == null) {
            // Set path to save Extent reports
            String reportPath = System.getProperty("user.dir") + "/target/reports/"
                    + PROJECT_NAME + "-" + format() + "-" + testName + "-" + cfg.getProperty("browser") + ".html";
            cfg.setProperty("extent.report.pathname", reportPath);
            BasePage.logWithTimestamp("Creating ExtentReport at: " + reportPath);
            logger = new ExtentReport(cfg);
            BasePage.logWithTimestamp("✓ ExtentReport created successfully for test: " + testName);
        } else {
            BasePage.logWithTimestamp("ExtentReport already exists, reusing for test: " + testName);

            // Check for re-login conditions
            try {
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
                wait.until(ExpectedConditions.or(
                        ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='signincontainer']")),
                        ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='auth-container']"))));

                if (driver.findElement(By.xpath("//div[@class='signincontainer']")).isDisplayed()) {
                    // Re-login using API login
                    Login _loginPage = new Login(driver, logger);
                    _loginPage.loginApi(varApplicationid, varCompid, varURL);
                    BasePage.logWithTimestamp("Re-logged in using API login due to signincontainer visibility.");

                } else if (driver.findElement(By.xpath("//div[@class='auth-container']")).isDisplayed()) {
                    // Re-login using QA credentials
                    Login _loginPage = new Login(driver, logger);
                    _loginPage.loginA1(varUNAME, varPASSWORD);
                    BasePage.logWithTimestamp("Re-logged in using QA credentials due to auth-container visibility.");
                }
            } catch (Exception e) {
                BasePage.logWithTimestamp("Re-login check failed: " + e.getMessage());
            }
        }
    }

    @AfterTest(alwaysRun = true)
    public void afterTest() {
        BasePage.logWithTimestamp("@AfterTest: Finalizing test execution and flushing reports");
        if (ExtentReport.extent != null && logger != null) {
            try {
                logger.close();
                BasePage.logWithTimestamp("✓ ExtentReport closed successfully in @AfterTest");
            } catch (Exception e) {
                BasePage.logWithTimestamp("✗ Error closing ExtentReport in @AfterTest: " + e.getMessage());
                e.printStackTrace();
            }
        } else {
            BasePage.logWithTimestamp("⚠ WARNING: ExtentReport or logger is null in @AfterTest");
            if (ExtentReport.extent == null) {
                BasePage.logWithTimestamp("  - ExtentReport.extent is null");
            }
            if (logger == null) {
                BasePage.logWithTimestamp("  - logger is null");
            }
        }
    }

    // Used to retrieve data from the database
    public String returnData(String rowData, String table) {
        DataRetriever.readExcel();
        Map<String, String> testFilter = new HashMap<>();
        String query = null;
        testFilter.put(FLD_ID, rowData);
        query = DataRetriever.getQuery(table, testFilter);
        return query;
    }

    @AfterMethod(alwaysRun = true)
    public void cleanTest(ITestResult result) throws InterruptedException {

        if (result.getStatus() == ITestResult.FAILURE) {
            logger.failTestCase("Error: Failed " + this.getClass().getName());
            BasePage.logWithTimestamp("Error: Failed " + this.getClass().getName());
            logger.failTestCase(result.getThrowable());

        } else if (result.getStatus() == ITestResult.SKIP) {
            logger.createTestCase(result.getName());
            logger.skipTestCase(this.getClass().getName());
        }
    }

    public String format() {
        Date nowIs = new Date();
        return format(nowIs);
    }

    public static String format(Date date) {
        SimpleDateFormat sm = new SimpleDateFormat("yyyyMMdd-HHmmss");
        return sm.format(date);
    }

    public void sleep(long milis) {
        try {
            Thread.sleep(milis);
        } catch (InterruptedException e) {
            e.fillInStackTrace();
        }
    }

    /*
     * Scrolls
     */

    public void scrollToTop() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0,0);");
        sleep(300);
        BasePage.logInfo("Scrolled the page up");
    }


    public void scrollToDown() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0,400);");
        sleep(300);
        BasePage.logInfo("Scrolled the page down");

    }

    public void scrollAlltheWayDown() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0,800);");
        sleep(300);
        BasePage.logInfo("Scrolled the page down");
    }


    /*
     * Data downloads
     **/

    public void unzip(String ZipFilePath, String DestFilePath) throws IOException {
        File Destination_Directory = new File(DestFilePath);
        if (!Destination_Directory.exists()) {
            Destination_Directory.mkdir();
        }
        ZipInputStream Zip_Input_Stream = new ZipInputStream(new FileInputStream(ZipFilePath));
        ZipEntry Zip_Entry = Zip_Input_Stream.getNextEntry();

        while (Zip_Entry != null) {
            String File_Path = DestFilePath + File.separator + Zip_Entry.getName();
            if (!Zip_Entry.isDirectory()) {

                extractFile(Zip_Input_Stream, File_Path);
            } else {

                File directory = new File(File_Path);
                directory.mkdirs();
            }
            Zip_Input_Stream.closeEntry();
            Zip_Entry = Zip_Input_Stream.getNextEntry();
        }
        Zip_Input_Stream.close();
    }

    private static final int BUFFER_SIZE = 4096;

    private static void extractFile(ZipInputStream Zip_Input_Stream, String File_Path) throws IOException {
        BufferedOutputStream Buffered_Output_Stream = new BufferedOutputStream(new FileOutputStream(File_Path));
        byte[] Bytes = new byte[BUFFER_SIZE];
        int Read_Byte = 0;
        while ((Read_Byte = Zip_Input_Stream.read(Bytes)) != -1) {
            Buffered_Output_Stream.write(Bytes, 0, Read_Byte);
        }
        Buffered_Output_Stream.close();
    }

    public void file_download_delete() throws IOException {
        //String path = System.getProperty("user.dir")+File.separator+"Downloads";
        String downloadPath = System.getProperty("user.dir") + File.separator + "src" + File.separator + "test" + File.separator + "resources"+
                File.separator + "Downloads";
        File dir = new File(downloadPath);
        File[] files = dir.listFiles();
        BasePage.logWithTimestamp("files ========== >>>>>"+ Arrays.toString(files));
        try {
            assert files != null;
            for (File file : files) {
                String filename = file.getName();
                BasePage.logWithTimestamp("filename ========== >>>>>"+ filename);

                logger.infoTestCase("The file name is:"+filename);
                long fileSizeInBytes = file.length();
                long fileSizeInKB = fileSizeInBytes / 1024;
                long fileSizeInMB = fileSizeInKB / 1024;
                logger.infoTestCase("The file name is:"+fileSizeInMB);
                //Unzip the files
                if (filename.contains(".zip")) {
                    unzip(downloadPath + "/" + filename, downloadPath);
                    logger.infoTestCase("Zip File extracted Successfully");
                    logger.infoTestCase("Zip File deleted Successfully: "+ file.delete());
                }

            }
        } catch (Exception e) {
            e.fillInStackTrace();
        }
        //To delete the files
        files = dir.listFiles();
        assert files != null;
        for (File file : files) {
            String filename = file.getName();
            BasePage.logInfo("The file name: "+ filename);
            BasePage.logInfo("File deleted Successfully: "+ file.delete());
        }
    }

    public void scrollDownMapMenu() {
        JavascriptExecutor je = (JavascriptExecutor) driver;
        WebElement element = driver.findElement(By.xpath("(//span[contains(text(), ' Cancel ')])[2]"));
        je.executeScript("arguments[0].scrollIntoView(true);", element);
        logger.infoTestCase("Scrolled the menu down");
        sleep(5000);

    }

    public void scrollUpMapMenu() {
        JavascriptExecutor je = (JavascriptExecutor) driver;
        WebElement element = driver.findElement(By.xpath("(//span[contains(text(), ' Cancel ')])[1]"));
        je.executeScript("arguments[0].scrollIntoView(true);", element);
        logger.infoTestCase("Scrolled the menu up");
        sleep(5000);

    }

}
