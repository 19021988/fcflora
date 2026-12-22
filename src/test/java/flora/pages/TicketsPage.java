package flora.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class TicketsPage extends BasePage{
	
	public final Locator homePageLink, header, bannerLogo, banner, event, buyButton, cancelButton,
			checkoutTicketsButton;
	
	protected TicketsPage(Page page) {
		super(page);
		
		this.homePageLink = page.locator("div.float-start").locator("a[target=_blank]");
		this.header = page.locator("h1.fw-bold");
		this.bannerLogo = page.locator("img.d-block");
		this.banner = this.bannerLogo.locator("xpath=..");
		this.event = page.locator("div.event");
		this.buyButton = page.getByRole(AriaRole.BUTTON).filter(new Locator.FilterOptions().setHasText("osta pilet"));
		this.cancelButton = page.locator("a.cancel");
		this.checkoutTicketsButton = page.getByRole(AriaRole.BUTTON,
				new Page.GetByRoleOptions().setName("Paku pilet(id)"));
	}
}
