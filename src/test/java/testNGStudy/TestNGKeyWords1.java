package testNGStudy;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class TestNGKeyWords1 {
    @Test(dependsOnMethods = {"b", "c"})
    public void a() {
        Reporter.log("a is running", true);
    }

    @Test()
    public void b() {
        Reporter.log("b is running", true);
    }

    @Test
    public void c() {
        Reporter.log("c is running", true);
    }
}
