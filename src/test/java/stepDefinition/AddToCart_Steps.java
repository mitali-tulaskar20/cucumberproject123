package stepDefinition;

import org.junit.Assert;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import loginPageObject.AddToCart;

public class AddToCart_Steps {

    AddToCart ac;

    @When("user clicks on add to cart button")
    public void user_clicks_on_add_to_cart_button() throws InterruptedException {
        ac = new AddToCart(Search_Steps.driver);
        ac.clickAddToCart();
        Thread.sleep(3000);
    }

    @Then("product should be added to cart successfully")
    public void product_should_be_added_to_cart_successfully() {
        String msg = ac.getSuccessMessage();
        System.out.println(msg);
        Assert.assertTrue(msg.contains("Success"));
    }
}