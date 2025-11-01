package com.dlucchesi.nscomm.catalog.model.imp;

import com.dlucchesi.basic.model.imp.BasicEntityImp;
import com.dlucchesi.nscomm.catalog.model.Catalog;
import com.dlucchesi.nscomm.catalog.model.RelProductCatalog;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Entity
@Getter
@Setter
@Table(name = "t_catalog", uniqueConstraints = @UniqueConstraint(name = "uk_t_catalog_label_version", columnNames = {"label", "version"}))
@SequenceGenerator(name="un_seq", sequenceName="t_catalog_seq", allocationSize=1)
public class CatalogImp extends BasicEntityImp implements Catalog {

    @Column(nullable = false, length = 100)
    protected String label;
    protected String description;
    @Column(nullable = false)
    protected Long version;
    @JsonIgnore
    @OneToMany(mappedBy = "catalog", fetch = FetchType.LAZY,
            orphanRemoval = true,
            targetEntity = RelProductCatalogImp.class)
    protected Set<RelProductCatalog> prodCatalogsRels;


    @Override
    public String toString() {
        return "CatalogImp{" +
                "label='" + label + '\'' +
                ", description='" + description + '\'' +
                ", version=" + version +
                ", " + super.toString() +
                '}';
    }

}
