package pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class SearchProductPage extends BasePage {


    public  SearchProductPage(WebDriver driver) {
      super(driver);
        PageFactory.initElements(driver, this);
    }

    public  ProductPage clickProduct(String product) {
        click(By.xpath("//a[contains(text(),'" + product + "')]"));
        return new ProductPage(driver);

    }
}
