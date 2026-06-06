package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import action.ActionDriver;
import base.BaseClass;

public class LoginPageClass extends BaseClass {

    @FindBy(name = "username")
    WebElement username;

    @FindBy(name = "password")
    WebElement password;

    @FindBy(xpath = "//button[@type='submit']")
    WebElement loginBtn;

    public LoginPageClass() {

        PageFactory.initElements(
                driver, this);
    }

    public boolean loginFunction(
            String uname,
            String pwd) {

        boolean s1 =
                ActionDriver.enterData(
                        username, uname);

        boolean s2 =
                ActionDriver.enterData(
                        password, pwd);

        if (s1 && s2) {

            return ActionDriver
                    .buttonAction(loginBtn);
        }

        return false;
    }
}