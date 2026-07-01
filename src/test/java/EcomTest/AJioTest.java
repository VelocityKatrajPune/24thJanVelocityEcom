package EcomTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class AJioTest {
    @Test
    public void launchAJio()
    {
        WebDriver driver= new ChromeDriver();
        driver.get("https://www.ajio.com/");
    }
}
