package Scripts;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.*;

import java.time.Duration;

public class RealizarPedidoTest {
    WebDriver driver;


        @BeforeMethod
        public void setUp(){

            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://www.demoblaze.com/index.html");
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        }


    @Test
    public void crearPedidoTest() {
        HomePage homePage = new HomePage(driver);
        homePage.clickPhones();
        SearchProductPage searchProduct = new SearchProductPage(driver);
        ProductPage productPage = searchProduct.clickProduct("Samsung galaxy s6");
        Assert.assertEquals(productPage.getproductName(), "Samsung galaxy s6");
        productPage.addToCart();
        homePage.clickCarro();
        CartPage cartPage = new CartPage(driver);
        cartPage.realizarPedido();
        PedidoPage pedidoPage = new PedidoPage(driver);
        pedidoPage.realizarPedido("Maria", "España", "Barcelona", "123456789", "Abril", "2026");
        Assert.assertTrue(pedidoPage.isAlertPresent());
        String texto = pedidoPage.compraTexto();
        System.out.println("Texto de compra:\n" + texto);

        Assert.assertTrue(texto.contains("Thank you for your purchase!"));
        Assert.assertTrue(texto.contains("Card Number: 123456789"));
        Assert.assertTrue(texto.contains("Name: Maria"));


    }

    @AfterMethod
    public void tearDown(){
        driver.quit();
    }
}
