package action;

import org.openqa.selenium.WebElement;

import base.BaseClass;

public class ActionDriver extends BaseClass {

    public static String fetchTitle() {

        return driver.getTitle();
    }

    public static String fetchText(WebElement ele) {

        return ele.getText();
    }

    public static boolean enterData(
            WebElement ele,
            String data) {

        if (ele.isDisplayed()
                && ele.isEnabled()) {

            ele.sendKeys(data);

            return true;
        }

        return false;
    }

    public static boolean buttonAction(
            WebElement ele) {

        if (ele.isDisplayed()
                && ele.isEnabled()) {

            ele.click();

            return true;
        }

        return false;
    }
}