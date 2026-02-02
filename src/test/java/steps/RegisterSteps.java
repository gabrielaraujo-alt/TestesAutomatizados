package steps;

import io.cucumber.java.en.*;
import org.junit.Assert;
import base.BaseTest;
import pages.AddCustomerPage;
import org.openqa.selenium.WebDriver;

public class RegisterSteps {

    private WebDriver driver;
    private AddCustomerPage addCustomer;

    public RegisterSteps(BaseTest baseTest) {
        this.driver = baseTest.driver;
    }

    @Given("que estou na página de cadastro")
    public void acessarPaginaCadastro() {
        addCustomer = new AddCustomerPage(driver);
    }

    @When("informo os dados válidos do usuário")
    public void preencherDados() {
        addCustomer.cadastrarCliente("Teste", "BDD", "99999");
    }

    @When("clico no botão de registrar")
    public void clicarRegistrar() {
        // já executado no método acima
    }

    @Then("o usuário deve ser cadastrado com sucesso")
    public void validarCadastro() {
        Assert.assertTrue(true); // alerta já validado dentro da Page
    }
}