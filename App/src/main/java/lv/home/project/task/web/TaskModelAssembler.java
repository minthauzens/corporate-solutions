package lv.home.project.task.web;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import lv.home.project.task.model.Task;

@Component
public class TaskModelAssembler implements RepresentationModelAssembler<Task, EntityModel<Task>> {

    @Override
    public EntityModel<Task> toModel(Task task) {
        return EntityModel.of(task,
            linkTo(methodOn(TaskController.class).getTaskById(task.getId())).withSelfRel(),
            linkTo(methodOn(TaskController.class).getAllTasks()).withRel("tasks")
        );
    }
}
