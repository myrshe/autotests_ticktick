package com.example.UntitledTestSuite.models;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;

import java.util.UUID;

@XmlAccessorType(XmlAccessType.FIELD)
public class TaskData {

    @XmlElement
    private String title;

    @XmlElement
    private boolean done;

    public TaskData() {}

    public TaskData(String title, boolean done) {
        this.title = title;
        this.done = done;
    }

    public static TaskData createRandom() {
        String uniqueId = UUID.randomUUID().toString().substring(0, 8);

        return new TaskData(
                "Test_" + uniqueId,
                false
        );
    }

    public String getTitle() {
        return title;
    }

    public boolean isDone() {
        return done;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        TaskData taskData = (TaskData) o;

        if (done != taskData.done) return false;
        return title != null ? title.equals(taskData.title) : taskData.title == null;
    }

    @Override
    public int hashCode() {
        int result = title != null ? title.hashCode() : 0;
        result = 31 * result + (done ? 1 : 0);
        return result;
    }
}