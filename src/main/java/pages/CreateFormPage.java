package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.MethodHandles;

public class CreateFormPage {

    private WebDriver driver;
    private MethodHandles mh;

    private By formNameField = By.id("form-name");
    private By addTextFieldBtn = By.xpath("//button[contains(text(),'Add Text Field')]");
    private By mandatoryToggle = By.xpath("//label[contains(text(),'Mandatory')]/../input");
    private By saveBtn = By.xpath("//button[contains(text(),'Save')]");
    private By submitBtn = By.xpath("//button[contains(text(),'Submit')]");
    private By mandatoryErrorMsg = By.xpath("//*[contains(text(),'required')]");

    public CreateFormPage(WebDriver driver) {
        this.driver = driver;
        mh = new MethodHandles(driver);
    }

    public void setFormName(String name) {
        mh.type(formNameField, name);
    }

    public void addMandatoryField() {
        mh.click(addTextFieldBtn);
        mh.click(mandatoryToggle);
    }

    public void saveForm() {
        mh.click(saveBtn);
    }

    public void submitForm() {
        mh.click(submitBtn);
    }

    public boolean mandatoryErrorVisible() {
        return driver.findElement(mandatoryErrorMsg).isDisplayed();
    }
}
