package com.example.UntitledTestSuite.tests;

import com.example.UntitledTestSuite.config.Settings;
import com.example.UntitledTestSuite.models.AccountData;
import org.junit.Assert;
import org.junit.Test;

public class LoginTest extends TestBase {

    @Test
    public void loginWithValidData() {
        app.login().logout();

        AccountData user = new AccountData(
                Settings.getLogin(),
                Settings.getPassword()
        );

        app.login().login(user);

        Assert.assertTrue(
                app.login().isLoggedIn()
        );
    }

    @Test
    public void loginWithInvalidData() {

        app.login().logout();

        AccountData user = new AccountData(
                "wrong@mail.com",
                "wrongpass"
        );

        app.login().loginExpectingFailure(user);

        Assert.assertFalse(
                app.login().isLoggedIn()
        );
    }

//    @Test
//    public void logoutTest() {
//
//        AccountData user = new AccountData(
//                Settings.getLogin(),
//                Settings.getPassword()
//        );
//
//        app.login().login(user);
//
//        Assert.assertTrue(
//                app.login().isLoggedIn()
//        );
//
//        app.login().logout();
//
//        Assert.assertFalse(
//                app.login().isLoggedIn()
//        );
//    }

}