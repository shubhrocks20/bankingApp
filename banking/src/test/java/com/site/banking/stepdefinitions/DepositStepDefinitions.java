package com.site.banking.stepdefinitions;

import com.site.banking.hooks.Hooks;
import com.site.banking.pages.CreateAccountPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class DepositStepDefinitions {

    private final WebDriver driver;
    private final CreateAccountPage page;
    private static final String BASE_URL = System.getProperty("baseUrl", "http://localhost:4200");

    public DepositStepDefinitions() {
        this.driver = Hooks.getDriver();
        this.page = new CreateAccountPage(driver);
    }

    @Given("I open the Deposit form")
    public void iOpenTheDepositForm() {
        page.navigateToDepositViaUi(BASE_URL);
    // slow down so the flow is visible
    page.slowDown();
    Assert.assertTrue(driver.getCurrentUrl().contains("/accounts/deposit") || driver.findElements(org.openqa.selenium.By.id("amount")).size() > 0,
        "Not on deposit page: " + driver.getCurrentUrl());
    }

    @When("I deposit an amount of {int} into an available account")
    public void iDepositAmountIntoAvailableAccount(int amount) {
        page.performAmountTransaction(amount);
        page.slowDown();
    }

    @Then("I should see a deposit success message containing {string}")
    public void iShouldSeeDepositSuccessMessage(String expected) {
        page.slowDown();
        String msg = page.getInlineSuccessText();
        Assert.assertTrue(msg.toLowerCase().contains(expected.toLowerCase()), "Deposit success message did not contain expected text. Actual='" + msg + "'");
    }
}
