package com.liverpool.liverpool.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class ProductDetailPage extends BasePage {
    private final By addToBagButton = By.xpath("//button[contains(.,'Agregar a mi bolsa') or contains(.,'Agregar a bolsa') or contains(.,'Añadir')]");
    private final By sizeSelector = By.cssSelector("button[class*='size'], [data-testid*='size'], .a-product__size");
    private final By goToBagButton = By.xpath("//a[contains(.,'Ir a mi bolsa') or contains(.,'Ver bolsa')] | //button[contains(.,'Ir a mi bolsa') or contains(.,'Ver bolsa')]");
    private final By successMessage = By.xpath("//*[contains(.,'agregó') or contains(.,'agregado') or contains(.,'bolsa')]");

    public ProductDetailPage(WebDriver driver) { super(driver); }

    public ProductDetailPage selectSizeIfPresent() {
        if (isDisplayed(sizeSelector, 5)) click(sizeSelector);
        return this;
    }

    public ProductDetailPage addToBag() {
        scrollIntoView(addToBagButton);
        click(addToBagButton);
        Assert.assertTrue(isDisplayed(successMessage, 15) || isDisplayed(goToBagButton, 15),
                "Debe confirmarse que el producto fue agregado a la bolsa.");
        return this;
    }

    public BagPage goToBag() {
        if (isDisplayed(goToBagButton, 8)) {
            click(goToBagButton);
        } else {
            driver.get("https://www.liverpool.com.mx/tienda/cart");
        }
        return new BagPage(driver);
    }
}
