package flora.tests;

import com.microsoft.playwright.Page;
import org.junit.jupiter.api.Test;
import flora.pages.FCFPage;

import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class FCFPAgeTest extends BasePlaywrightTest{
	
	private FCFPage fcf;
	
	@Test
	void shouldUseNavbarSuccessfully() {
		fcf = openPage();
		
		assertEquals("https://fcflora.ee/", fcf.getCurrentUrl());
		assertThat(fcf.clubLogo).hasAttribute("alt", "FC Flora logo");
		
		fcf.team.click();
		assertThat(fcf.team).hasClass(Pattern.compile("(^|\\s)show(\\s|$)"));
		
		fcf.womanTeam.click();
		assertThat(fcf.team).not().hasClass(Pattern.compile("(^|\\s)show(\\s|$)"));
		assertThat(fcf.womanTeam).hasClass(Pattern.compile("(^|\\s)show(\\s|$)"));
		
		fcf.youth.click();
		assertThat(fcf.womanTeam).not().hasClass(Pattern.compile("(^|\\s)show(\\s|$)"));
		assertThat(fcf.youth).hasClass(Pattern.compile("(^|\\s)show(\\s|$)"));
		
		fcf.club.click();
		assertThat(fcf.youth).not().hasClass(Pattern.compile("(^|\\s)show(\\s|$)"));
		assertThat(fcf.club).hasClass(Pattern.compile("(^|\\s)show(\\s|$)"));
		
		fcf.community.click();
		assertThat(fcf.club).not().hasClass(Pattern.compile("(^|\\s)show(\\s|$)"));
		assertThat(fcf.community).hasClass(Pattern.compile("(^|\\s)show(\\s|$)"));
		
		fcf.tournaments.click();
		assertThat(fcf.community).not().hasClass(Pattern.compile("(^|\\s)show(\\s|$)"));
		assertThat(fcf.tournaments).hasClass(Pattern.compile("(^|\\s)show(\\s|$)"));
		
		Page piletidTab;
		piletidTab = page.waitForPopup(fcf.tickets::click);
		piletidTab.close();
		
		Page ePoodTab;
		ePoodTab = page.waitForPopup(fcf.eShop::click);
		ePoodTab.close();
	}
	
	@Test
	void shouldSearchAndTranslateSuccessfully() {
		fcf = openPage();
		
		fcf.searchLink.click();
		assertThat(fcf.searchInput).isEditable();
		assertThat(fcf.searchSubmitButton).isVisible();
		assertThat(fcf.searchSubmitButton).isEnabled();
		assertThat(fcf.searchSubmitButton).hasText("OTSI");
		
		fcf.searchInput.fill("Testing");
		fcf.searchSubmitButton.click();
		fcf.getPage().goBack();
		assertThat(fcf.clubLogo).isVisible();
		
		fcf.languageButton.click();
		assertThat(fcf.team).containsText("SQUAD");
		assertThat(fcf.womanTeam).containsText("WOMEN");
		assertThat(fcf.club).containsText("CLUB");
		assertThat(fcf.community).containsText("COMMUNITY");
		assertThat(fcf.tickets).containsText("TICKETS");
		assertThat(fcf.eShop).containsText("STORE");
		
		fcf.languageButton.click();
		assertThat(fcf.team).containsText("MEESKOND");
		assertThat(fcf.womanTeam).containsText("NAISKOND");
		assertThat(fcf.club).containsText("KLUBI");
		assertThat(fcf.community).containsText("KOGUKOND");
		assertThat(fcf.tickets).containsText("PILETID");
		assertThat(fcf.eShop).containsText("E-POOD");
	}
	
	private FCFPage openPage() {
		return new FCFPage(page).open();
	}
}
