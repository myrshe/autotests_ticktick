package com.example.UntitledTestSuite.runners;

import com.example.UntitledTestSuite.managers.ApplicationManager;
import org.junit.AfterClass;
import org.junit.runner.RunWith;
import org.junit.runners.Suite;

/*
 * Запускает все тесты в одном экземпляре браузера
 */
@RunWith(Suite.class)
@Suite.SuiteClasses({
//        com.example.UntitledTestSuite.tests.LoginTest.class,
        com.example.UntitledTestSuite.tests.DeleteTaskTest.class,
        com.example.UntitledTestSuite.tests.AddTaskTest.class
})
public class AllTestsRunner {
    @AfterClass
    public static void tearDownAll() {
        System.out.println("\nЗавершение работы: браузер закрывается");
        ApplicationManager.tearDownInstance();
        System.out.println("Браузер закрыт");
    }
}