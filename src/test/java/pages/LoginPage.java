package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends BasePage
{

    public LoginPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }
        By usuario = By.id("loginusername");
        By pass = By.id("loginpassword");
        By acceder = By.xpath("//button[@onclick='logIn()']" );

      @Step("Logueandome en el sistema")
        public void loginSistema(String user, String password){
        find(usuario).sendKeys(user);
        find(pass).sendKeys(password);
        find(acceder).click();
         }

}
