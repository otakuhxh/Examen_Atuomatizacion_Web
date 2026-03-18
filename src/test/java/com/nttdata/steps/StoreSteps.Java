package com.nttdata.steps;

import com.nttdata.core.DriverManager;
import com.nttdata.page.StorePage;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class StoreSteps {
    private WebDriver driver;

    public StoreSteps(WebDriver driver) {
        this.driver = driver;
    }

    public void navegarACategoria(String categoria, String subcategoria) {
        // Intenta navegar a la categoría principal
        try {
            WebElement catElement = DriverManager.getWait()
                    .until(ExpectedConditions.elementToBeClickable(StorePage.clothesCategory));
            DriverManager.scrollToElement(catElement);
            catElement.click();

            // Esperar y hacer clic en subcategoría
            WebElement subcatElement = DriverManager.getWait()
                    .until(ExpectedConditions.elementToBeClickable(StorePage.menSubcategory));
            DriverManager.scrollToElement(subcatElement);
            subcatElement.click();
        } catch (Exception e) {
            throw new RuntimeException("No se pudo navegar a la categoría: " + categoria, e);
        }
    }

    public void agregarProductoAlCarrito(int unidades) {
        // Hacer clic en el primer producto
        WebElement firstProduct = DriverManager.getWait()
                .until(ExpectedConditions.elementToBeClickable(StorePage.firstProduct));
        DriverManager.scrollToElement(firstProduct);
        firstProduct.click();

        // Establecer cantidad
        WebElement quantityInput = DriverManager.getWait()
                .until(ExpectedConditions.visibilityOfElementLocated(StorePage.quantityInput));
        quantityInput.clear();
        quantityInput.sendKeys(String.valueOf(unidades));

        // Agregar al carrito
        WebElement addButton = driver.findElement(StorePage.addToCartButton);
        DriverManager.scrollToElement(addButton);
        addButton.click();

        DriverManager.esperaMilisegundos(3000);
    }

    public void validarPopupConfirmacion() {
        WebElement popup = DriverManager.getWait()
                .until(ExpectedConditions.visibilityOfElementLocated(StorePage.cartPopup));
        Assertions.assertTrue(popup.isDisplayed(), "El popup del carrito no se mostró");
        DriverManager.screenShot();
    }

    public void validarTotalPopup() {
        WebElement productPriceElement = driver.findElement(StorePage.popupProductPrice);
        WebElement totalPriceElement = driver.findElement(StorePage.popupTotalPrice);

        String priceText = productPriceElement.getText().replace("$", "").replace(",", "");
        String totalText = totalPriceElement.getText().replace("$", "").replace(",", "");

        double price = Double.parseDouble(priceText);
        double total = Double.parseDouble(totalText);

        Assertions.assertEquals(price * 2, total, 0.01,
                "El total calculado en el popup es incorrecto");
    }

    public void finalizarCompra() {
        WebElement checkoutBtn = DriverManager.getWait()
                .until(ExpectedConditions.elementToBeClickable(StorePage.checkoutButton));
        checkoutBtn.click();
        DriverManager.esperaMilisegundos(2000);
    }

    public void validarTituloCarrito() {
        WebElement title = DriverManager.getWait()
                .until(ExpectedConditions.visibilityOfElementLocated(StorePage.cartTitle));
        Assertions.assertTrue(title.getText().contains("CARRITO"),
                "El título de la página del carrito no es el esperado");
        DriverManager.screenShot();
    }

    public void validarTotalCarrito() {
        // Vuelve a calcular el total en la página del carrito
        WebElement totalElement = driver.findElement(StorePage.cartTotalValue);
        String totalText = totalElement.getText().replace("$", "").replace(",", "");

        // Suma de productos individuales
        double sumaProductos = 0;
        for (WebElement item : driver.findElements(StorePage.cartProducts)) {
            String priceText = item.findElement(By.cssSelector(".price")).getText()
                    .replace("$", "").replace(",", "");
            sumaProductos += Double.parseDouble(priceText);
        }

        double totalCarrito = Double.parseDouble(totalText);
        Assertions.assertEquals(sumaProductos, totalCarrito, 0.01,
                "El total en la página del carrito no coincide con la suma de productos");
    }
}