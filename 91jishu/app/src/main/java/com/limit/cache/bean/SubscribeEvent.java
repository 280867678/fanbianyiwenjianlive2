package com.limit.cache.bean;

import p421f.p435x.p437c.C7261l;

/* loaded from: classes.dex */
public final class SubscribeEvent {
    private final ProductData item;

    public SubscribeEvent(ProductData productData) {
        C7261l.m1863e(productData, "item");
        this.item = productData;
    }

    public static /* synthetic */ SubscribeEvent copy$default(SubscribeEvent subscribeEvent, ProductData productData, int i, Object obj) {
        if ((i & 1) != 0) {
            productData = subscribeEvent.item;
        }
        return subscribeEvent.copy(productData);
    }

    public final ProductData component1() {
        return this.item;
    }

    public final SubscribeEvent copy(ProductData productData) {
        C7261l.m1863e(productData, "item");
        return new SubscribeEvent(productData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SubscribeEvent) && C7261l.m1867a(this.item, ((SubscribeEvent) obj).item);
    }

    public final ProductData getItem() {
        return this.item;
    }

    public int hashCode() {
        return this.item.hashCode();
    }

    public String toString() {
        return "SubscribeEvent(item=" + this.item + ')';
    }
}
