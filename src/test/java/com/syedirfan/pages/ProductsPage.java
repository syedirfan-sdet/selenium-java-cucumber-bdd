package com.syedirfan.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/** Page Object for the products (inventory) page shown after login. */
public class ProductsPage {

    private final WebDriver driver;
    private final By pageTitle = By.cssSelector("[data-test='title']");

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isDisplayed() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(pageTitle))
                .getText().equals("Products");
    }
}
