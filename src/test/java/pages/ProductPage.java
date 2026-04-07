package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class ProductPage extends BasePage{



public ProductPage(WebDriver driver) {
    super(driver);
    PageFactory.initElements(driver,this);
    }
    @FindBy(xpath ="//a[text()='Add to cart']" )
    private WebElement addToCart;
    @FindBy(css=".name")
    private WebElement productSelecion;

@Step("Obtengo el nombre del producto")
    public String getproductName(){

    return productSelecion.getText();
            }

@Step("Añado el producto al carrito")
    public void addToCart()
    {
        addToCart.click();

    }
}
