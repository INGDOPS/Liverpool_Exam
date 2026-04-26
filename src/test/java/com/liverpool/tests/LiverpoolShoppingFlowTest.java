package com.liverpool.tests;

import com.liverpool.liverpool.base.BaseTest;
import com.liverpool.liverpool.pages.HomePage;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LiverpoolShoppingFlowTest extends BaseTest {

    @DataProvider(name = "productsRequiredByExam")
    public Object[][] productsRequiredByExam() {
        return new Object[][]{
                {"botas hombre"},
                {"mocasines hombre"},
                {"perfumes"},
                {"computadora lenovo"},
                {"pantalla sony"},
                {"xbox"}
        };
    }

    @Test(description = "Certifica navegación, búsqueda y agregado a bolsa para cada producto solicitado en el examen",
          dataProvider = "productsRequiredByExam")
    public void shouldSearchAndAddRequiredProductsToBag(String product) {
        new HomePage(driver)
                .open(baseUrl)
                .search(product)
                .validateResultsLoaded()
                .openFirstAvailableProduct()
                .selectSizeIfPresent()
                .addToBag()
                .goToBag()
                .validateBagHasProducts();
    }

    @Test(description = "Flujo end-to-end representativo: agrega producto y selecciona Comprar ahora")
    public void shouldAddProductAndStartCheckout() {
        new HomePage(driver)
                .open(baseUrl)
                .search("xbox")
                .validateResultsLoaded()
                .openFirstAvailableProduct()
                .addToBag()
                .goToBag()
                .validateBagHasProducts()
                .buyNow()
                .validateCheckoutStarted();
    }
}
