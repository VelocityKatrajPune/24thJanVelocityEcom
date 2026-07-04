package testNGAssertions;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertStudy {

    @Test
    public void softAssertUse() {
        String a = null;
        String b = "test";
//        Assert.assertNotNull(a,"TC failed, value is null");
//        Assert.assertEquals(a,b,"a and b are not equals tc failed");
//        Reporter.log("GE", true);

        SoftAssert softAssert = new SoftAssert();
        softAssert.assertNotNull(a, "TC failed, value is null");
        softAssert.assertEquals(a, b, "a and b are not equals tc failed");
        Reporter.log("GE", true);
        softAssert.assertAll();

    }
}
