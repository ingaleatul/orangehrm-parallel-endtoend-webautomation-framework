package listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import driver.DriverManager;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import utils.ScreenshotUtils;
import utils.JiraIntegration;

public class TestListener implements ITestListener {
    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    @Override
    public void onStart(ITestContext context) {
        ExtentSparkReporter reporter = new ExtentSparkReporter("reports/ExtentReport.html");
        extent = new ExtentReports();
        extent.attachReporter(reporter);
    }

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest extentTest = extent.createTest(result.getMethod().getMethodName());
        test.set(extentTest);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.get().pass("Test passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String path = ScreenshotUtils.takeScreenshot(result.getMethod().getMethodName());
        test.get().fail(result.getThrowable());
        if(path!=null) test.get().addScreenCaptureFromPath(path);

        // Create Jira issue automatically (if jira configured)
        try {
            String summary = "Automated test failure: " + result.getMethod().getMethodName();
            String description = "Failure in test: " + result.getMethod().getMethodName() + "\nException: " + result.getThrowable();
            String res = JiraIntegration.createIssue(summary, description);
            if(res!=null) {
                test.get().info("Jira issue created: " + res);
            } else {
                test.get().info("Jira issue not created; check configuration.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
    }

    // Other methods left empty
}
