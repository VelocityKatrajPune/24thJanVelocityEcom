package testNGStudy;

import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestNGAnnotations {
    @AfterMethod
    public void postCondition() {
        Reporter.log("logout", true);
        Reporter.log("clear history", true);
        Reporter.log("close browser", true);
    }

    @BeforeMethod
    public void preCondition() {
        Reporter.log("open browser", true);
        Reporter.log("login", true);
        Reporter.log("navigate to recharge module");
    }


    @Test   //method
    public void rechargeMobile() {
        Reporter.log("==========================================", true);
        Reporter.log("enter mobile Number", true);
        Reporter.log("enter amount", true);
        Reporter.log("click recharge now button", true);
        Reporter.log("check confirmation msg", true);
        Reporter.log("==========================================", true);
    }

    @Test   //method
    public void rechargeTV() {
        Reporter.log("==========================================", true);
        Reporter.log("enter subscriber Number", true);
        Reporter.log("enter amount", true);
        Reporter.log("click recharge now button", true);
        Reporter.log("check confirmation msg", true);
        Reporter.log("==========================================", true);
    }


}
