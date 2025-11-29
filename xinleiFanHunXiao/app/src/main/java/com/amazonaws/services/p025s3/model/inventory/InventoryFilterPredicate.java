package com.amazonaws.services.p025s3.model.inventory;

import java.io.Serializable;

/* renamed from: com.amazonaws.services.s3.model.inventory.InventoryFilterPredicate */
/* loaded from: classes6.dex */
public abstract class InventoryFilterPredicate implements Serializable {
    public abstract void accept(InventoryPredicateVisitor inventoryPredicateVisitor);
}
