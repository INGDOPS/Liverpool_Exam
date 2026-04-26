package com.liverpool.liverpool.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.List;

public class SearchResultsPage extends BasePage {
    private final By productCards = By.cssSelector(".m-product__card, .product-card, article, li[class*='product']");
    private final By emptyResultMessage = By.xpath("//*[contains(translate(.,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'no encontramos') or contains(translate(.,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'sin resultados')]");
    private final By productTitle = By.cssSelector("h1, h2, h3, .a-card-description, [class*='product'][class*='title']");

    public SearchResultsPage(WebDriver driver) { super(driver); }

    public SearchResultsPage validateResultsLoaded() {
        Assert.assertTrue(isDisplayed(productCards, 25) || isDisplayed(emptyResultMessage, 10),
                "La búsqueda debe mostrar productos o mensaje controlado de sin resultados.");
        return this;
    }

    public ProductDetailPage openFirstAvailableProduct() {
        List<WebElement> cards = visibles(productCards);
        Assert.assertFalse(cards.isEmpty(), "Debe existir al menos un producto para agregar a la bolsa.");
        cards.get(0).click();
        return new ProductDetailPage(driver);
    }

    public boolean hasNoResultsMessage() {
        return isDisplayed(emptyResultMessage, 10);
    }

    public String firstProductText() {
        List<WebElement> titles = driver.findElements(productTitle);
        return titles.isEmpty() ? "" : titles.get(0).getText().trim();
    }
}
