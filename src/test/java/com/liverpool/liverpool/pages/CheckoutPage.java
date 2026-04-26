package com.liverpool.liverpool.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class CheckoutPage extends BasePage {
    private final By checkoutMarker = By.xpath("//*[contains(.,'Iniciar sesión') or contains(.,'Entrega') or contains(.,'Pago') or contains(.,'Comprar')]");

    public CheckoutPage(WebDriver driver) { super(driver); }

    public CheckoutPage validateCheckoutStarted() {
        Assert.assertTrue(isDisplayed(checkoutMarker, 20),
                "Después de Comprar ahora debe iniciar checkout o solicitar sesión/datos de compra.");
        return this;
    }
}
