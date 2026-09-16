package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * ExtentManager - Manages ExtentReports instance and test creation.
 */
public class ExtentManager {
    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();

    public static synchronized ExtentReports createExtentReport() {
        if (extent != null) return extent;

        String reportPath = ConfigReader.get("reportPath", "reports/ExtentReport.html");
        String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
        String datedReportPath = reportPath.replace(".html", "_" + timestamp + ".html");

        ExtentSparkReporter sparkReporter = new ExtentSparkReporter(datedReportPath);
        sparkReporter.config().setDocumentTitle("OrangeHRM E2E Automation Report");
        sparkReporter.config().setReportName("End-to-End Test Execution Report");
        sparkReporter.config().setTheme(Theme.DARK);

        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);
        extent.setSystemInfo("Application", "OrangeHRM");
        extent.setSystemInfo("Environment", "Demo");
        extent.setSystemInfo("Framework", "Selenium + TestNG + Java");

        return extent;
    }

    public static synchronized void flushReport() {
        if (extent != null) {
            extent.flush();
        }
    }

    public static ExtentTest createTest(String testName, String description) {
        ExtentTest test = extent.createTest(testName, description);
        extentTest.set(test);
        return test;
    }

    public static ExtentTest getTest() {
        return extentTest.get();
    }
}