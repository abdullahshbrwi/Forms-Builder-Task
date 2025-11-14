package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.MethodHandles;

public class LoginPage {

    private WebDriver driver;
    private MethodHandles mh;

    private By emailField = By.id("email");
    private By passwordField = By.id("password");
    private By loginBtn = By.id("submit");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        mh = new MethodHandles(driver);
    }

    public void login(String email, String password) {
        mh.type(emailField, email);
        mh.type(passwordField, password);
        mh.click(loginBtn);
    }
}
