package qa.tests.mobile;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import java.net.URI;
import org.testng.annotations.*;
import qa.pages.mobile.*;
import static org.testng.Assert.*;

public class WikipediaTest {
    private AndroidDriver driver;
    private ExplorePage home;

    @BeforeMethod(alwaysRun = true)
    public void start() throws Exception {
        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName("Android")
                .setUdid(System.getProperty("udid", "emulator-5554"))
                .setAppPackage("org.wikipedia")
                .setAppActivity("org.wikipedia.main.MainActivity")
                .setAppWaitActivity("org.wikipedia.main.MainActivity,org.wikipedia.onboarding.InitialOnboardingActivity")
                .setAutoGrantPermissions(true)
                .setNoReset(false);
        String server = System.getProperty("appiumUrl", "http://127.0.0.1:4723");
        driver = new AndroidDriver(URI.create(server).toURL(), options);
        home = new ExplorePage(driver);
    }

    @Test(groups = "mobile")
    public void cleanInstallHasEmptyHistory() {
        assertTrue(home.openEmptyHistory(), "На чистом эмуляторе история должна быть пустой");
    }

    @DataProvider
    public Object[][] queries() {
        return new Object[][] {{"Paris"}, {"London"}};
    }

    @Test(groups = "mobile", dataProvider = "queries")
    public void findExactArticle(String city) {
        SearchPage search = home.openSearch().type(city);
        assertEquals(search.resultTitle(city), city);
    }

    @Test(groups = "mobile")
    public void clearSearchResults() {
        SearchPage search = home.openSearch().type("London");
        assertEquals(search.resultTitle("London"), "London");
        search.clear();
        assertTrue(search.isCleared("London"), "Запрос или результаты остались на экране");
    }

    @Test(groups = "mobile")
    public void openArticleAndCheckHeading() {
        ArticlePage article = home.openSearch().type("Paris").open("Paris");
        assertEquals(article.heading("Paris"), "Paris");
    }

    @AfterMethod(alwaysRun = true)
    public void stop() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
