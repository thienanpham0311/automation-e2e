package listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;
import utils.ScreenShotUtil;

import base.BaseTest;

public class TestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {

        ScreenShotUtil.takeScreenshot(
                BaseTest.driver,
                result.getMethod().getMethodName()
        );

    }

}