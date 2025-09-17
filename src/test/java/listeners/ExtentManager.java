package listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {
	private static ExtentReports extent;
    private static ExtentTest test;

    // Initialize ExtentReports (singleton)
    public static ExtentReports getInstance() {
        if (extent == null) {
            ExtentSparkReporter spark = new ExtentSparkReporter("test-output/extent-reports/login.html");
            extent = new ExtentReports();
            extent.attachReporter(spark);
        }
        return extent;
    }

    // Start a new test
    public static ExtentTest createTest(String testName) {
        test = getInstance().createTest(testName);
        return test;
    }

    // Log PASS
    public static void logPass(String message) {
        if (test != null) {
            test.log(Status.PASS, message);
        }
    }

    // Log FAIL
    public static void logFail(String message) {
        if (test != null) {
            test.log(Status.FAIL, message);
        }
    }

    // Flush the report
    public static void flushReport() {
        if (extent != null) {
            extent.flush();
        }
    }
}