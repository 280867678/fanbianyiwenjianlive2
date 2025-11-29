package com.amazonaws.services.p054s3.model.inventory;

/* renamed from: com.amazonaws.services.s3.model.inventory.InventoryFrequency */
public enum InventoryFrequency {
    Daily("Daily"),
    Weekly("Weekly");
    
    private final String frequency;

    private InventoryFrequency(String str) {
        this.frequency = str;
    }

    public String toString() {
        return this.frequency;
    }
}
