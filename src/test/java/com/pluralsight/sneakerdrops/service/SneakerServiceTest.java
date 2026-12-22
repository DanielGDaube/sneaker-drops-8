package com.pluralsight.sneakerdrops.service;

import com.pluralsight.sneakerdrops.models.Sneaker;
import com.pluralsight.sneakerdrops.repository.SneakerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class SneakerServiceTest {

    @Mock
    private SneakerRepository sneakerRepository;
    private SneakerService sneakerService;

    @BeforeEach
    void setUp() {
        sneakerService = new SneakerService(sneakerRepository);
    }

    @Test
    void getById_ExistingId_ReturnsSneakers() {
        // Arrange
        Sneaker airMax = new Sneaker(1, "Nike", "Air Max 90", new BigDecimal("130.00"), 2020, false);
        when(sneakerRepository.findById(1)).thenReturn(Optional.of(airMax));

        // Act
        Sneaker actual = sneakerService.getById(1);

        // Assert
        assertEquals("Nike", actual.getBrand());
    }

    @Test
    void getById_UnknownId_ReturnsNull() {
        // Arrange
        when(sneakerRepository.findById(999)).thenReturn(Optional.empty());

        // Act
        Sneaker actual = sneakerService.getById(999);

        // Assert
        assertNull(actual);
    }

    @Test
    void create_DuplicateTitle_ReturnsNullAndSavesNothing() {
        // Arrange
        Sneaker copy = new Sneaker(0, "Nike", "Air Max 90", new BigDecimal("130.00"), 2020, false);
        when(sneakerRepository.existsByBrandAndModel("Nike","Air Max 90")).thenReturn(true);

        // Act
        Sneaker actual = sneakerService.create(copy);

        // Assert
        assertNull(actual);
        verify(sneakerRepository, never()).save(any(Sneaker.class));
    }
}
