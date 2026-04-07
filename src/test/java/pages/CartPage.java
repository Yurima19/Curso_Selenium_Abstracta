package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CartPage extends BasePage {

    public CartPage(WebDriver driver) {
       super(driver);
       PageFactory.initElements(driver, this);

    }
    @FindBy(css = "button.btn-success")
            private WebElement realizarPedidoButton;


          public void realizarPedido() {
              realizarPedidoButton.click();


    }

          public boolean productoEnCarro(String producto) {
          By product = By.xpath("//td[normalize-space()='" + producto + "']");
          return wait.until(ExpectedConditions.visibilityOfElementLocated(product)).isDisplayed();
      }

    }

