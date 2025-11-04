package com.site.banking.stepdefinitions;

import com.site.banking.hooks.Hooks;
import com.site.banking.pages.CreateAccountPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class WithdrawStepDefinitions {

    private final WebDriver driver;
    private final CreateAccountPage page;
    private static final String BASE_URL = System.getProperty("baseUrl", "http://localhost:4200");

    public WithdrawStepDefinitions() {
        this.driver = Hooks.getDriver();
        this.page = new CreateAccountPage(driver);
    }

    @Given("I open the Withdraw form")
    public void iOpenTheWithdrawForm() {
        page.navigateToWithdrawViaUi(BASE_URL);
    // slow down so testers can visually follow
    page.slowDown();
    Assert.assertTrue(driver.getCurrentUrl().contains("/accounts/withdraw") || driver.findElements(org.openqa.selenium.By.id("amount")).size() > 0,
        "Not on withdraw page: " + driver.getCurrentUrl());
    }

    @When("I withdraw an amount of {int} from an available account")
    public void iWithdrawAmountFromAvailableAccount(int amount) {
        page.performAmountTransaction(amount);
        page.slowDown();
    }

    @Then("I should see a withdrawal success message containing {string}")
    public void iShouldSeeWithdrawSuccessMessage(String expected) {
        page.slowDown();
        String msg = page.getInlineSuccessText();
        Assert.assertTrue(msg.toLowerCase().contains(expected.toLowerCase()), "Withdrawal success message did not contain expected text. Actual='" + msg + "'");
    }

    @Then("I should see a withdrawal error message containing {string}")
    public void iShouldSeeWithdrawErrorMessage(String expected) {
        page.slowDown();
        String msg = page.getInlineSuccessText();
        Assert.assertTrue(msg.toLowerCase().contains(expected.toLowerCase()), "Withdrawal error message did not contain expected text. Actual='" + msg + "'");
    }
}
