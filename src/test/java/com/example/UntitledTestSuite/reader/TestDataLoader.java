package com.example.UntitledTestSuite.reader;

import com.example.UntitledTestSuite.generators.TaskDataListWrapper;
import com.example.UntitledTestSuite.models.TaskData;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Unmarshaller;

import java.io.File;
import java.util.List;

public class TestDataLoader {

    public static List<TaskData> loadTasksFromXml(String filePath) throws Exception {
        JAXBContext context = JAXBContext.newInstance(TaskDataListWrapper.class);
        Unmarshaller unmarshaller = context.createUnmarshaller();

        TaskDataListWrapper wrapper =
                (TaskDataListWrapper) unmarshaller.unmarshal(new File(filePath));

        return wrapper.getTasks();
    }
}