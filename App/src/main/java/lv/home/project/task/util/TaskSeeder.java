package lv.home.project.task.util;

import java.util.Random;
import java.util.stream.IntStream;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import lv.home.project.task.model.Task;
import lv.home.project.task.model.TaskStatus;
import lv.home.project.task.repository.TaskRepository;

import net.datafaker.Faker;

@Component
public class TaskSeeder implements CommandLineRunner {

    private final TaskRepository taskRepository;
    private final Faker faker = new Faker();
    private final Random random = new Random();

    TaskSeeder(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (taskRepository.count() > 0 ) return;
        
        IntStream.range(0, 20).forEach(i -> {
            Task task = new Task();
            task.setTitle(faker.verb().simplePresent() + " " + faker.animal().name());
            task.setDescription(faker.lorem().sentence(10));
            task.setStatus(randomEnum(TaskStatus.class));
            taskRepository.save(task);
        });
    }

    private <T extends Enum<?>> T randomEnum(Class<T> clazz) {
        T[] values = clazz.getEnumConstants();
        return values[random.nextInt(values.length)];
    }
}
