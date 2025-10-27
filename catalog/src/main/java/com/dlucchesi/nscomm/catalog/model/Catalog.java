package com.dlucchesi.nscomm.catalog.model;

import com.dlucchesi.basic.model.BasicEntity;

public interface Catalog extends BasicEntity {
    String getLabel();

    String getDescription();

    Long getVersion();

    void setLabel(String label);

    void setDescription(String description);

    void setVersion(Long version);
}
