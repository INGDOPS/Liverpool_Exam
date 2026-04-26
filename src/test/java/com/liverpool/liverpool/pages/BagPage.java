package com.liverpool.liverpool.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class BagPage extends BasePage {
    private final By bagItems = By.cssSelector(".m-product__card, .cart-item, [class*='product'], [data-testid*='cart']");
    private final By buyNowButton = By.xpath("//button[contains(.,'Comprar ahora') or contains(.,'Continuar compra') or contains(.,'Finalizar compra')]");
    private final By emptyBagMessage = By.xpath("//*[contains(translate(.,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'bolsa está vacía') or contains(translate(.,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'carrito vacío')]");

    public BagPage(WebDriver driver) { super(driver); }

    public BagPage validateBagHasProducts() {
        Assert.assertTrue(isDisplayed(bagItems, 20), "La bolsa debe contener productos agregados.");
        return this;
    }

    public CheckoutPage buyNow() {
        scrollIntoView(buyNowButton);
        click(buyNowButton);
        return new CheckoutPage(driver);
    }

    public boolean isEmptyBagDisplayed() {
        return isDisplayed(emptyBagMessage, 10);
    }
}
