package tests;

// Importa la clase base donde se encuentra la configuración principal
import base.BaseTest;

// Importaciones de Selenium
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

// Permite utilizar esperas explícitas
import org.openqa.selenium.support.ui.ExpectedConditions;

// Importaciones de TestNG
import org.testng.Assert;
import org.testng.annotations.Test;

// Clase que contiene los casos positivos
public class CasosPositivosTest extends BaseTest {

    // =====================================================
    // CASO POSITIVO 1
    // Verificar que el login sea exitoso
    // =====================================================

    @Test
    public void loginExitoso() {

        // Ejecuta el método de login correcto
        loginCorrecto();

        // Pausa para visualizar la acción
        pausa(2);

        // Espera hasta que el título Products sea visible
        WebElement productos = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.className("title")));

        pausa(2);

        // Valida que el texto mostrado sea "Products"
        Assert.assertEquals(productos.getText(), "Products");
    }

    // =====================================================
    // CASO POSITIVO 2
    // Agregar un producto al carrito
    // =====================================================

    @Test
    public void agregarProductoCarrito() {

        // Realiza login
        loginCorrecto();

        pausa(2);

        // Hace clic en el botón para agregar producto
        driver.findElement(By.id("add-to-cart-sauce-labs-backpack"))
                .click();

        pausa(2);

        // Obtiene el número mostrado en el carrito
        WebElement carrito = driver.findElement(By.className("shopping_cart_badge"));

        pausa(2);

        // Valida que el carrito tenga 1 producto agregado
        Assert.assertEquals(carrito.getText(), "1");
    }

    // =====================================================
    // CASO POSITIVO 3
    // Abrir detalle de un producto
    // =====================================================

    @Test
    public void abrirDetalleProducto() {

        // Realiza login
        loginCorrecto();

        pausa(2);

        // Hace clic sobre el producto
        driver.findElement(By.id("item_4_title_link"))
                .click();

        pausa(2);

        // Espera hasta que aparezca el detalle del producto
        WebElement detalle = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.className("inventory_details_name")));

        pausa(2);

        // Valida que el detalle del producto sea visible
        Assert.assertTrue(detalle.isDisplayed());
    }

    // =====================================================
    // CASO POSITIVO 4
    // Cerrar sesión correctamente
    // =====================================================

    @Test
    public void cerrarSesion() {

        // Realiza login
        loginCorrecto();

        pausa(2);

        // Abre el menú lateral
        driver.findElement(By.id("react-burger-menu-btn"))
                .click();

        pausa(2);

        // Espera hasta que el botón logout sea visible
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("logout_sidebar_link")));

        pausa(2);

        // Hace clic en logout
        driver.findElement(By.id("logout_sidebar_link"))
                .click();

        pausa(2);

        // Valida que la URL pertenezca nuevamente al sitio principal
        Assert.assertTrue(driver.getCurrentUrl()
                .contains("saucedemo"));
    }
}