@ui @smoke
Feature: Create Savings Account
    As an authenticated user
    I want to create a savings account from the Accounts -> Create Account form
    So that I can request a new SAVINGS account with an initial deposit

    Background:
        Given I am on the login page

    Scenario: User creates a SAVINGS account with initial balance ₹2000 and sees success toast
        When I enter username "shubhcog"
        And I enter password "secret"
        And I click on the login button
        Then I should be redirected to the dashboard

        Given I open the Create Account form
        When I create a SAVINGS account with initial balance 2000
        Then I should see a create-account success toast containing "submitted successfully"
