package com.lexisnexis.risk.a1.utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.TimeUnit;

import org.apache.commons.codec.binary.Base64;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.AnalysisStrategy;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReport {

    public static ExtentReports extent;
    public static ExtentTest test = null;
    public static String reportFile = null;
    public static Config cfg = null;
    public static String fileName = null;
    public static WebDriver driver;
    public static ExtentSparkReporter htmlReporter;
    public static ExtentTest extentTest;


    public ExtentReport(Config cfg2) {
        cfg = cfg2;

        extent = new ExtentReports();

        // create the output folder for the report file if it's not there already
        reportFile = FileUtil.getFilePathname(cfg.getProperty("extent.report.pathname"));
        // logWithTimestamp("reportFile = " + reportFile);
        FileUtil.makeDirectory(FileUtil.getParentDir(reportFile));
        htmlReporter = new ExtentSparkReporter(cfg.getProperty("extent.report.pathname"));

        //	html = new ExtentHtmlReporter(cfg.getProperty("extent.report.pathname"));
        extent.setSystemInfo("Environment", cfg.getProperty("extent.report.environment"));
        extent.setSystemInfo("User Name", Info.getUsername());
        extent.setSystemInfo("Host Name", Info.getComputerName());
        extent.setSystemInfo("OS", Info.getOsName());
        extent.setSystemInfo("HeadLess", System.getProperty("headless"));
        extent.setSystemInfo("URL", cfg.getProperty("url"));
        if (System.getProperty("browser") != null)
            extent.setSystemInfo("Browser", System.getProperty("browser"));
        else
            extent.setSystemInfo("Browser", cfg.getProperty("browser"));
        extent.setAnalysisStrategy(AnalysisStrategy.CLASS);
        // html.loadXMLConfig("./avent-config.xml");

        extent.attachReporter(htmlReporter);
    }

    public ExtentReport(WebDriver pdriver) {
        driver = pdriver;
    }

    public void close() {

        extent.flush();
    }

    public void createTestCase(String name) {
        try {
            test = extent.createTest(name);

        } catch (Exception e) {

            e.fillInStackTrace();
        }
    }


    public void createTestCase(String name, String description) {
        try {
            test = extent.createTest(name, description);
        } catch (Exception e) {

            e.fillInStackTrace();
        }
    }

    public static String getReportFile() {
        return reportFile;
    }

    public void passTestCase(String details) {
        test.log(Status.PASS, MarkupHelper.createLabel(details, ExtentColor.GREEN));

    }

    public void failTestCase(String details) {
        test.log(Status.FAIL, MarkupHelper.createLabel(details, ExtentColor.RED));
        try {
            try {
                ExtentReport.test.fail("Screenshot -->",
                        MediaEntityBuilder.createScreenCaptureFromBase64String(getBase64Screenshot()).build());
            } catch (InterruptedException e) {
                // TODO Auto-generated catch block
                e.fillInStackTrace();
            }
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.fillInStackTrace();
        }
    }

    public void infoTestCase(String details) {
        test.log(Status.INFO, MarkupHelper.createLabel(details, ExtentColor.GREY));
    }

    public void warningTestCase(String details) {
        test.log(Status.WARNING, MarkupHelper.createLabel(details, ExtentColor.ORANGE));
        try {
            try {
                ExtentReport.test.info("Screenshot -->",
                        MediaEntityBuilder.createScreenCaptureFromBase64String(getBase64Screenshot()).build());
            } catch (InterruptedException e) {
                // TODO Auto-generated catch block
                e.fillInStackTrace();
            }
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.fillInStackTrace();
        }

    }

    public void skipTestCase(String details) {
        test.log(Status.SKIP, MarkupHelper.createLabel(details, ExtentColor.YELLOW));

    }

    public void failTestCase(Throwable throwable) {
        // TODO Auto-generated method stub
        test.log(Status.FAIL, throwable);
    }

    @SuppressWarnings("resource")
    public static String getBase64Screenshot() throws IOException, InterruptedException {

        String encodedBase64 = null;
        FileInputStream fileInputStream = null;
        TimeUnit.SECONDS.sleep(8);
        TakesScreenshot screenshot = (TakesScreenshot) driver;

        File source = screenshot.getScreenshotAs(OutputType.FILE);
        String destination = System.getProperty("user.dir") + "\\target\\screenshots\\" + getcurrentdateandtime()
                + ".png";
        TimeUnit.SECONDS.sleep(1);
        File finalDestination = new File(destination);
        FileUtils.copyFile(source, finalDestination);

        fileInputStream = new FileInputStream(finalDestination);
        byte[] bytes = new byte[(int) finalDestination.length()];
        fileInputStream.read(bytes);
        encodedBase64 = new String(Base64.encodeBase64(bytes));
        TimeUnit.SECONDS.sleep(3);

        return "data:image/png;base64," + encodedBase64;

    }

    public static String getcurrentdateandtime() {
        String str = null;
        try {
            DateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss:SSS");
            Date date = new Date();
            str = dateFormat.format(date);
            str = str.replace(" ", "").replaceAll("/", "").replaceAll(":", "");
        } catch (Exception e) {
            e.fillInStackTrace();
        }
        return str;
    }

    public void info2TestCase(String details) {
        test.log(Status.INFO, MarkupHelper.createLabel(details, ExtentColor.PURPLE));
        try {
            ExtentReport.test.info("Screenshot -->",
                    MediaEntityBuilder.createScreenCaptureFromBase64String(getBase64Screenshot()).build());
        } catch (InterruptedException | IOException e) {
            e.fillInStackTrace();
        }
    }

    /**
     * Log setup steps (like URL loading, login) without screenshot capture
     * Use this for @BeforeClass/@BeforeTest actions that need to be visible in
     * reports. Screenshots will only be captured on failure.
     */
    public void setupStepLog(String stepName, String details) {
        if (test == null && extent != null) {
            test = extent.createTest("Setup and Initialization");
        }

        if (test != null) {
            test.log(Status.INFO, "<b>📋 Setup Step: " + stepName + "</b>");
            test.log(Status.INFO, details);
            // Screenshot removed - only capture on failure
        }
    }

    /**
     * Create or get test instance for logging during setup phases
     */
    public void ensureTestExists(String testName) {
        if (test == null && extent != null) {
            test = extent.createTest(testName);
        }
    }

}
