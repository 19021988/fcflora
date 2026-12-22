package flora.tests;

import flora.pages.FCFPage;
import flora.pages.TicketsPage;
import org.junit.jupiter.api.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class TicketsPageTest extends BasePlaywrightTest {
	
	TicketsPage tickets;
	
	@Test
	void shouldOpenTicketPageSuccessfully() {
		tickets = openTicketsPage();
		
		assertThat(tickets.header).hasText("Piletid eesolevatele mängudele");
		assertThat(tickets.bannerLogo).isVisible();
		assertThat(tickets.banner).hasAttribute("href", "https://fcflora.ee");
		assertThat(tickets.homePageLink).isVisible();
		assertThat(tickets.homePageLink).hasAttribute("href", "https://fcflora.ee");
		assertThat(tickets.event).isVisible();
		assertThat(tickets.buyButton).isVisible();
		assertThat(tickets.buyButton).isEnabled();
	}
	
	@Test
	void shouldUnfoldTicketBuyingMenu() {
		tickets = openTicketsPage();
		
		assertThat(tickets.cancelButton).not().isVisible();
		
		tickets.buyButton.click();
		assertThat(tickets.cancelButton).isVisible();
	}
	
	private TicketsPage openTicketsPage() {
		return new FCFPage(page)
				.open()
				.clickTicketsPage();
	}
}
