package Scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.HomePage;
import DataProvider.DataTest;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import org.openqa.selenium.Alert;
import org.testng.Assert;
// Validación de registro de usuarios existentes
public class RegisroUsuarioTest {
    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.get("https://www.demoblaze.com/index.html");
        driver.manage().window().maximize();
    }

    @Test
            (dataProvider = "usuarios", dataProviderClass = DataTest.class)
    public void registroUsuarioTest(String usuario, String pass) {
        HomePage home = new HomePage(driver);
        home.clickSignin();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("sign-username")));
        driver.findElement(By.id("sign-username")).sendKeys(usuario);
        driver.findElement(By.id("sign-password")).sendKeys(pass);
        By registroButton = By.xpath("//button[@onclick='register()']");
        driver.findElement(registroButton).click();

        // Capturar el mensaje de Alerta
        WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(10));
        Alert alert = wait2.until(ExpectedConditions.alertIsPresent());
        String messageAlerta = alert.getText();
        System.out.println(messageAlerta);

        //Valido que el mensaje de alerta sea el correcto
        Assert.assertEquals(messageAlerta, "Sign up successful.");
         alert.accept();

    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }


}

