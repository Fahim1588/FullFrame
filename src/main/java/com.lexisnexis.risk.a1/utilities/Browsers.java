package com.lexisnexis.risk.a1.utilities;

import com.lexisnexis.risk.a1.base.BasePage;
import com.lexisnexis.risk.a1.pages.Login;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.Platform;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.ie.InternetExplorerOptions;
import org.openqa.selenium.remote.CapabilityType;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.remote.SessionId;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;

public class Browsers {

    Login _Login = null;

    private static final String EdgeOptions = null;

    public static WebDriver driver = null;

    public static WebDriver getDriver(String pBrowser, String pUrl, String CiCd, String SeleniumGrid, String headless)
            throws MalformedURLException, InterruptedException {

        Config cfg = new Config();
        DesiredCapabilities capabilities = null;

        // Smart headless detection: CI/CD = headless, Local = visible
        if (System.getProperty("CiCd") != null) {
            CiCd = System.getProperty("CiCd");
        } else {
            CiCd = "false";
        }

        if (System.getProperty("SeleniumGrid") != null) {
            SeleniumGrid = System.getProperty("SeleniumGrid");
        } else {
            SeleniumGrid = "false";
        }

        // Intelligent headless mode: if running in CI/CD, use headless; otherwise
        // visible
        if (System.getProperty("headless") != null) {
            headless = System.getProperty("headless");
        } else {
            // Auto-detect: CI/CD environment = headless, local = visible browser
            if ("true".equalsIgnoreCase(CiCd)) {
                headless = "true";
                BasePage.logWithTimestamp("🤖 CI/CD Mode: Browser will run in HEADLESS mode");
            } else {
                headless = "false";
                BasePage.logWithTimestamp("🖥️ Local Mode: Browser will be VISIBLE");
            }
        }
        switch (pBrowser.trim().toLowerCase()) {
            case "firefox":
                if (cfg.getProperty("SeleniumGrid").contains("true") && cfg.getProperty("headless").contains("true")) {
                    WebDriverManager.firefoxdriver().setup();
                    FirefoxOptions optionsFF = new FirefoxOptions();
                    optionsFF.addArguments("start-maximized");
                    optionsFF.addArguments("--window-size=1325x744");
                    optionsFF.addArguments("--disable-gpu");
                    optionsFF.addArguments("--disable-extensions");
                    optionsFF.addArguments("--disable-notifications");
                    optionsFF.addArguments("--enable-automation");
                    optionsFF.addArguments("--disable-save-password-bubble");
                    optionsFF.addArguments("test-type");
                    optionsFF.addArguments("test-type=browser");
                    optionsFF.addArguments("disable-infobars");
                    optionsFF.addArguments("--verbose");
                    optionsFF.addArguments("--whitelisted-ips=''");
                    optionsFF.addArguments("--headless");
                    optionsFF.addArguments("--disable-gpu");
                    optionsFF.setPlatformName("ANY");
                    optionsFF.setCapability("marionette", true);

                    BasePage.logWithTimestamp(
                            "Grid IP 172.25.235.88  Dec 17 + Scripts are running on Selenium Grid version 4.1.0");

                    driver = new RemoteWebDriver(new URL("http://172.25.235.88:4444"), optionsFF);
                    TimeUnit.SECONDS.sleep(4);
                } else {

                }

                break;

            case "edge":
                String edgeDownloadPath = "C:\\Downloads";
                EdgeOptions optionsEdge = new EdgeOptions();
                HashMap<String, Object> edgePrefs = new HashMap<>();
                edgePrefs.put("download.prompt_for_download", false);
                edgePrefs.put("download.default_directory", edgeDownloadPath);
                optionsEdge.setExperimentalOption("prefs", edgePrefs);

                optionsEdge.addArguments("enable-automation");
                optionsEdge.addArguments("--no-sandbox");
                optionsEdge.addArguments("--disable-dev-shm-usage");
                optionsEdge.addArguments("--disable-browser-side-navigation");
                optionsEdge.addArguments("--test-type");
                optionsEdge.addArguments("--disable-extensions");
                optionsEdge.addArguments("disable-infobars");
                optionsEdge.addArguments("start-maximized");
                optionsEdge.setExperimentalOption("useAutomationExtension", false);

                // Headless support
                if ("true".equalsIgnoreCase(headless)) {
                    optionsEdge.addArguments("--headless=new");
                    optionsEdge.addArguments("--disable-gpu");
                    optionsEdge.addArguments("--window-size=1325,744");
                }

                System.setProperty("webdriver.edge.driver",
                        "C:\\Users\\kirtah01\\.cache\\selenium\\msedgedriver\\win64\\144.0.3719.104\\msedgedriver.exe");
                driver = new EdgeDriver(optionsEdge);
                TimeUnit.SECONDS.sleep(4);
                break;

            case "chrome":
                String path = "C:\\Downloads";
                ChromeOptions optionsChrome = new ChromeOptions();
                HashMap<String, Object> chromePrefs = new HashMap<String, Object>();
                chromePrefs.put("download.prompt_for_download", "false");
                chromePrefs.put("download.default_directory", path);

                optionsChrome.addArguments("enable-automation");
                // optionsChrome.addArguments("-incognito");
                optionsChrome.addArguments("--no-sandbox");
                optionsChrome.addArguments("--disable-dev-shm-usage");
                optionsChrome.addArguments("--disable-browser-side-navigation");
                optionsChrome.setExperimentalOption("prefs", chromePrefs);
                optionsChrome.addArguments("--test-type");
                optionsChrome.addArguments("--disable-extensions");
                optionsChrome.addArguments("disable-infobars");
                optionsChrome.addArguments("start-maximized");
                optionsChrome.setExperimentalOption("useAutomationExtension", false);
                optionsChrome.addArguments("--enable-experimental-web-platform-features");

                // Apply headless mode for local execution if needed
                if ("true".equalsIgnoreCase(headless) && "false".equalsIgnoreCase(CiCd)) {
                    optionsChrome.addArguments("--headless=new");
                    optionsChrome.addArguments("--disable-gpu");
                    optionsChrome.addArguments("--window-size=1920,1080");
                    BasePage.logWithTimestamp("Local execution with headless mode enabled");
                }

                Platform current = Platform.getCurrent();
                if (current.is(Platform.LINUX)) {
                    if (CiCd.equalsIgnoreCase("true") && headless.contentEquals("true")) {
                        WebDriverManager.chromedriver().browserInDocker().enableVnc().enableRecording();

                        System.out.println(
                                "\033[33m ****************** Scripts are running on CI/CD Pipeline ************************\u001B[0m");

                        try {
                            TimeUnit.SECONDS.sleep(4);
                            String seleniumUrl = System.getProperty("selenium.hub.url", "http://localhost:4444/");
                            if (!seleniumUrl.endsWith("/")) {
                                seleniumUrl += "/";
                            }
                            driver = new RemoteWebDriver(new URL(seleniumUrl), optionsChrome);
                            System.out.println("Running on  ==========.>>>>>>>" + new URL(seleniumUrl));
                            TimeUnit.SECONDS.sleep(4);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }

                        TimeUnit.SECONDS.sleep(4);
                        System.out.println("Waited ------------");
                    }
                } else if (current.is(Platform.WINDOWS)) {
                    if (SeleniumGrid.equalsIgnoreCase("true") && headless.contentEquals("true")) {
                        String[] hubUrls = { "http://10.248.226.62:4446/", "http://172.25.230.90:4444/",
                                "http://172.24.160.1:4444", "http://172.25.230.127:4444" };

                        WebDriverManager.chromedriver().browserInDocker().enableVnc().enableRecording();

                        boolean sessionFound = false;

                        for (String hubUrl : hubUrls) {
                            try {
                                driver = new RemoteWebDriver(new URL(hubUrl), optionsChrome);
                                SessionId sessionId = ((RemoteWebDriver) driver).getSessionId();
                                if (sessionId != null) {
                                    sessionFound = true;
                                    System.out.println("\033[33m******************Grid IP " + hubUrl
                                            + " April 11th 2023 **************+ Scripts are running on Selenium Grid version 4.1.0, session ID: "
                                            + sessionId + "\u001B[0m");
                                    break;
                                }
                            } catch (WebDriverException e) {
                                System.out.println("\033[33m******************Unable to connect to " + hubUrl
                                        + ", retrying with next hub...\u001B[0m");
                            }
                        }

                        if (!sessionFound) {
                            System.out.println(
                                    "\033[33m******************No available sessions found on any hub, exiting...\u001B[0m");
                        }

                        WebDriverManager.chromedriver().create();

                        driver = new ChromeDriver(optionsChrome);
                        TimeUnit.SECONDS.sleep(4);

                    } else {
                        WebDriverManager.chromedriver().setup();
                        driver = new ChromeDriver(optionsChrome);
                        TimeUnit.SECONDS.sleep(4);
                    }
                }
                break;
        }

        // Don't load URL here - let the caller handle it so they can capture
        // screenshots on failure
        // Just return the driver instance
        return driver;
    }

}