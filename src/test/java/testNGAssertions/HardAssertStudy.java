package testNGAssertions;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class HardAssertStudy {
//    @Test(enabled = false)
//    public void assertEqualsStudy() {
//        String a = "testing";
//        String b = "test";
//        Assert.assertEquals(a, b, "expected and actual are not equals, TC failed");
//    }
//
//    @Test(enabled = false)
//    public void assertNotEqualsStudy() {
//        String presidentOld = "Trump";
//        String presidentNew = "Trump";
//        Assert.assertNotEquals(presidentNew, presidentOld, "expected and actual are equal, TC failed");
//    }

    //    @Test
//    public void assertTrueStudy() {
//        boolean result = false;
//        Assert.assertTrue(result, "result is false, TC fail");
//    }
//
//    @Test
//    public void assertFalseStudy() {
//        boolean result = true;
//        Assert.assertFalse(result, "result is true, TC fail");
//    }


    //    @Test
//    public void assertNotNullStudy() {
//    String a="testing";
//    Assert.assertNotNull(a,"a value is null, TC fail");
//    }
//    @Test
//    public void assertNullStudy() {
//        String b = "hi";
//        Assert.assertNull(b, "b is not null TC fail");
//    }


//    @Test
//    public void assertFailStudy() {
//    Assert.fail();
//    }


    @Test
    public void hardAssertDisadvantage() {
            //there should be text
            //text must be same
            String text1 = null;
            String text2 = "hello";

            Assert.assertNotNull(text1, "text is null, TC fail");
            Assert.assertEquals(text1, text2, "text is not equal TC fail");
            Reporter.log("Happy Testing", true);

    }


}
