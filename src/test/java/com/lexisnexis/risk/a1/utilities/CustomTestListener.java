package com.lexisnexis.risk.a1.utilities;
import com.lexisnexis.risk.a1.base.BasePage;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.util.ArrayList;
import java.util.List;

public class CustomTestListener implements ITestListener {
    private final List<String> skippedTests = new ArrayList<>();
    private final List<String> passedTests = new ArrayList<>();
    private final List<String> failedTests = new ArrayList<>();

    @Override
    public void onTestSkipped(ITestResult result) {
        skippedTests.add(result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        passedTests.add(result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        failedTests.add(result.getName());
    }

    @Override
    public void onFinish(ITestContext context) {
        if (!passedTests.isEmpty()) {
            BasePage.logWithTimestamp("Passed test cases: ");
            for (String testName : passedTests) {
                BasePage.logWithTimestamp(testName);
            }
        } else {
            BasePage.logWithTimestamp("No Passed Test Cases in this PipeLine");
        }

        if (!failedTests.isEmpty()) {
            BasePage.logWithTimestamp("Failed test cases: ");
            for (String testName : failedTests) {
                BasePage.logWithTimestamp(testName);
            }
        } else {
            BasePage.logWithTimestamp("No Failed Test Cases in this PipeLine");
        }

        if (!skippedTests.isEmpty()) {
            BasePage.logWithTimestamp("Skipped test cases: ");
            for (String testName : skippedTests) {
                BasePage.logWithTimestamp(testName);
            }
        } else {
            BasePage.logWithTimestamp("No Skipped Test Cases in this PipeLine");
        }
    }

    // Other overridden methods can be left empty
    @Override
    public void onTestStart(ITestResult result) {}
    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {}
    @Override
    public void onStart(ITestContext context) {}
}