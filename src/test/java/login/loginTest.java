package login;

import org.testng.Assert;
import org.testng.annotations.Test;

public class loginTest {
	@Test
	public void testValidLogin() {
		Assert.assertEquals(
			app.validate("admin","admin123"),
			"Logic successful"
		);
	}
	
	@Test
	public void testWrongPassword() {
		Assert.assertEquals(
				app.validate("admin","wrongpass"),
				"Login failed"
		);		
	}
	
	@Test
	public void testWrongUsername() {
		Assert.assertEquals(
				app.validate("wronguser","admin123"),
				"Login failed"
		);		
	}
	
}
