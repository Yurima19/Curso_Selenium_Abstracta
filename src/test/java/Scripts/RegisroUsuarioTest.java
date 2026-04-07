package Scripts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.HomePage;
import DataProvider.DataTest;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.Alert;
import org.testng.Assert;
import pages.RegistroPage;

import java.time.Duration;
import java.time.Instant;

// Validación de registro de usuarios existentes
public class RegisroUsuarioTest {
    WebDriver driver;
    WebDriverWait wait;
    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.get("https://www.demoblaze.com/index.html");
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test
            (dataProvider = "usuarios", dataProviderClass = DataTest.class)
    public void registroUsuarioTest(String usuario, String pass,String expetedMessage) {
        HomePage home = new HomePage(driver);
        RegistroPage registro = new RegistroPage(driver);
        home.clickSignin();
        registro.registroUsser(usuario, pass);



        // Capturar el mensaje de Alerta

        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        String messageAlerta = alert.getText();
        System.out.println(messageAlerta);

        //Valido que el mensaje de alerta sea el correcto ante diferentes casos
        Assert.assertEquals(messageAlerta, expetedMessage);
         alert.accept();

    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }


}

