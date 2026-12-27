package qa.pages.web;

import org.openqa.selenium.WebDriver;
import qa.Page;

abstract class SitePage extends Page {
    SitePage(WebDriver driver, String path) {
        super(driver);
        driver.get(System.getProperty("baseUrl", "https://the-internet.herokuapp.com") + path);
    }
}
