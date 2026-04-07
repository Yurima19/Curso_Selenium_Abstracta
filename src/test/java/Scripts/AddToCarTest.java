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
import pages.CartPage;
import pages.HomePage;
import pages.ProductPage;
import pages.SearchProductPage;

import java.time.Duration;






public class AddToCarTest {
    WebDriver driver;


    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.demoblaze.com/index.html");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }


    @Test
    public void agregarAlCarroTest() {
        HomePage homePage = new HomePage(driver);
        homePage.clickPhones();
        CartPage cartPage = new CartPage(driver);
        SearchProductPage searchProduct= new SearchProductPage(driver);
        ProductPage productPage = searchProduct.clickProduct("Samsung galaxy s6");
        Assert.assertEquals(productPage.getproductName(), "Samsung galaxy s6");
        productPage.addToCart();

        WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));
        Alert alert= wait.until(ExpectedConditions.alertIsPresent());
        String messageAlerta = alert.getText();
        System.out.println(messageAlerta);
        Assert.assertEquals(messageAlerta, "Product added");
        alert.accept();
        homePage.clickCarro();
        boolean existe =cartPage.productoEnCarro("Samsung galaxy s6");
        System.out.println("Producto en carro + existe:"+ existe);
        Assert.assertTrue(existe);



    }
    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}


