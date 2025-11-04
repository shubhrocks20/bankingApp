package com.site.banking.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CreateAccountPage extends BasePage {

    @FindBy(id = "accountType")
    private WebElement accountTypeSelect;

    @FindBy(id = "initialBalance")
    private WebElement initialBalanceInput;

    // Toast description id used across the app
    private By toastDescription = By.id("toast-description");

    public CreateAccountPage(WebDriver driver) {
        super(driver);
    }

    // Open the sidebar by clicking the header menu button
    public void openSidebar() {
        By toggle = By.cssSelector("button[aria-label='Toggle menu']");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(toggle));
        try {
            driver.findElement(toggle).click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", driver.findElement(toggle));
        }
        // brief pause so UI sidebar animation can be seen
        slowDown();
        // wait until one of the sidebar items is visible (Create New Account link)
        By sidebarCreate = By.xpath("//a[contains(.,'Create New Account') or contains(@href,'/accounts/create')]");
        wait.until(ExpectedConditions.presenceOfElementLocated(sidebarCreate));
    }

    // Click the Accounts nav item in the sidebar (or navbar fallback)
    public void clickAccountsNav() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        By[] locators = new By[] {
            By.xpath("//a[normalize-space() = 'Accounts']"),
            By.xpath("//a[contains(@href,'/accounts') and not(contains(@href,'/accounts/create'))]"),
            By.cssSelector("a[href='/accounts']")
        };

        for (By loc : locators) {
            try {
                wait.until(ExpectedConditions.elementToBeClickable(loc));
                WebElement el = driver.findElement(loc);
                el.click();
                // allow UI to react and show accounts page
                slowDown();
                // after click, wait for accounts page to load by checking presence of Create New Account button
                By createBtn = By.xpath("//button[contains(.,'Create New Account')]|//a[contains(.,'Create New Account')]|//ui-button[contains(.,'Create New Account')]");
                wait.until(ExpectedConditions.presenceOfElementLocated(createBtn));
                return;
            } catch (Exception ignored) {
                // try next locator
            }
        }
        throw new RuntimeException("Unable to find or click Accounts navigation link");
    }

    // Click the Create New Account button on the Accounts page
    public void clickCreateAccountButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        By[] locators = new By[] {
            By.xpath("//button[contains(.,'Create New Account')]|//a[contains(.,'Create New Account')]|//ui-button[contains(.,'Create New Account')]|//a[contains(@href,'/accounts/create')]")
        };
        for (By loc : locators) {
            try {
                wait.until(ExpectedConditions.elementToBeClickable(loc));
                WebElement el = driver.findElement(loc);
                // try normal click, fallback to JS
                try {
                    el.click();
                } catch (Exception e) {
                    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", el);
                }
                // let the navigation settle and be visible
                slowDown();
                // wait for create page by checking url or presence of account type select
                wait.until(ExpectedConditions.or(
                        ExpectedConditions.urlContains("/accounts/create"),
                        ExpectedConditions.presenceOfElementLocated(By.id("accountType"))
                ));
                return;
            } catch (Exception ignored) {
            }
        }
        throw new RuntimeException("Unable to find or click Create New Account button");
    }

    /**
     * Navigate via UI from dashboard to the create-account form using the header sidebar -> Accounts -> Create flow.
     */
    public void navigateToCreateViaUi(String baseUrl) {
        // ensure we are on dashboard
        driver.get(baseUrl + "/dashboard");
        // small wait for page to stabilize and visible to humans
        slowDown();
        openSidebar();
        clickAccountsNav();
        clickCreateAccountButton();
    }

    // Click the Deposit button on the Accounts page and wait for deposit form
    public void clickDepositButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        By loc = By.xpath("//ui-button[contains(.,'Deposit')]|//button[contains(.,'Deposit')]|//a[contains(@href,'/accounts/deposit')]");
    wait.until(ExpectedConditions.elementToBeClickable(loc));
        WebElement el = driver.findElement(loc);
        try { el.click(); } catch (Exception e) { ((JavascriptExecutor) driver).executeScript("arguments[0].click();", el); }
    // let UI animation settle
    slowDown();
    wait.until(ExpectedConditions.or(
                ExpectedConditions.urlContains("/accounts/deposit"),
                ExpectedConditions.presenceOfElementLocated(By.id("amount"))
        ));
    }

    // Click the Withdraw button on the Accounts page and wait for withdraw form
    public void clickWithdrawButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        By loc = By.xpath("//ui-button[contains(.,'Withdraw')]|//button[contains(.,'Withdraw')]|//a[contains(@href,'/accounts/withdraw')]");
    wait.until(ExpectedConditions.elementToBeClickable(loc));
        WebElement el = driver.findElement(loc);
        try { el.click(); } catch (Exception e) { ((JavascriptExecutor) driver).executeScript("arguments[0].click();", el); }
    // allow UI to animate
    slowDown();
    wait.until(ExpectedConditions.or(
                ExpectedConditions.urlContains("/accounts/withdraw"),
                ExpectedConditions.presenceOfElementLocated(By.id("amount"))
        ));
    }

    public void navigateToDepositViaUi(String baseUrl) {
        driver.get(baseUrl + "/dashboard");
        slowDown();
        openSidebar();
        clickAccountsNav();
        clickDepositButton();
    }

    public void navigateToWithdrawViaUi(String baseUrl) {
        driver.get(baseUrl + "/dashboard");
        slowDown();
        openSidebar();
        clickAccountsNav();
        clickWithdrawButton();
    }

    // Select the first available account in select#accountNumber and enter amount then submit
    public void performAmountTransaction(int amount) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        By selectBy = By.id("accountNumber");
        wait.until(ExpectedConditions.presenceOfElementLocated(selectBy));
        WebElement select = driver.findElement(selectBy);
        // choose first non-empty option
        try {
            WebElement option = select.findElement(By.xpath(".//option[normalize-space(@value)!='' and normalize-space(@value)!='Choose an account...'][1]"));
            String val = option.getAttribute("value");
            ((JavascriptExecutor) driver).executeScript("arguments[0].value = arguments[1]; arguments[0].dispatchEvent(new Event('change'));", select, val);
            // let selection be visible
            slowDown();
        } catch (Exception e) {
            // if no option found, proceed (some tests might set account via other means)
        }

        By amountBy = By.id("amount");
        wait.until(ExpectedConditions.visibilityOfElementLocated(amountBy));
        WebElement amountInput = driver.findElement(amountBy);
        amountInput.clear();
        amountInput.sendKeys(String.valueOf(amount));

    // small pause so user can see typed amount
    slowDown();

        // submit form: find submit button inside form
        try {
            WebElement btn = driver.findElement(By.cssSelector("ui-button[type='submit'] button, form button[type='submit'], button[type='submit']"));
            try { btn.click(); } catch (Exception e) { ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn); }
        } catch (Exception e) {
            try {
                WebElement form = driver.findElement(By.cssSelector("form"));
                try { form.submit(); } catch (Exception ex) { ((JavascriptExecutor) driver).executeScript("arguments[0].submit();", form); }
            } catch (Exception ex) {
                throw new RuntimeException("Unable to submit transaction form", ex);
            }
        }
    }

    // Read inline success alert text (ui-alert span)
    public String getInlineSuccessText() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        By locator = By.xpath("//ui-alert//span | //div[contains(@class,'alert') or contains(@class,'ui-alert')]//span");
        wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        return driver.findElement(locator).getText();
    }

    public void navigateTo(String baseUrl) {
        driver.get(baseUrl + "/accounts/create");
        // wait briefly for page scripts to initialize and be visible
        slowDown();
    }

    public void selectAccountType(String type) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(accountTypeSelect));
        try {
            accountTypeSelect.click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", accountTypeSelect);
        }
        // set value via JS to avoid Angular select complexity
        ((JavascriptExecutor) driver).executeScript("arguments[0].value = arguments[1]; arguments[0].dispatchEvent(new Event('change'));", accountTypeSelect, type);
    }

    public void setInitialBalance(int amount) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(initialBalanceInput));
        initialBalanceInput.clear();
        initialBalanceInput.sendKeys(String.valueOf(amount));
    }

    public void submitForm() {
        // Try clicking the submit button inside ui-button or fallback to form submit
        try {
            WebElement btn = driver.findElement(By.cssSelector("ui-button[type='submit'] button, form button[type='submit'], button[type='submit']"));
            btn.click();
        } catch (Exception e) {
            try {
                WebElement form = driver.findElement(By.cssSelector("form"));
                form.submit();
            } catch (Exception ex) {
                // Last resort: click via JS on first ui-button
                try {
                    WebElement uiBtn = driver.findElement(By.cssSelector("ui-button[type='submit']"));
                    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", uiBtn);
                } catch (Exception exc) {
                    throw new RuntimeException("Unable to submit create account form", exc);
                }
            }
        }
    }

    public String getToastDescription() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(toastDescription));
        return driver.findElement(toastDescription).getText();
    }

    public boolean isSuccessToastVisible() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOfElementLocated(toastDescription));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
