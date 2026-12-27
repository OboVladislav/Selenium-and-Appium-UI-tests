package qa.pages.mobile;

import org.openqa.selenium.*;
import qa.Page;
import static qa.pages.mobile.ExplorePage.id;

public class ArticlePage extends Page {
    private static final By CONTENT = id("page_web_view");

    ArticlePage(WebDriver driver) {
        super(driver);
        visible(CONTENT);
    }

    public String heading(String title) {
        // UiAutomator2 представляет заголовок WebView как узел с текстом или описанием.
        By heading = By.xpath("//android.webkit.WebView//*[@text='%s' or @content-desc='%s']".formatted(title, title));
        WebElement element = visible(heading);
        String text = element.getText();
        return text.isBlank() ? element.getAttribute("content-desc") : text;
    }
}
