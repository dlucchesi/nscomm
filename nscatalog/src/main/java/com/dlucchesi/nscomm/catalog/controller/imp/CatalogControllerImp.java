package com.dlucchesi.nscomm.catalog.controller.imp;

import com.dlucchesi.nscomm.catalog.controller.CatalogController;
import com.dlucchesi.nscomm.catalog.model.imp.CatalogImp;
import com.dlucchesi.nscomm.catalog.service.CatalogService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@Controller
@RequestMapping("/api/catalogs")
@RequiredArgsConstructor()
@Slf4j
public class CatalogControllerImp implements CatalogController {

    protected final CatalogService catalogService;

    @GetMapping("/by-label/{label}/version/{version}")
    @ResponseBody
    @Override
    public CatalogImp findByLabelAndVersion(HttpServletRequest request,
                                            @PathVariable String label, @PathVariable Long version){
        log.debug("CatalogControllerImp - findByLabel: {} and Version: {} from {}", label, version, request.getRemoteAddr());
        return catalogService.findByLabelAndVersion(label, version);
    }

    @GetMapping("/by-label/{label}")
    @ResponseBody
    @Override
    public Set<CatalogImp> findByLabel(HttpServletRequest request, @PathVariable String label) {
        log.debug("CatalogControllerImp - findByLabel: {} from {}", label, request.getRemoteAddr());
        return catalogService.findByLabel(label);
    }

    @PostMapping("/")
    @ResponseBody
    @Override
    public CatalogImp save(HttpServletRequest request, @RequestBody CatalogImp catalog) {
        log.info("CatalogServiceImp - save: {} from {}", catalog, request.getRemoteAddr());
        return catalogService.save(catalog);
    }

    @DeleteMapping("/{id}")
    @Override
    public Boolean delete(HttpServletRequest request, @PathVariable Long id) {
        log.debug("CatalogServiceImp - delete: {} from {}", id, request.getRemoteAddr());
        return catalogService.delete(id);
    }

}
