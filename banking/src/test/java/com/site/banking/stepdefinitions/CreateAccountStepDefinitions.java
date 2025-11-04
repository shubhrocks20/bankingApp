package com.site.banking.stepdefinitions;

import com.site.banking.hooks.Hooks;
import com.site.banking.pages.CreateAccountPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.testng.Assert;

public class CreateAccountStepDefinitions {

    private final WebDriver driver;
    private final CreateAccountPage createAccountPage;
    private static final String BASE_URL = System.getProperty("baseUrl", "http://localhost:4200");

    public CreateAccountStepDefinitions() {
        this.driver = Hooks.getDriver();
        this.createAccountPage = new CreateAccountPage(driver);
    }

    @Given("I open the Create Account form")
    public void iOpenTheCreateAccountForm() {
    // Use UI flow: dashboard -> open sidebar -> click Accounts -> click Create New Account
    createAccountPage.navigateToCreateViaUi(BASE_URL);
    // slow down so the testers can visually follow the navigation
    createAccountPage.slowDown();
    // Simple assertion that we're on the create page by checking url or presence of accountType select
    Assert.assertTrue(driver.getCurrentUrl().contains("/accounts/create") || driver.findElements(By.id("accountType")).size() > 0,
        "Not on create account page: " + driver.getCurrentUrl());
    }

    @When("I create a SAVINGS account with initial balance {int}")
    public void iCreateSavingsAccountWithInitialBalance(int amount) {
        createAccountPage.selectAccountType("SAVINGS");
        createAccountPage.setInitialBalance(amount);
        createAccountPage.submitForm();
        createAccountPage.slowDown();
    }

    @Then("I should see a create-account success toast containing {string}")
    public void iShouldSeeCreateAccountSuccessToast(String expectedText) {
        Assert.assertTrue(createAccountPage.isSuccessToastVisible(), "Success toast not visible");
        String desc = createAccountPage.getToastDescription();
        Assert.assertTrue(desc.toLowerCase().contains(expectedText.toLowerCase()),
                "Toast did not contain expected text. Actual='" + desc + "' Expected contains='" + expectedText + "'");
    }
}
