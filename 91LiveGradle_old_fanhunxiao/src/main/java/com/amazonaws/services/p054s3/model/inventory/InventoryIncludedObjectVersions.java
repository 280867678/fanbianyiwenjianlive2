package com.amazonaws.services.p054s3.model.inventory;

import com.gen.p060mh.webapp_extensions.matisse.internal.entity.Album;

/* renamed from: com.amazonaws.services.s3.model.inventory.InventoryIncludedObjectVersions */
public enum InventoryIncludedObjectVersions {
    All(Album.ALBUM_NAME_ALL),
    Current("Current");
    
    private final String name;

    private InventoryIncludedObjectVersions(String str) {
        this.name = str;
    }

    public String toString() {
        return this.name;
    }
}
