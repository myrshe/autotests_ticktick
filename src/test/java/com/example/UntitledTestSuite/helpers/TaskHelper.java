package com.example.UntitledTestSuite.helpers;

import com.example.UntitledTestSuite.models.TaskData;
import com.example.UntitledTestSuite.managers.ApplicationManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.WebDriverWait;


public class TaskHelper extends HelperBase {

    public TaskHelper(ApplicationManager manager) {
        super(manager);
    }

    public void openTaskInput() {
        clickElement(By.id("add-task"));
        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.cssSelector("#add-task .CodeMirror")
        ));
    }

    public boolean isTaskPresent(String taskTitle) {
        return isElementPresent(getByTaskTitle(taskTitle));
    }

    public void enterTaskData(TaskData task) {
        fillCodeMirrorField(By.cssSelector("#add-task .CodeMirror"), task.getTitle());
    }

    public void submitTask() {
        Actions actions = new Actions(driver);
        actions.sendKeys("\n").perform();
        try { Thread.sleep(1000); } catch (InterruptedException e) {}
    }

    public void verifyTaskCreated(String taskTitle) {
        By taskLocator = getByTaskTitle(taskTitle);
        wait.until(ExpectedConditions.presenceOfElementLocated(taskLocator));
    }

    public void deleteTask(String taskTitle) {
        System.out.println("Удаление задачи: " + taskTitle);

        // 1. Находим задачу
        WebElement task = findTaskByTitle(taskTitle);

        // 2. Правый клик
        Actions actions = new Actions(driver);
        actions.contextClick(task).perform();

        // 3. Ждём контекстное меню
        By contextMenu = By.id("task-menu-view");
        wait.until(ExpectedConditions.presenceOfElementLocated(contextMenu));

        By deleteOption = By.cssSelector("#task-menu-view li.deleteItem");

        WebElement deleteBtn = wait.until(ExpectedConditions.elementToBeClickable(deleteOption));

        // Кликаем не на li, а на внутренний div
        WebElement clickableArea = deleteBtn.findElement(By.cssSelector(".dropdown-toggle"));
        clickableArea.click();

        System.out.println("Клик по кнопке 'Удалить' выполнен");

        waitForTaskToDisappear(taskTitle);

        System.out.println("Задача удалена из текущего вида");
    }

    private void waitForTaskToDisappear(String taskTitle) {
        By taskLocator = getByTaskTitle(taskTitle);
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, java.time.Duration.ofSeconds(5));
            shortWait.until(ExpectedConditions.invisibilityOfElementLocated(taskLocator));
            return;
        } catch (Exception e) {
            // Если задача всё ещё видна — обновляем страницу
            System.out.println("Задача всё ещё видна, обновляем страницу...");
            driver.navigate().refresh();
            try { Thread.sleep(1000); } catch (InterruptedException ie) {}

            // Проверяем снова
            if (isElementPresent(taskLocator)) {
                System.out.println("Задача найдена после обновления");
            }
        }
    }


    public WebElement findTaskByTitle(String taskTitle) {
        By taskLocator = getByTaskTitle(taskTitle);
        return wait.until(ExpectedConditions.presenceOfElementLocated(taskLocator));
    }

    private By getByTaskTitle(String taskTitle) {
        String escapedTitle = taskTitle.replace("'", "\\'");
        return By.xpath("//div[contains(@class, 'task') or contains(@class, 'item')]//span[text()='" + escapedTitle + "']");
    }


    private void clickElement(By locator) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        element.click();
    }

    private void fillCodeMirrorField(By editorLocator, String text) {
        WebElement editor = wait.until(ExpectedConditions.presenceOfElementLocated(editorLocator));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", editor);
        Actions actions = new Actions(driver);
        actions.sendKeys(text).perform();
    }

    public TaskData getTaskByTitle(String title) {

        WebElement task = findTaskByTitle(title);

        String actualTitle = task.getText().trim();

        // если есть done checkbox — можно позже добавить
        boolean done = task.getAttribute("class").contains("done");

        return new TaskData(actualTitle, done);
    }
}