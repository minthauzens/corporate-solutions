package lv.home.project.task.service;

import java.util.List;
import java.util.Optional;

import lv.home.project.task.model.Task;

public interface TaskService {

    public List<Task> getAllTasks();
    public Optional<Task> getTask(Long id);
    public Task saveTask(Task newTask);
    public Task updateTask(Task newTask, Long id);
    public void deleteTask(Long id);
}
