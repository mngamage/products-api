package uk.ac.westminster.products_api;

import com.example.shop.repository.InMemoryProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.hibernate.validator.internal.util.Contracts.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class InMemoryProductRepositoryTest {

    private InMemoryProductRepository repository;

    @BeforeEach
    void setUp() {

        repository =
                new InMemoryProductRepository();
    }

    @Test
    void shouldAssignIdWhenSavingNewProduct(){

        Product notes =
                new DigitalProduct(
                        null,
                        "Notes",
                        4.99,
                        "/dl/2",
                        1.1);

        Product saved =
                repository.save(notes);

        assertNotNull(saved.getId());

        assertSame(
                notes,
                repository
                        .findById(saved.getId())
                        .get());
    }

    @Test
    void shouldReturnEmptyWhenIdDoesNotExist(){

        Optional<Product> result =
                repository.findById(999L);

        assertTrue(result.isEmpty());
    }

    @Test
    void shouldDeleteProduct(){

        Product product =
                new DigitalProduct(
                        null,
                        "Notes",
                        4.99,
                        "/dl/2",
                        1.1);

        Product saved =
                repository.save(product);

        repository.delete(saved.getId());

        assertTrue(
                repository
                        .findById(saved.getId())
                        .isEmpty());
    }
}


