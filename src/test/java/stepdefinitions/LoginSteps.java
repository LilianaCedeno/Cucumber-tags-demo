package stepdefinitions;    

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class LoginSteps {

    @Given("el usuario ingresa su nombre de usuario {string}")
    public void ingresarUsuario(String usuario) {
        System.out.println("Usuario: " + usuario);
    }

    @And("su contrasena {string}")
    public void ingresarContrasena(String contrasena) {
        System.out.println("Contrasena: " + contrasena);
    }

    @Then("el sistema lo deja acceder al sistema")
    public void accesoExitoso() {
        System.out.println("Acceso exitoso ");
    }

    @Then("el sistema muestra un mensaje de error")
    public void accesoFallido() {
        System.out.println("Acceso denegado ");
    }

    // Escenario: Campos obligatorios
    @Then("el sistema muestra un mensaje de campos obligatorios")
    public void mensajeCamposObligatorios() {
        System.out.println("Campos obligatorios ⚠️");
    }

}
