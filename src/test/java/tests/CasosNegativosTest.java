package tests;

// Importa la clase base con la configuración principal
import base.BaseTest;

// Importaciones de Selenium
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

// Permite utilizar esperas explícitas
import org.openqa.selenium.support.ui.ExpectedConditions;

// Importaciones de TestNG
import org.testng.Assert;
import org.testng.annotations.Test;

// Clase que contiene los casos negativos
public class CasosNegativosTest extends BaseTest {

    // =====================================================
    // CASO NEGATIVO 1
    // Validar login con usuario incorrecto
    // =====================================================

    @Test
    public void loginIncorrecto() {

        // Ingresa un usuario inválido
        driver.findElement(By.id("user-name"))
                .sendKeys("usuarioIncorrecto");

        pausa(2);

        // Ingresa una contraseña cualquiera
        driver.findElement(By.id("password"))
                .sendKeys("123456");

        pausa(2);

        // Hace clic en login
        driver.findElement(By.id("login-button"))
                .click();

        pausa(2);

        // Espera hasta que aparezca el mensaje de error
        WebElement error = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("h3[data-test='error']")));

        // Valida que el mensaje de error sea visible
        Assert.assertTrue(error.isDisplayed());
    }

    // =====================================================
    // CASO NEGATIVO 2
    // Validar login con contraseña incorrecta
    // =====================================================

    @Test
    public void passwordIncorrecta() {

        // Ingresa un usuario válido
        driver.findElement(By.id("user-name"))
                .sendKeys(usuario);

        pausa(2);

        // Ingresa una contraseña incorrecta
        driver.findElement(By.id("password"))
                .sendKeys("claveIncorrecta");

        pausa(2);

        // Hace clic en login
        driver.findElement(By.id("login-button"))
                .click();

        pausa(2);

        // Espera hasta que aparezca el mensaje de error
        WebElement error = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("h3[data-test='error']")));

        // Valida que el mensaje de error esté visible
        Assert.assertTrue(error.isDisplayed());
    }

    // =====================================================
    // CASO NEGATIVO 3
    // Validar que la URL actual no sea incorrecta
    // =====================================================

    @Test
    public void validarURLIncorrecta() {

        // URL incorrecta usada para comparación
        String urlIncorrecta = "https://google.com";

        pausa(2);

        // Valida que la URL actual NO sea la incorrecta
        Assert.assertNotEquals(driver.getCurrentUrl(), urlIncorrecta);

        pausa(2);
    }

    // =====================================================
    // CASO NEGATIVO 4
    // Validar que un elemento inexistente no aparezca
    // =====================================================

    @Test
    public void validarElementoInexistente() {

        pausa(2);

        // Busca un elemento falso dentro de la página
        boolean existe = driver.findElements(By.id("elementoFake")).size() > 0;

        pausa(2);

        // Valida que el elemento NO exista
        Assert.assertFalse(existe);
    }
}