package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import constants.ConstantValues;
import pages.LoginPageClass;

public class LoginPageTestCase extends BaseClass {
        

    @Test
    public void loginTest() {

        setup("chrome");

        LoginPageClass lp =new LoginPageClass();
                

        boolean status =lp.loginFunction(ConstantValues.username, ConstantValues.password);
                
                                               
        Assert.assertTrue(status);

        teardown();
    }
}