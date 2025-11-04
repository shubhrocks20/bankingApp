@ui @smoke
Feature: Withdraw Money
    As an authenticated user
    I want to withdraw funds from my account via the Accounts -> Withdraw form
    So that my account balance is debited and I see a success message

    Background:
        Given I am on the login page

    Scenario: User withdraws ₹100 from an existing account and sees success alert
        When I enter username "shubhcog"
        And I enter password "secret"
        And I click on the login button
        Then I should be redirected to the dashboard

        Given I open the Withdraw form
        When I withdraw an amount of 100 from an available account
        Then I should see a withdrawal success message containing "Successfully withdrew"

    Scenario: User attempts to withdraw more than 2 Lakhs and sees an error toast
        When I enter username "shubhcog"
        And I enter password "secret"
        And I click on the login button
        Then I should be redirected to the dashboard

        Given I open the Withdraw form
        When I withdraw an amount of 250000 from an available account
        Then I should see a withdrawal error message containing "Cannot withdraw more than 2 Lakhs"
