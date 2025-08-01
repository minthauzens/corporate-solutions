package lv.home.project.product;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
    @Autowired
    private ProductRepository repository;

           
    public Optional<Product> getProduct(Long id) {
        return this.repository.findById(id);
    }

    public List<Product> getAllProducts() {
        return this.repository.findAll();
    }

    public Product saveProduct(Product newProduct) {
        return this.repository.save(newProduct);
    }

    public Product updateProduct(Product newProduct, Long id) {
        return this.getProduct(id)
            .map(product -> {
                return this.saveProduct(
                    new Product(id, newProduct.getTitle(), newProduct.getQuantity(), newProduct.getPrice()));
            })
            .orElseGet(() -> {
                return this.saveProduct(newProduct);
            });
    }

    public void deleteProduct(Long id) {
        this.repository.deleteById(id);
    }
}