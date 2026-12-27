package loginPageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	
WebDriver driver;

public LoginPage(WebDriver driver) {
    this.driver = driver;
}


By eid= By.id("input-email");
By pwd = By.id("input-password");
By lb = By.xpath("//input[@type='submit']");

 public void email() {
    driver.findElement(eid).sendKeys("Test_123456789@gmail.com");
}
 public void Password() {
    driver.findElement(pwd).sendKeys("Test_123456789@gmail.com");
}
 public void clickLogin() {
    driver.findElement(lb).click();
}
}




