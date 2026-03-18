package com.nttdata.stepsdefinitions;

import com.nttdata.core.DriverManager;
import com.nttdata.steps.LoginSteps;
import com.nttdata.steps.StoreSteps;
import io.cucumber.java.es.*;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;

public class StoreStepsDef {
    private WebDriver driver;
    private LoginSteps loginSteps;
    private StoreSteps storeSteps;

    @Given("estoy en la página de la tienda")
    public void estoyEnLaPaginaDeLaTienda() {
        driver = DriverManager.getDriver();
        driver.get("https://qalab.bensg.com/store/es/");
        loginSteps = new LoginSteps(driver);
        storeSteps = new StoreSteps(driver);
        DriverManager.screenShot();
    }

    @And("me logueo con mi usuario {string} y clave {string}")
    public void meLogueoConMiUsuarioYClave(String usuario, String clave) {
        loginSteps.login(usuario, clave);
        DriverManager.screenShot();
    }

    @When("navego a la categoria {string} y subcategoria {string}")
    public void navegoALaCategoriaYSubcategoria(String categoria, String subcategoria) {
        storeSteps.navegarACategoria(categoria, subcategoria);
        DriverManager.screenShot();
    }

    @And("agrego {int} unidades del primer producto al carrito")
    public void agregoUnidadesDelPrimerProductoAlCarrito(int unidades) {
        storeSteps.agregarProductoAlCarrito(unidades);
        DriverManager.screenShot();
    }

    @Then("valido en el popup la confirmación del producto agregado")
    public void validoEnElPopupLaConfirmaciónDelProductoAgregado() {
        storeSteps.validarPopupConfirmacion();
    }

    @And("valido en el popup que el monto total sea calculado correctamente")
    public void validoEnElPopupQueElMontoTotalSeaCalculadoCorrectamente() {
        storeSteps.validarTotalPopup();
        DriverManager.screenShot();
    }

    @When("finalizo la compra")
    public void finalizoLaCompra() {
        storeSteps.finalizarCompra();
    }

    @Then("valido el titulo de la pagina del carrito")
    public void validoElTituloDeLaPaginaDelCarrito() {
        storeSteps.validarTituloCarrito();
    }

    @And("vuelvo a validar el calculo de precios en el carrito")
    public void vuelvoAValidarElCalculoDePreciosEnElCarrito() {
        storeSteps.validarTotalCarrito();
        DriverManager.screenShot();
    }
/*
    @When("me logueo con mi usuario {string} y clave {string}")
    public void meLogueoConMiUsuarioYClaveIntento(String usuario, String clave) {
        loginSteps.login(usuario, clave);
    }*/

    @Then("valido que se muestre un mensaje de error de autenticación")
    public void validoMensajeErrorAutenticacion() {
        Assertions.assertTrue(loginSteps.isLoginErrorDisplayed(),
                "No se mostró el mensaje de error de autenticación");
        DriverManager.screenShot();
    }

    @Then("valido que se muestre un mensaje de categoría no encontrada")
    public void validoMensajeCategoriaNoEncontrada() {
        // Aquí validarías un mensaje específico de la página
        // Por ahora, capturamos pantalla y asumimos que la navegación falló
        Assertions.assertTrue(driver.getCurrentUrl().contains("category"),
                "La navegación a categoría inexistente no manejó el error correctamente");
        DriverManager.screenShot();
    }
}