package com.pluralsight.sneakerdrops.repository;

import com.pluralsight.sneakerdrops.models.Sneaker;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest
@Sql(scripts = "classpath:test-sneakers.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
public class SneakerRepositoryTest {

    @Autowired
    private SneakerRepository sneakerRepository;


    @Test
    void findByBrand_ExistingBrand_ReturnsOnlyThatBrand() {
        // Act
        List<Sneaker> actual = sneakerRepository.findByBrand("Nike");

        // Assert
        assertEquals(2, actual.size());
        for (Sneaker sneaker : actual) {
            assertEquals("Nike", sneaker.getBrand());
        }
    }
}
