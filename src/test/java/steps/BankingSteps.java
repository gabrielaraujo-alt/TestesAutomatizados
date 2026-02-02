package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.junit.Assert;
import base.BaseTest;
import pages.AddCustomerPage;
import pages.LoginPage;
import org.openqa.selenium.WebDriver;

public class BankingSteps {

    private WebDriver driver;
    private AddCustomerPage addCustomer;
    private LoginPage loginPage;

    public BankingSteps(BaseTest baseTest) {
        this.driver = baseTest.driver;
    }

    @Given("que acesso o sistema bancário")
    public void acessarSistema() {
        driver.get("http://www.way2automation.com/angularjs-protractor/banking/#/login");
    }

    @When("cadastro um novo cliente")
    public void cadastroCliente() {
        addCustomer = new AddCustomerPage(driver);
        addCustomer.cadastrarCliente("Gabriel", "Araujo", "12345");
    }

    @When("realizo login com o cliente cadastrado")
    public void loginCliente() {
        loginPage = new LoginPage(driver);
        loginPage.loginCliente("Gabriel Araujo");
    }

    @Then("o login deve ser realizado com sucesso")
    public void validarLogin() {
        // sempre garante instância
        if (loginPage == null) {
            loginPage = new LoginPage(driver);
        }

        boolean resultado = loginPage.loginComSucesso();
        Assert.assertTrue("Login não foi bem-sucedido", resultado);
    }
}