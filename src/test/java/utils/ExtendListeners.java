package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentReporter;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;
import Test.Base;
import org.testng.annotations.BeforeSuite;

import java.text.SimpleDateFormat;
import java.util.Date;

public class ExtendListeners implements ITestListener, ISuiteListener {
    ExtendReportManger reportManager;
    public ExtentSparkReporter htmlReporter;
    public ExtentReports extent;
    private boolean launchedUrlLogged;

    private final static ThreadLocal<ExtentTest> threadLocalTest = new ThreadLocal<>();

    @BeforeSuite
    public void onStart(ISuite suite) {
        launchedUrlLogged = false;
        intializeReport();
        getExtent();
    }

    public void onFinish(ISuite suite) {
        if (extent != null) {
            extent.flush();
        }
    }
    public void intializeReport() {
        // Implementation for initializing the report
        reportManager = new ExtendReportManger();
        SimpleDateFormat sdf = new SimpleDateFormat("dd_MM_yyyy_HH_mm");
        Date date = new Date();
        String formattedDate = sdf.format(date);
        htmlReporter = reportManager.setUpReport(System.getProperty("user.dir") + "\\reports\\Test-Report+" + formattedDate + ".html");


    }

    public ExtentReports getExtent() {
        extent = new ExtentReports();
        extent.attachReporter(htmlReporter);
        return extent;
    }
    public void onTestStart(ITestResult result) {
        ExtentTest test =extent.createTest("Test started: " + result.getName());
        threadLocalTest.set(test);
        getTest().info("Test started: " + result.getName());

        Object instance = result.getInstance();
        if (!launchedUrlLogged && instance instanceof Base base && base.getPage() != null) {
            test.info("Launched URL: " + base.getPage().url());
            launchedUrlLogged = true;
        }
    }
    public void onTestSuccess(ITestResult result) {
        getTest().pass("Test passed: "+result.getName());
        System.out.println("Test passed: " + result.getName());
    }
    public void onTestFailure(ITestResult result) {
        getTest().fail(result.getThrowable());
        System.out.println("Test failed: " + result.getName());
    }
    public void onTestSkipped(ITestResult result) {
        getTest().skip("Test Skipped: "+result.getName());
        System.out.println("Test skipped: " + result.getName());
    }

    public static ExtentTest getTest() {
        return threadLocalTest.get();
    }
}
