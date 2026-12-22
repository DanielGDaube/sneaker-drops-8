package com.pluralsight.sneakerdrops.service;

import com.pluralsight.sneakerdrops.models.Catalog;
import org.springframework.stereotype.Service;

@Service
public class CatalogService {

    // 2 private fields
    private final SneakerService sneakerService;
    private final BrandService brandService;

    // 2 parameter constructor
    public CatalogService(SneakerService sneakerService, BrandService brandService) {
        this.sneakerService = sneakerService;
        this.brandService = brandService;
    }

    public Catalog getCatalog(){
        return new Catalog(sneakerService.getAll(),brandService.getAll());
    }
}
