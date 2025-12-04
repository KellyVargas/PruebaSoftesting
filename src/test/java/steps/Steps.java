package steps;

import config.Configuration;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;
import pages.RegistrationInfo;
import pages.RegistrationPage;

public class Steps {
    private WebDriver driver;
    private RegistrationPage registrationPage;
    private final RegistrationInfo data = new RegistrationInfo();
    private final String URL = "https://qa-practice.netlify.app/bugs-form";

    @Given("el automatizador tiene el navegador abierto en el formulario de registro")
    public void elAspiranteTieneElNavegadorAbiertoEnElFormularioDeRegistro() {
        driver = Configuration.initializeDriver();
        driver.get(URL);
        registrationPage = new RegistrationPage(driver);
    }

    @When("el automatizador ingresa todos los datos obligatorios")
    public void elAspiranteIngresaTodosLosDatosObligatorios() {

        registrationPage.enterFirstName(data.getFirstName());
        registrationPage.enterLastName(data.getLastName());
        registrationPage.enterPhoneNumber(data.getPhoneNumber());
        registrationPage.selectCountry(data.getCountry());
        registrationPage.enterEmail(data.getEmail());
        registrationPage.enterPassword(data.getPassword());
    }

    @And("hace clic en el botón de registro")
    public void haceClicEnElBotonDeRegistro() {
        registrationPage.clickRegister();
    }

    @Then("el sistema debe mostrar un mensaje de confirmación")
    public void elSistemaDebeMostrarUnMensajeDeConfirmacion() throws InterruptedException {
     registrationPage.getMessage();
    }
}
