package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class AddCustomerPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public AddCustomerPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//button[contains(.,'Add Customer')]")
    private WebElement addCustomerBtn;

    @FindBy(css = "input[ng-model='fName']")
    private WebElement firstName;

    @FindBy(css = "input[ng-model='lName']")
    private WebElement lastName;

    @FindBy(css = "input[ng-model='postCd']")
    private WebElement postCode;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement submitBtn;

    public void cadastrarCliente(String nome, String sobrenome, String cep) {

        driver.get("http://www.way2automation.com/angularjs-protractor/banking/#/manager");

        wait.until(ExpectedConditions.elementToBeClickable(addCustomerBtn)).click();

        wait.until(ExpectedConditions.visibilityOf(firstName));

        firstName.clear();
        firstName.sendKeys(nome);

        lastName.clear();
        lastName.sendKeys(sobrenome);

        postCode.clear();
        postCode.sendKeys(cep);

        submitBtn.click();

        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();
    }
}