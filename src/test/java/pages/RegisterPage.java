package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.Files;
import java.time.Duration;

public class RegisterPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//button[contains(normalize-space(.), 'Add Customer')]")
    private WebElement addCustomerBtn;

    @FindBy(css = "input[ng-model='fName']")
    private WebElement firstName;

    @FindBy(css = "input[ng-model='lName']")
    private WebElement lastName;

    @FindBy(css = "input[ng-model='postCd']")
    private WebElement postCode;

    @FindBy(xpath = "//form//button[contains(normalize-space(.), 'Add Customer') or contains(normalize-space(.), 'Submit') or contains(normalize-space(.), 'Register')]")
    private WebElement submitBtn;

    public void preencherFormulario(String nome, String sobrenome) {
        driver.get("http://www.way2automation.com/angularjs-protractor/banking/#/manager");
        wait.until(ExpectedConditions.elementToBeClickable(addCustomerBtn)).click();
        wait.until(ExpectedConditions.visibilityOf(firstName)).clear();
        firstName.sendKeys(nome);
        lastName.clear();
        lastName.sendKeys(sobrenome);
        postCode.clear();
        postCode.sendKeys("12345");
        
    }

    public void clicarBotaoRegistrar() {
        wait.until(ExpectedConditions.elementToBeClickable(submitBtn)).click();

        try {
            wait.until(ExpectedConditions.or(
                ExpectedConditions.alertIsPresent(),
                ExpectedConditions.presenceOfElementLocated(By.xpath("//*[contains(normalize-space(.),'Customer added successfully')]")),
                ExpectedConditions.presenceOfElementLocated(By.xpath("//*[contains(translate(.,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'cliente adicionado')]"))
            ));
        } catch (Exception e) {
            salvarDebug("register-no-confirm");
            throw new RuntimeException("Confirmação de cadastro NÃO encontrada (ver target/debug-register-no-confirm.html / .png)", e);
        }

        try {
            driver.switchTo().alert().accept();
        } catch (Exception ignored) { }
    }

    public void salvarDebug(String name) {
        try {
            Path base = Paths.get("target");
            Files.createDirectories(base);
            Files.writeString(base.resolve("debug-" + name + ".html"), driver.getPageSource());
            File scr = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            FileHandler.copy(scr, base.resolve(name + ".png").toFile());
        } catch (Exception ignored) { }
    }
}