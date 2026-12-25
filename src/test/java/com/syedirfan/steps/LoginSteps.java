package com.syedirfan.steps;

import com.syedirfan.pages.LoginPage;
import com.syedirfan.pages.ProductsPage;
import com.syedirfan.utils.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.junit.jupiter.api.Assertions.assertTrue;

/** Step definitions stay thin: they delegate all UI work to page objects. */
public class LoginSteps {

    private final LoginPage loginPage = new LoginPage(DriverFactory.getDriver());
    private final ProductsPage productsPage = new ProductsPage(DriverFactory.getDriver());

    @Given("I am on the login page")
    public void iAmOnTheLoginPage() {
        loginPage.open();
    }

    @When("I log in with username {string} and password {string}")
    public void iLogInWithUsernameAndPassword(String username, String password) {
        loginPage.loginAs(username, password);
    }

    @Then("I should see the products page")
    public void iShouldSeeTheProductsPage() {
        assertTrue(productsPage.isDisplayed(), "Products page was not displayed after login");
    }

    @Then("I should see an error message containing {string}")
    public void iShouldSeeAnErrorMessageContaining(String expectedText) {
        String actual = loginPage.getErrorMessage();
        assertTrue(actual.contains(expectedText),
                "Expected error to contain '" + expectedText + "' but was: " + actual);
    }
}
