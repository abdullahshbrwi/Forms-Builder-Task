package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.MethodHandles;

public class FormsPage {

    private WebDriver driver;
    private MethodHandles mh;

    private By formsMenu = By.xpath("//a[contains(@href,'forms')]");
    private By createFormBtn = By.xpath("//button[contains(text(),'Create Form')]");

    public FormsPage(WebDriver driver) {
        this.driver = driver;
        mh = new MethodHandles(driver);
    }

    public void openForms() {
        mh.click(formsMenu);
    }

    public void clickCreateForm() {
        mh.click(createFormBtn);
    }
}
