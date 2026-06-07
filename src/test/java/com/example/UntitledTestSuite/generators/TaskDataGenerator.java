package com.example.UntitledTestSuite.generators;

import com.example.UntitledTestSuite.models.TaskData;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Marshaller;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class TaskDataGenerator {

    public static void main(String[] args) throws Exception {
        int count = Integer.parseInt(args[0]); // сколько данных
        String file = args[1]; // файл

        List<TaskData> tasks = generateTasks(count);
        saveAsXml(tasks, file);

        System.out.println("сгенерировано " + count + " задач в " + file);
    }

    private static List<TaskData> generateTasks(int count) {
        List<TaskData> list = new ArrayList<>();
        Random rnd = new Random();

        for (int i = 0; i < count; i++) {
            String title = "Task_" + rnd.nextInt(100000);
            boolean done = false;

            list.add(new TaskData(title, done));
        }

        return list;
    }

    private static void saveAsXml(List<TaskData> tasks, String filePath) throws Exception {
        JAXBContext context = JAXBContext.newInstance(TaskDataListWrapper.class);
        Marshaller marshaller = context.createMarshaller();

        marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);

        TaskDataListWrapper wrapper = new TaskDataListWrapper();
        wrapper.setTasks(tasks);

        marshaller.marshal(wrapper, new File(filePath));
    }
}