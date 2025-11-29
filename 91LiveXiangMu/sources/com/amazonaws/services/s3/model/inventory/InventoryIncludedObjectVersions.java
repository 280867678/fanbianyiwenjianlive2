package com.amazonaws.services.s3.model.inventory;

import com.gen.mh.webapp_extensions.matisse.internal.entity.Album;

/* loaded from: classes2.dex */
public enum InventoryIncludedObjectVersions {
    All(Album.ALBUM_NAME_ALL),
    Current("Current");
    
    private final String name;

    InventoryIncludedObjectVersions(String str) {
        this.name = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.name;
    }
}
