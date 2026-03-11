package Scripts;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.ContactoPage;
import pages.HomePage;

import java.time.Duration;

public class EnviarMensajeContacto {
    WebDriver driver;



    @BeforeMethod
    public void setUp()
    {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.demoblaze.com/index.html");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            }

@Test
            public void enviarMensaje(){
                HomePage homePage = new HomePage(driver);
                homePage.clickContacto();
                ContactoPage contactoPage = new ContactoPage(driver);
                contactoPage.nuevoMensaje("aa@gmail.com","Aida","Este mensaje como parte de la prueba");
                WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));
                Alert alert= wait.until(ExpectedConditions.alertIsPresent());
                String messageAlerta = alert.getText();
                System.out.println(messageAlerta);
                Assert.assertEquals(messageAlerta, "Thanks for the message!!");
                 alert.accept();
            }

            @AfterMethod
        public void tearDown()
        {
                driver.quit();
        }
        }











