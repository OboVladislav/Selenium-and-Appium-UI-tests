package qa.tests.web;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.*;
import org.testng.annotations.*;
import qa.pages.web.*;
import static org.testng.Assert.*;

public class InternetTest {
    private WebDriver driver;

    @BeforeClass(alwaysRun = true)
    public void start() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--window-size=1440,1000");
        if (Boolean.parseBoolean(System.getProperty("headless", "true"))) {
            options.addArguments("--headless=new");
        }
        if (System.getProperty("chrome.binary") != null) {
            options.setBinary(System.getProperty("chrome.binary"));
        }
        if (System.getProperty("proxy") != null) {
            options.addArguments("--proxy-server=" + System.getProperty("proxy"));
            options.setAcceptInsecureCerts(Boolean.getBoolean("proxy.allowUntrusted"));
        }
        if (Boolean.getBoolean("container")) {
            options.addArguments("--no-sandbox", "--disable-dev-shm-usage");
        }
        driver = new ChromeDriver(options);
    }

    @Test(groups = "web")
    public void navigateToCheckboxes() {
        CheckboxesPage page = new HomePage(driver).openCheckboxes();
        assertEquals(page.title(), "Checkboxes");
        assertTrue(driver.getCurrentUrl().endsWith("/checkboxes"));
    }

    @Test(groups = "web")
    public void toggleOnlyFirstCheckbox() {
        CheckboxesPage page = new HomePage(driver).openCheckboxes();
        assertFalse(page.firstChecked());
        assertTrue(page.secondChecked());
        page.toggleFirst();
        assertTrue(page.firstChecked());
        assertTrue(page.secondChecked(), "Второй флажок должен остаться отмеченным");
    }

    @DataProvider
    public Object[][] options() {
        return new Object[][] {{"1", "Option 1"}, {"2", "Option 2"}};
    }

    @Test(groups = "web", dataProvider = "options")
    public void selectOption(String value, String label) {
        assertEquals(new DropdownPage(driver).choose(value), label);
    }

    @Test(groups = "web")
    public void addAndDeleteButtons() {
        ElementsPage page = new ElementsPage(driver);
        page.add();
        page.add();
        assertEquals(page.countAfterChange(2), 2);
        page.remove();
        assertEquals(page.countAfterChange(1), 1);
    }

    @Test(groups = "web")
    public void waitForGeneratedMessage() {
        assertEquals(new LoadingPage(driver).loadMessage(), "Hello World!");
    }

    @Test(groups = "web")
    public void submitPrompt() {
        assertEquals(new AlertsPage(driver).enter("TestNG 17"), "You entered: TestNG 17");
    }

    @Test(groups = "web")
    public void dismissConfirmation() {
        assertEquals(new AlertsPage(driver).cancel(), "You clicked: Cancel");
    }

    @AfterClass(alwaysRun = true)
    public void stop() {
        if (driver != null) driver.quit();
    }
}
