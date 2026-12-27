
	import java.net.MalformedURLException;
	import java.net.URI;
	import java.net.URISyntaxException;
	import java.net.URL;

	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeOptions;
	import org.openqa.selenium.remote.DesiredCapabilities;
	import org.openqa.selenium.remote.RemoteWebDriver;
	import org.testng.annotations.Test;

	public class Seleniumgrid {

	    @Test
	    public void HomePageCheck() throws MalformedURLException {

	        // Step 1: Configure Chrome browser
	        ChromeOptions options = new ChromeOptions();

	        // Step 2: Connect to Selenium Grid Hub
	        WebDriver driver = new RemoteWebDriver(
	                new URL("http://localhost:4444"),
	                options
	        );

	        try {

	            // Step 3: Navigate to Google
	            driver.get("https://www.google.com");

	            // Step 4: Print page title
	            System.out.println("Page Title: " + driver.getTitle());

	        } finally {

	            // Step 5: Close the remote browser session
	            driver.quit();
	        }
	    }
	}


