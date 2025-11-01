package com.dlucchesi.nscomm.catalog.controller;

import com.dlucchesi.nscomm.catalog.model.Catalog;
import com.dlucchesi.nscomm.catalog.model.imp.CatalogImp;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

public interface CatalogController {

    @GetMapping("/by-label/{label}/version/{version}")
    @ResponseBody
    CatalogImp findByLabelAndVersion(HttpServletRequest request,
                                     @PathVariable String label, @PathVariable Long version);

    @GetMapping("/by-label/{label}")
    Set<CatalogImp> findByLabel(HttpServletRequest request, @PathVariable String label);

    @PostMapping("/")
    CatalogImp save(HttpServletRequest request, @RequestBody CatalogImp catalog);

    @DeleteMapping("/{id}")
    Boolean delete(HttpServletRequest request, @PathVariable Long id);
}
