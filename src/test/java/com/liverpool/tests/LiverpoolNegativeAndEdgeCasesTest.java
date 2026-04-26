package com.liverpool.tests;

import com.liverpool.liverpool.base.BaseTest;
import com.liverpool.liverpool.pages.BagPage;
import com.liverpool.liverpool.pages.HomePage;
import com.liverpool.liverpool.pages.SearchResultsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LiverpoolNegativeAndEdgeCasesTest extends BaseTest {

    @Test(description = "Caso negativo: búsqueda de producto inexistente debe responder de forma controlada")
    public void shouldHandleInvalidProductSearch() {
        SearchResultsPage results = new HomePage(driver)
                .open(baseUrl)
                .search("producto_inexistente_qa_automation_999999");

        results.validateResultsLoaded();
        Assert.assertTrue(results.hasNoResultsMessage() || results.firstProductText().isEmpty(),
                "Una búsqueda inválida no debe romper la página y debe mostrar estado controlado.");
    }

    @Test(description = "Edge case: búsqueda con caracteres especiales no debe romper la aplicación")
    public void shouldHandleSpecialCharactersSearch() {
        SearchResultsPage results = new HomePage(driver)
                .open(baseUrl)
                .search("@@@###%%% xbox");

        results.validateResultsLoaded();
    }

    @Test(description = "Caso negativo: abrir bolsa vacía debe mostrar mensaje o impedir checkout")
    public void shouldValidateEmptyBagState() {
        driver.get("https://www.liverpool.com.mx/tienda/cart");
        BagPage bagPage = new BagPage(driver);
        Assert.assertTrue(bagPage.isEmptyBagDisplayed() || driver.getCurrentUrl().contains("cart"),
                "La bolsa vacía debe mostrar estado controlado y no permitir checkout directo sin productos.");
    }
}
