package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends BasePage
{

    public LoginPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }
        @FindBy(id="loginusername")
        private WebElement usuario;
        @FindBy(id ="loginpassword" )
            private WebElement pass;
        @FindBy(xpath = "//button[@onclick='logIn()']" )
                private WebElement acceso;


      @Step("Logueandome en el sistema")
        public void loginSistema(String user, String password){
        usuario.sendKeys(user);
        pass.sendKeys(password);
        acceso.click();
         }

}
