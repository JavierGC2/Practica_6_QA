package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import org.testng.Assert;
import org.testng.annotations.Test;

public class CasosInterfazTest extends BaseTest {

    // =====================================================
    // CASO 1
    // Validar logo visible
    // =====================================================

    @Test
    public void validarLogoVisible() {

        WebElement logo = driver.findElement(By.className("login_logo"));
        pausa(2);
        Assert.assertTrue(logo.isDisplayed());
    }

    // ====================================================
    // Caso 2
    // Validar el campo de usuario
    // ====================================================
    @Test
    public void validarCampoUsuarioVisible() {

        WebElement usuarioCampo = driver.findElement(By.id("user-name"));
        pausa(2);
        Assert.assertTrue(usuarioCampo.isDisplayed());
    }

    // ====================================================
    // Caso 3
    // Validar el campo de password
    // ====================================================
    @Test
    public void validarCampoPasswordVisible() {

        WebElement passwordCampo = driver.findElement(By.id("password"));
        pausa(2);
        Assert.assertTrue(passwordCampo.isDisplayed());
    }

    // ====================================================
    // Caso 4
    // Validar el boton de login
    // ====================================================
    @Test
    public void validarBotonLoginVisible() {

        WebElement boton = driver.findElement(By.id("login-button"));
        pausa(2);
        Assert.assertTrue(boton.isDisplayed());
    }
}