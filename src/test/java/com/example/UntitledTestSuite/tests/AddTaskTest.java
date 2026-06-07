package com.example.UntitledTestSuite.tests;

import com.example.UntitledTestSuite.models.TaskData;
import com.example.UntitledTestSuite.reader.TestDataLoader;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import java.util.Collection;

@RunWith(Parameterized.class)
public class AddTaskTest extends AuthBase {

    private TaskData task;

    public AddTaskTest(TaskData task) {
        this.task = task;
    }

    @Parameterized.Parameters
    public static Collection<TaskData> data() throws Exception {
        return TestDataLoader.loadTasksFromXml("tasks.xml");
    }

    @Test
    public void testCreateTask() {

        app.task().openTaskInput();
        app.task().enterTaskData(task);
        app.task().submitTask();

        TaskData created = app.task().getTaskByTitle(task.getTitle());
        Assert.assertEquals(task, created);
    }
}