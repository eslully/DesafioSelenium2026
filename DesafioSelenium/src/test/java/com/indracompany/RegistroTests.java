package com.indracompany;

import org.junit.Test;

import com.indracompany.pages.BaseTest;
import com.indracompany.pages.HomePage;
import com.indracompany.pages.LoginPage;
import com.indracompany.pages.RegistroPage;

public class RegistroTests extends BaseTest {
    private HomePage homePage;
    private LoginPage loginPage;
    private RegistroPage registroPage;

    @Test
    public void limpiarCamposRegistro() throws InterruptedException {
        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);
        registroPage = new RegistroPage(driver);

        // Nos logueamos y vamos a Registrar
        loginPage.realizarLogin("admin", "123456");
        Thread.sleep(1000);
        homePage.clickarBotonRegistrar();

        // Rellenamos todos los campos
        registroPage.rellenarCamposRegistro("Mascota Test",
                "Dueño Test",
                "Cachorro",
                "9 meses",
                "Test de borrado de campos",
                true);
        Thread.sleep(3000);

        // Pulsamos boton de limpiar campos
        registroPage.clickarBotonLimpiar();
        Thread.sleep(3000);

        // Asserts - Verificamos campos vacios
        registroPage.verificarCamposVacios();

    }

    @Test
    public void verificarCamposObligatorios() throws InterruptedException {
        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);
        registroPage = new RegistroPage(driver);

        // Nos logueamos y vamos a Registrar
        loginPage.realizarLogin("admin", "123456");
        Thread.sleep(1000);
        homePage.clickarBotonRegistrar();

        // 1. Verificamos Nombre Mascota Obligatorio
        registroPage.rellenarCamposRegistro("",
                "Ernesto",
                "Cachorro",
                "9 años",
                "Test de campos obligatorios",
                true);
        Thread.sleep(1000);
        registroPage.clickarBotonGuardar();
        Thread.sleep(1000);
        registroPage.verificarMensajeAlerta();

        // Vaciamos campos para siguiente campo obligatorio
        registroPage.clickarBotonLimpiar();


        // 2. Verificamos Nombre Dueño Obligatorio
        registroPage.rellenarCamposRegistro("Don Labrador",
                "",
                "Cachorro",
                "9 años",
                "Test de campos obligatorios",
                true);
        Thread.sleep(1000);
        registroPage.clickarBotonGuardar();
        Thread.sleep(1000);
        registroPage.verificarMensajeAlerta();
        // Vaciamos campos
        registroPage.clickarBotonLimpiar();


        // 3.Verificamos Especie Obligatorio
        registroPage.rellenarCamposRegistro("Don Labrador",
                "Ernesto",
                "",
                "9 años",
                "Test de campos obligatorios",
                true);
        Thread.sleep(1000);
        registroPage.clickarBotonGuardar();
        Thread.sleep(1000);
        registroPage.verificarMensajeAlerta();

    }

    
    @Test
    public void registrarMascotaCorrectamente() throws InterruptedException {
        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);
        registroPage = new RegistroPage(driver);

        // Nos logueamos y vamos a Registrar
        loginPage.realizarLogin("admin", "123456");
        Thread.sleep(1000);
        homePage.clickarBotonRegistrar();

        // Rellenamos todos los campos
        registroPage.rellenarCamposRegistro("Don Labrador",
                "Ernesto",
                "Cachorro",
                "9 años",
                "Es un perro amoroso y cariñoso",
                true);
        Thread.sleep(1000);
        

        // Pulsamos boton de limpiar campos
        registroPage.clickarBotonGuardar();
        Thread.sleep(1000);

        // Asserts - Verificamos registro correcto
        registroPage.verificarRegistro("Don Labrador", "Ernesto", "Cachorro");

    }

}
