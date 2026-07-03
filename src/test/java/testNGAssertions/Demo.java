package testNGAssertions;

import org.testng.annotations.Test;

public class Demo {
    @Test
    public void compareString() {
        String expected = "velocity classes";
        String actual = "velocity";
//validation
        if (expected.equals(actual)) {
            System.out.println("TC PASS");
        } else {
            System.out.println("TC FAIL");
        }

    }

}
