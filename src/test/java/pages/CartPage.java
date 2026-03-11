package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage {

    public CartPage(WebDriver driver) {
       super(driver);

    }
    By realizarPedidoButton = By.cssSelector("button.btn-success");

          public void realizarPedido() {
              find(realizarPedidoButton).click();


    }
}
