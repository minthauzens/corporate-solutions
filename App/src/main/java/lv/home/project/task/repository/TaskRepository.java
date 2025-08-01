package lv.home.project.task.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import lv.home.project.task.model.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {

}
