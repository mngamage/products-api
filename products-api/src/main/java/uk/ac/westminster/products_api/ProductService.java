package uk.ac.westminster.products_api;

import com.example.shop.repository.ProductRepository; //from tute 7
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

//@Service
//public class ProductService {
//
//    private List<Product> products = new ArrayList<>();
//    public List<String> getAllSummaries() {
//
//        List<String> summaries = new ArrayList<>();
//
//        for (Product p : products) {
//            summaries.add(p.getSummary());
//        }
//
//        return summaries;
//    }
//
//    private Long nextId = 1L;
//
//    public ProductService() {
//
//        products.add(new DigitalProduct(
//                nextId++,
//                "Clean Code (E-book)",
//                29.99,
//                "/downloads/clean-code.pdf",
//                4.2));
//
//        products.add(new PhysicalProduct(
//                nextId++,
//                "27-inch Monitor",
//                249.99,
//                5.4,
//                "61cm x 41cm x 18cm"));
//    }
//
//
//    public List<Product> getAllProducts() {
//        return products;
//    }
//
//    public Product addProduct(Product product) {
//        product.setId(nextId++);
//        products.add(product);
//        return product;
//    }
//
//    public Optional<Product> getProductById(Long id) {
//        return products.stream()
//                .filter(p -> p.getId().equals(id))
//                .findFirst();
//    }
//
//    public void deleteProduct(Long id) {
//        products.removeIf(p -> p.getId().equals(id));
//    }
//
//    public List<Product> findByName(String name) {
//        return products.stream()
//                .filter(p -> p.getName().contains(name))
//                .toList();
//    }
//}

//from tute 7
@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public List<String> getAllSummaries() {

        List<String> summaries = new ArrayList<>();

        for (Product p : repository.findAll()) {
            summaries.add(p.getSummary());
        }

        return summaries;
    }

    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    public Product addProduct(Product product) {
        return repository.save(product);
    }

    public Product getProductById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    public void deleteProduct(Long id) {
        getProductById(id);
        repository.delete(id);
    }

    public List<Product> findByName(String name) {
        return repository.findAll()
                .stream()
                .filter(p -> p.getName().contains(name))
                .toList();
    }
}
