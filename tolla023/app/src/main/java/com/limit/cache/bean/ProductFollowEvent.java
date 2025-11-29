package com.limit.cache.bean;

import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class ProductFollowEvent {
    private final int isSubs;
    private final String productId;
    private final Object type;

    public ProductFollowEvent(String str, int i, Object obj) {
        C7603l.m1980e(str, "productId");
        C7603l.m1980e(obj, "type");
        this.productId = str;
        this.isSubs = i;
        this.type = obj;
    }

    public static /* synthetic */ ProductFollowEvent copy$default(ProductFollowEvent productFollowEvent, String str, int i, Object obj, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            str = productFollowEvent.productId;
        }
        if ((i2 & 2) != 0) {
            i = productFollowEvent.isSubs;
        }
        if ((i2 & 4) != 0) {
            obj = productFollowEvent.type;
        }
        return productFollowEvent.copy(str, i, obj);
    }

    public final String component1() {
        return this.productId;
    }

    public final int component2() {
        return this.isSubs;
    }

    public final Object component3() {
        return this.type;
    }

    public final ProductFollowEvent copy(String str, int i, Object obj) {
        C7603l.m1980e(str, "productId");
        C7603l.m1980e(obj, "type");
        return new ProductFollowEvent(str, i, obj);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductFollowEvent)) {
            return false;
        }
        ProductFollowEvent productFollowEvent = (ProductFollowEvent) obj;
        return C7603l.m1984a(this.productId, productFollowEvent.productId) && this.isSubs == productFollowEvent.isSubs && C7603l.m1984a(this.type, productFollowEvent.type);
    }

    public final String getProductId() {
        return this.productId;
    }

    public final Object getType() {
        return this.type;
    }

    public int hashCode() {
        return (((this.productId.hashCode() * 31) + this.isSubs) * 31) + this.type.hashCode();
    }

    public final int isSubs() {
        return this.isSubs;
    }

    public String toString() {
        return "ProductFollowEvent(productId=" + this.productId + ", isSubs=" + this.isSubs + ", type=" + this.type + ')';
    }
}
