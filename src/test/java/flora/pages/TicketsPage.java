package flora.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class TicketsPage extends BasePage{
	
	public final Locator homePageLink, pealkiri, event, buyButton, cancelButton;
	
	protected TicketsPage(Page page) {
		super(page);
		
		this.homePageLink = page.locator("div.float-start");
		this.pealkiri = page.locator("h1.fw-bold");
		this.event = page.locator("div.event");
		this.buyButton = page.getByRole(AriaRole.BUTTON).filter(new Locator.FilterOptions().setHasText("osta pilet"));
		this.cancelButton = page.locator("a.cancel");
	}
}
