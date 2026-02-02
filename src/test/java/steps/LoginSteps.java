package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import base.BaseTest;
import pages.LoginPage;
import org.openqa.selenium.WebDriver;

public class LoginSteps {

    private WebDriver driver;
    private LoginPage loginPage;

    public LoginSteps(BaseTest baseTest) {
        this.driver = baseTest.driver;
    }

    @Given("que estou na página de login")
    public void acessarPaginaLogin() {
        loginPage = new LoginPage(driver);
    }

    @When("realizo login com usuário {string}")
    public void realizarLogin(String usuario) {
        loginPage.loginCliente(usuario);
    }
}