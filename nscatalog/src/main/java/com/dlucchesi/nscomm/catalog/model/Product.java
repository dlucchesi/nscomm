package com.dlucchesi.nscomm.catalog.model;

import com.dlucchesi.basic.model.BasicEntity;

public interface Product extends BasicEntity {
    String getName();

    String getDescription();

    void setName(String name);

    void setDescription(String description);
}
