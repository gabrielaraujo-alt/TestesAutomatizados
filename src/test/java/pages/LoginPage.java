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
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.Files;
import java.time.Duration;
import java.util.List;

public class LoginPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//button[contains(.,'Customer Login')]")
    private WebElement customerLoginBtn;

    @FindBy(xpath = "//button[contains(.,'Login')]")
    private WebElement loginBtn;

    public void loginCliente(String usuario) {

        driver.get("http://www.way2automation.com/angularjs-protractor/banking/#/login");

        wait.until(ExpectedConditions.elementToBeClickable(customerLoginBtn)).click();

        // espera qualquer select aparecer
        wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("select")));

        List<WebElement> selects = driver.findElements(By.tagName("select"));

        if (selects.isEmpty()) {
            saveDebug("no-select");
            throw new RuntimeException("Nenhum select encontrado");
        }

        WebElement selectEl = selects.get(0);
        new Select(selectEl).selectByVisibleText(usuario);

        wait.until(ExpectedConditions.elementToBeClickable(loginBtn)).click();
    }

    public boolean loginComSucesso() {
        try {
            return wait.until(d -> d.getPageSource().contains("Logout"));
        } catch (Exception e) {
            saveDebug("login-fail");
            return false;
        }
    }

    private void saveDebug(String name) {
        try {
            Path base = Paths.get("target");
            Files.createDirectories(base);
            Files.writeString(base.resolve("debug-" + name + ".html"), driver.getPageSource());
            File scr = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            FileHandler.copy(scr, base.resolve(name + ".png").toFile());
        } catch (Exception ignored) {}
    }
}