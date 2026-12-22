package flora.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import flora.Config;

public class FCFPage extends BasePage{
	
	public final Locator clubLogo, team, womanTeam, youth, club, community, tournaments, tickets, eShop,
		searchLink, searchInput, searchSubmitButton, languageButton;
	private static final String URL = Config.baseUrl();
	
	public FCFPage(Page page) {
		super(page);
		
		this.clubLogo = page.locator("img.logo-mob").first();
		this.team = page.locator("div#meeskond");
		this.womanTeam = page.locator("div#naiskond");
		this.youth = page.locator("div#noored");
		this.club = page.locator("div#klubi");
		this.community = page.locator("div#kogukond");
		this.tournaments = page.locator("div#turniirid");
		this.tickets = page.locator("a.icon-link[href*='/piletid']");
		this.eShop = page.locator("a.icon-link[href*='/pood.fcflora.ee']");
		this.searchLink = page.locator("a.dropdown-toggle").filter(new Locator.FilterOptions().setHasText("OTSING"));
		this.searchInput = page.locator("input.flora-otsing-input");
		this.searchSubmitButton = page.getByRole(AriaRole.BUTTON).filter(new Locator.FilterOptions().setHasText("OTSI"));
		this.languageButton = page.locator("div.nav-item").locator("i.bx-world");
	}
	
	public FCFPage open() {
		page.navigate(URL);
		return this;
	}
	
	public TicketsPage clickTicketsPage() {
		Page newTab = page.context().waitForPage(tickets::click);
		return new TicketsPage(newTab);
	}
	
	public String getCurrentUrl() {
		return page.url();
	}
	
}
