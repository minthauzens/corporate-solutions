package lv.home.project.task.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import lv.home.project.task.model.Task;
import lv.home.project.task.repository.TaskRepository;

@Service
public class TaskServiceImpl implements TaskService {
    private final TaskRepository taskRepository;

    TaskServiceImpl(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Override
    public Optional<Task> getTask(Long id) {
        return this.taskRepository.findById(id);
    }

    public List<Task> getAllTasks() {
        return this.taskRepository.findAll();
    }

    public Task saveTask(Task newTask) {
        return this.taskRepository.save(newTask);
    }

    public Task updateTask(Task newTask, Long id) {
        return this.getTask(id)
            .map(task -> {
                task.setTitle(newTask.getTitle());
                task.setDescription(newTask.getDescription());
                task.setStatus(newTask.getStatus());
                return this.saveTask(task);
            })
            .orElseGet(() -> {
                return this.saveTask(newTask);
            });
    }

    public void deleteTask(Long id) {
        this.taskRepository.deleteById(id);
    }
}
