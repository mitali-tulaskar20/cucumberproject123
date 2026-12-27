package loginPageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AddToCart{

    WebDriver driver;

    public AddToCart(WebDriver driver)
    {
        this.driver = driver;
    }

    By addToCartBtn = By.xpath("//span[text()='Add to Cart']");
    By successMsg = By.xpath("//div[contains(@class,'alert-success')]");

    public void clickAddToCart()
    {
        driver.findElement(addToCartBtn).click();
    }

    public String getSuccessMessage()
    {
        return driver.findElement(successMsg).getText();
    }
}