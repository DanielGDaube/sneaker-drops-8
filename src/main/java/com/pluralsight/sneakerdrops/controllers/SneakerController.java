package com.pluralsight.sneakerdrops.controllers;

import com.pluralsight.sneakerdrops.models.Sneaker;
import com.pluralsight.sneakerdrops.service.SneakerService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@RestController

@RequestMapping ("/sneakers")
public class SneakerController {

    // Private field
    private final SneakerService sneakerService;

    // Constructor
    public SneakerController(SneakerService sneakerService){
        this.sneakerService = sneakerService;
    }

    @GetMapping
    public List<Sneaker> getAll(@RequestParam(required = false) String brand,
                                @RequestParam(required = false) BigDecimal minPrice,
                                @RequestParam(required = false) BigDecimal maxPrice,
                                @RequestParam(required = false) Integer releaseYear,
                                @RequestParam(required = false) Boolean limited){

        return sneakerService.search(brand,minPrice,maxPrice,releaseYear,limited);
    }

    @GetMapping("/{id}")
    public Sneaker getById(@PathVariable int id) {

        if (id < 1){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid request with id " + id);
        }

        Sneaker sneaker = sneakerService.getById(id);

        if (sneaker == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No sneaker with id " + id);
        }

        return sneaker;
    }

    @PostMapping
    public ResponseEntity<Sneaker> create(@Valid @RequestBody Sneaker sneaker) {
        checkReleaseYear(sneaker);

        Sneaker saved = sneakerService.create(sneaker);

        if (saved == null){
            throw new ResponseStatusException(HttpStatus.CONFLICT, sneaker.getModel() + " already present in database");
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    public Sneaker update(@PathVariable int id, @Valid @RequestBody Sneaker sneaker) {
        checkReleaseYear(sneaker);

        Sneaker updated = sneakerService.update(id, sneaker);

        if (updated == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No sneaker with id " + id);
        }

        return updated;
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        boolean deleted = sneakerService.delete(id);

        if (!deleted) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No sneaker with id " + id);
        }

        return ResponseEntity.noContent().build();
    }

    private void checkReleaseYear(Sneaker sneaker){
        if (sneaker.getReleaseYear() > LocalDateTime.now().getYear() + 1){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Release year cannot be later than " + (LocalDateTime.now().getYear() + 1));
        }
    }
}