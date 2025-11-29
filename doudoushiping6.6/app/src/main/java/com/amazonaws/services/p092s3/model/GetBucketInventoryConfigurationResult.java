package com.amazonaws.services.p092s3.model;

import com.amazonaws.services.p092s3.model.inventory.InventoryConfiguration;

/* renamed from: com.amazonaws.services.s3.model.GetBucketInventoryConfigurationResult */
/* loaded from: classes2.dex */
public class GetBucketInventoryConfigurationResult {

    /* renamed from: a */
    private InventoryConfiguration f8628a;

    /* renamed from: a */
    public InventoryConfiguration m62902a() {
        return this.f8628a;
    }

    /* renamed from: a */
    public void m62901a(InventoryConfiguration inventoryConfiguration) {
        this.f8628a = inventoryConfiguration;
    }

    /* renamed from: b */
    public GetBucketInventoryConfigurationResult m62900b(InventoryConfiguration inventoryConfiguration) {
        m62901a(inventoryConfiguration);
        return this;
    }
}
