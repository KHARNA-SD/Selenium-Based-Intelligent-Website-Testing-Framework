package listeners;

import base.BaseTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import reports.ExtentManager;
import utils.ScreenshotUtil;

public class TestListener extends BaseTest
        implements ITestListener {

    ExtentReports extent =
            ExtentManager.getInstance();

    ExtentTest test;

    @Override
    public void onTestStart(
            ITestResult result) {

        test = extent.createTest(
                result.getName()
        );
    }

    @Override
    public void onTestSuccess(
            ITestResult result) {

        test.pass(
                "Test Passed Successfully"
        );
    }

    @Override
    public void onTestFailure(
            ITestResult result) {

        test.fail(
                result.getThrowable()
        );

        try {

            if(driver != null) {

                String screenshotPath =
                        ScreenshotUtil.captureScreenshot(
                                driver,
                                result.getName()
                        );

                test.addScreenCaptureFromPath(
                        screenshotPath
                );
            }

        } catch (Exception e) {

            System.out.println(
                    "Screenshot capture skipped"
            );
        }
    }

    @Override
    public void onFinish(
            ITestContext context) {

        extent.flush();
    }
}