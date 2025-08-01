package lv.home.project.product;

import java.util.Random;
import java.util.stream.IntStream;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import net.datafaker.Faker;

@Component
public class ProductSeeder implements CommandLineRunner {

    @Autowired
    private ProductRepository repository;    

    private Logger LOG = LoggerFactory.getLogger(ProductSeeder.class);

    private final Faker faker = new Faker();
    private final Random random = new Random();

    

    @Override
    public void run(String... args) throws Exception {
        if (repository.count() > 0)
            return;

        LOG.warn("Populating Product table with products");
        IntStream.range(0, 20).forEach(i -> {
            Product product = new Product(
                faker.beer().name(),
                random.nextInt(100),
                random.nextInt(100)
                );
            repository.save(product);
        });
    }
}
