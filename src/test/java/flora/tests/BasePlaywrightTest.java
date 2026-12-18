package flora.tests;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import flora.Config;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

import java.util.List;

public abstract class BasePlaywrightTest {
	protected Playwright playwright;
	protected Browser browser;
	protected Page page;
	
	@BeforeEach
	void setUp() throws Exception {
		playwright = Playwright.create();
		if (Config.get("browser").equals("Chrome")) {
			browser = playwright.chromium().launch(
					new BrowserType.LaunchOptions()
							.setHeadless(
									Config.getBoolean("headless", true)
							)
							.setSlowMo(500)
							.setArgs(List.of("--start-maximized"))
			);
		} else throw new Exception("Browser Mismatch");
		page = browser.newPage();
	}
	
	@AfterEach
	void tearDown() {
		if (browser != null) {
			browser.close();
		}
		if (playwright != null) {
			playwright.close();
		}
	}
}
