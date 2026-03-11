package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;


public class ProductPage extends BasePage{

    By addToCart = By.xpath("//a[text()='Add to cart']");
    By productSelecion = By.cssSelector(".name");

public ProductPage(WebDriver driver) {
    super(driver);
    PageFactory.initElements(driver,this);
    }

@Step("Obtengo el nombre del producto")
    public String getproductName(){
      return getText(productSelecion);
            }

@Step("Añado el producto al carrito")
    public void addToCart()
    {
        click(addToCart);

    }
}
