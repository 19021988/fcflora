package flora.tests;

import com.microsoft.playwright.Page;
import org.junit.jupiter.api.Test;
import flora.pages.FCFPage;

import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class FCFPAgeTest extends BasePlaywrightTest{
	
	@Test
	void openPageSuccessfully() {
		FCFPage fcf = openPage();
		
		assertEquals("https://fcflora.ee/", fcf.getCurrentUrl());
		assertThat(fcf.clubLogo).hasAttribute("alt", "FC Flora logo");
		
		fcf.team.click();
		assertThat(fcf.team).hasClass(Pattern.compile("(^|\\s)show(\\s|$)"));
		
		fcf.womansTeam.click();
		assertThat(fcf.team).not().hasClass(Pattern.compile("(^|\\s)show(\\s|$)"));
		assertThat(fcf.womansTeam).hasClass(Pattern.compile("(^|\\s)show(\\s|$)"));
		
		fcf.youth.click();
		assertThat(fcf.womansTeam).not().hasClass(Pattern.compile("(^|\\s)show(\\s|$)"));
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
	
	private FCFPage openPage() {
		return new FCFPage(page).open();
	}
}
