package lv.home.project.product;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.IanaLinkRelations;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService service;

    @Autowired
    private ProductModelAssembler assembler;

    // @PreAuthorize("hasAnyRole('USER', 'ADMIN')") // DON"T know why this doesnt work
    @GetMapping("")
    CollectionModel<EntityModel<Product>> getAllProducts() {
        List<EntityModel<Product>> products = this.service.getAllProducts().stream()
                .map(this.assembler::toModel)
                .collect(Collectors.toList());

        return CollectionModel.of(products,
                linkTo(methodOn(ProductController.class).getAllProducts()).withSelfRel());
    }

    // @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @GetMapping("/{id}")
    ResponseEntity<EntityModel<Product>> getProductById(@PathVariable Long id) {
        Product product = this.service.getProduct(id)
                .orElseThrow(() -> new ProductNotFoundException(id));

        return ResponseEntity
                .ok()
                .body(this.assembler.toModel(product));
    }

    // @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("")
    ResponseEntity<EntityModel<Product>> newProduct(@RequestBody Product newProduct) {
        EntityModel<Product> productModel = this.assembler.toModel(this.service.saveProduct(newProduct));

        return ResponseEntity
                .created(productModel.getRequiredLink(IanaLinkRelations.SELF).toUri())
                .body(productModel);
    }

    // @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    ResponseEntity<EntityModel<Product>> updateProduct(@RequestBody Product newProduct, @PathVariable Long id) {
        Product updatedProduct = this.service.updateProduct(newProduct, id);
        EntityModel<Product> productModel = this.assembler.toModel(updatedProduct);

        return ResponseEntity
                .created(productModel.getRequiredLink(IanaLinkRelations.SELF).toUri())
                .body(productModel);
    }

    // @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    ResponseEntity<?> deleteProduct(@PathVariable Long id) {
        this.service.deleteProduct(id);

        return ResponseEntity.noContent().build();
    }
}
