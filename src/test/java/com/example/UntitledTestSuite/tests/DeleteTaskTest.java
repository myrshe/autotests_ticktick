package com.example.UntitledTestSuite.tests;

import com.example.UntitledTestSuite.models.TaskData;
import com.example.UntitledTestSuite.reader.TestDataLoader;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import java.util.Collection;

@RunWith(Parameterized.class)
public class DeleteTaskTest extends AuthBase {

    private TaskData task;

    public DeleteTaskTest(TaskData task) {
        this.task = task;
    }

    @Parameterized.Parameters
    public static Collection<TaskData> data() throws Exception {
        return TestDataLoader.loadTasksFromXml("tasks.xml");
    }

    @Test
    public void testDeleteTask() {

        app.task().openTaskInput();
        app.task().enterTaskData(task);
        app.task().submitTask();

        TaskData created = app.task().getTaskByTitle(task.getTitle());
        Assert.assertEquals(task, created);

        app.task().deleteTask(task.getTitle());

        Assert.assertFalse(app.task().isTaskPresent(task.getTitle()));
    }
}