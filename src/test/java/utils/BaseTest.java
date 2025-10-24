package utils;

import net.serenitybdd.annotations.Managed;
import org.openqa.selenium.WebDriver;

public class BaseTest {

    @Managed(driver = "chrome", options = "--incognito --start-maximized")
    WebDriver driver;
}
