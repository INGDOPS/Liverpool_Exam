package com.liverpool.liverpool.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {
    private final By searchInput = By.cssSelector("input[placeholder*='Buscar'], input[type='search']");
    private final By searchButton = By.cssSelector("button[type='submit'], .input-group-append button, button[aria-label*='buscar' i]");
    private final By acceptCookies = By.xpath("//button[contains(.,'Aceptar') or contains(.,'Entendido') or contains(.,'Permitir')]");

    public HomePage(WebDriver driver) { super(driver); }

    public HomePage open(String url) {
        driver.get(url);
        acceptCookiesIfPresent();
        return this;
    }

    public HomePage acceptCookiesIfPresent() {
        if (isDisplayed(acceptCookies, 5)) click(acceptCookies);
        return this;
    }

    public SearchResultsPage search(String product) {
        type(searchInput, product);
        try {
            click(searchButton);
        } catch (Exception e) {
            visible(searchInput).submit();
        }
        return new SearchResultsPage(driver);
    }
}
