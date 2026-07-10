package com.taskflow.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProjectTest {

    @Test
    void getProgress_shouldReturnZero_whenNoTasks() {
        Project project = new Project("Test Project", "TEST");
        assertEquals(0.0, project.getProgress());
    }

    @Test
    void getProgress_shouldCalculateCorrectly_whenTasksExist() {
        Project project = new Project("Test Project", "TEST");
        project.setTaskCount(4);
        project.setCompletedTaskCount(2);
        assertEquals(50.0, project.getProgress());
    }

    @Test
    void getProgress_shouldReturnZero_whenNoCompletedTasks() {
        Project project = new Project("Test Project", "TEST");
        project.setTaskCount(5);
        project.setCompletedTaskCount(0);
        assertEquals(0.0, project.getProgress());
    }
}
