package tests;

// Importa la clase base con la configuración principal
import base.BaseTest;

// Importaciones de Selenium
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

// Permite utilizar esperas explícitas
import org.openqa.selenium.support.ui.ExpectedConditions;

import org.testng.Assert;
import org.testng.annotations.Test;

public class CasosNavegacionTest extends BaseTest {

    // =====================================================
    // CASO 1
    // Validar navegación al inventario
    // =====================================================

    @Test
    public void navegarInventario() {

        loginCorrecto();
        pausa(2);
        Assert.assertTrue(driver.getCurrentUrl()
                .contains("inventory"));
    }

    @Test
    public void navegarCarrito() {

        loginCorrecto();
        pausa(2);
        driver.findElement(By.className("shopping_cart_link"))
                .click();
        pausa(2);

        Assert.assertTrue(driver.getCurrentUrl()
                .contains("cart"));
    }

    // =====================================================
    // CASO 3
    // Validar navegación al detalle del producto
    // =====================================================

    @Test
    public void navegarDetalleProducto() {

        loginCorrecto();
        pausa(2);
        driver.findElement(By.id("item_4_title_link"))
                .click();
        pausa(2);
        Assert.assertTrue(driver.getCurrentUrl()
                .contains("inventory-item"));
    }

    // =====================================================
    // CASO 4
    // Validar navegación al menú lateral
    // =====================================================

    @Test
    public void navegarMenuLateral() {

        loginCorrecto();
        pausa(2);
        driver.findElement(By.id("react-burger-menu-btn"))
                .click();
        pausa(2);
        WebElement menu = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.className("bm-menu-wrap")));
        pausa(2);
        Assert.assertTrue(menu.isDisplayed());
    }
}