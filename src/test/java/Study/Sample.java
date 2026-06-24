package Study;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Sample {
    @Test
    public void launchApplication1() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://x.com/");
        System.out.println("test");
        Reporter.log("launchApplication1 running", false);
    }

    @Test
    public void launchApplication2() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.instagram.com/?hl=en");
        Reporter.log("launchApplication2 running", true);
    }

    @Test
    public void launchApplication3() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.facebook.com/");
        Reporter.log("launchApplication3 running", true);
    }
}
