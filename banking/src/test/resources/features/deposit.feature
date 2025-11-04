@ui @smoke
Feature: Deposit Money
    As an authenticated user
    I want to deposit funds into my account via the Accounts -> Deposit form
    So that my account balance is updated and I see a success message

    Background:
        Given I am on the login page

    Scenario: User deposits ₹500 into an existing account and sees success alert
        When I enter username "shubhcog"
        And I enter password "secret"
        And I click on the login button
        Then I should be redirected to the dashboard

        Given I open the Deposit form
        When I deposit an amount of 500 into an available account
        Then I should see a deposit success message containing "Successfully deposited"
