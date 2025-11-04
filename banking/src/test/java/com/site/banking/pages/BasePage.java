package com.site.banking.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

/**
 * Base Page class that all page objects will extend
 * Contains common methods and WebDriver initialization
 */
public class BasePage {
    protected WebDriver driver;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public void navigateToUrl(String url) {
        driver.get(url);
    }

    /**
     * Pause test execution for a short, configurable duration so UI actions are visible to humans.
     * Use system property -DslowdownMillis to override the default (700ms).
     */
    public void slowDown() {
        slowDownMillis(getSlowdownMillis());
    }

    public void slowDownMillis(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private long getSlowdownMillis() {
        String prop = System.getProperty("slowdownMillis", "700");
        try {
            return Long.parseLong(prop);
        } catch (NumberFormatException e) {
            return 700L;
        }
    }
}
