package listeners;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import utils.ExtentManager;

public class TestListener implements ITestListener {

    ExtentTest test;

    @Override
    public void onTestStart(ITestResult result) {

        test = ExtentManager
                .getInstance()
                .createTest(result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        test.log(Status.PASS, "Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {

        test.log(Status.FAIL, "Test Failed");
    }

    @Override
    public void onFinish(ITestContext context) {

        ExtentManager
                .getInstance()
                .flush();
    }


}
