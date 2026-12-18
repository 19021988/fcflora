package flora.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import flora.Config;

public class FCFPage extends BasePage{
	
	public final Locator clubLogo, team, womansTeam, youth, club, community, tournaments, tickets, eShop;
	private static final String URL = Config.baseUrl();
	
	public FCFPage(Page page) {
		super(page);
		
		this.clubLogo = page.locator("img.logo-mob").first();
		this.team = page.locator("div#meeskond");
		this.womansTeam = page.locator("div#naiskond");
		this.youth = page.locator("div#noored");
		this.club = page.locator("div#klubi");
		this.community = page.locator("div#kogukond");
		this.tournaments = page.locator("div#turniirid");
		this.tickets = page.locator("a.icon-link")
				.filter(new Locator.FilterOptions()
						.setHas(page.locator("span").filter(new Locator.FilterOptions().setHasText("Piletid"))));
		
		this.eShop = page.locator("a.icon-link")
				.filter(new Locator.FilterOptions()
						.setHas(page.locator("span").filter(new Locator.FilterOptions().setHasText("E-POOD"))));
	}
	
	public FCFPage open() {
		page.navigate(URL);
		return this;
	}
	
	public String getCurrentUrl() {
		return page.url();
	}
	
}
