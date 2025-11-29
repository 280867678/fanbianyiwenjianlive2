package com.amazonaws.services.p054s3.model.inventory;

/* renamed from: com.amazonaws.services.s3.model.inventory.InventoryFormat */
public enum InventoryFormat {
    CSV("CSV");
    
    private final String format;

    private InventoryFormat(String str) {
        this.format = str;
    }

    public String toString() {
        return this.format;
    }
}
