package com.amazonaws.services.p025s3.model;

import com.amazonaws.services.p025s3.model.inventory.InventoryConfiguration;

/* renamed from: com.amazonaws.services.s3.model.GetBucketInventoryConfigurationResult */
/* loaded from: classes7.dex */
public class GetBucketInventoryConfigurationResult {
    private InventoryConfiguration inventoryConfiguration;

    public InventoryConfiguration getInventoryConfiguration() {
        return this.inventoryConfiguration;
    }

    public void setInventoryConfiguration(InventoryConfiguration inventoryConfiguration) {
        this.inventoryConfiguration = inventoryConfiguration;
    }

    public GetBucketInventoryConfigurationResult withInventoryConfiguration(InventoryConfiguration inventoryConfiguration) {
        setInventoryConfiguration(inventoryConfiguration);
        return this;
    }
}
