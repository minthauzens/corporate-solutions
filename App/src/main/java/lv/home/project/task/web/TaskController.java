package lv.home.project.task.web;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.IanaLinkRelations;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import lv.home.project.task.exception.TaskNotFoundException;
import lv.home.project.task.model.Task;
import lv.home.project.task.service.TaskService;

@RestController
public class TaskController {
    
    private final TaskService taskService;
    private final TaskModelAssembler taskModelAssembler;

    TaskController(TaskService taskService, TaskModelAssembler taskModelAssembler) {
        this.taskService = taskService;
        this.taskModelAssembler = taskModelAssembler;
    }

    @GetMapping("/tasks")
    CollectionModel<EntityModel<Task>> getAllTasks() {
        List<EntityModel<Task>> tasks = this.taskService.getAllTasks().stream()
            .map(this.taskModelAssembler::toModel)
            .collect(Collectors.toList());

        return CollectionModel.of(tasks,
            linkTo(methodOn(TaskController.class).getAllTasks()).withSelfRel());
    }

    @GetMapping("/tasks/${id}")
    ResponseEntity<EntityModel<Task>> getTaskById(@PathVariable Long id) {
        Task task = this.taskService.getTask(id)
            .orElseThrow(() -> new TaskNotFoundException(id));

        return ResponseEntity
            .ok()
            .body(this.taskModelAssembler.toModel(task));
    }

    @PostMapping("/tasks")
    ResponseEntity<EntityModel<Task>> newTask(@RequestBody Task newTask) {
        EntityModel<Task> taskModel = this.taskModelAssembler.toModel(this.taskService.saveTask(newTask));

        return ResponseEntity
            .created(taskModel.getRequiredLink(IanaLinkRelations.SELF).toUri())
            .body(taskModel);
    }

    @PutMapping("/tasks/{id}")
    ResponseEntity<EntityModel<Task>> replaceTask(@RequestBody Task newTask, @PathVariable Long id) {
        Task updatedTask = this.taskService.updateTask(newTask, id);
        EntityModel<Task> taskModel = this.taskModelAssembler.toModel(updatedTask);

        return ResponseEntity
            .created(taskModel.getRequiredLink(IanaLinkRelations.SELF).toUri())
            .body(taskModel);
    }

    @DeleteMapping("/tasks/{id}")
    ResponseEntity<?> deleteTask(@PathVariable Long id) {
        this.taskService.deleteTask(id);

        return ResponseEntity.noContent().build();
    }
}
