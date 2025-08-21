package hooks;

import basePackage.BaseClass;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks extends BaseClass {

	@Before
	public void ob() {
		openBrowser();
	}
	
	@After
	public void cb() {
		closeBrowser();
	}
}
