package com.limit.cache.bean;

import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class ObPayment {
    private final String order_id;

    public ObPayment(String str) {
        C7603l.m1980e(str, "order_id");
        this.order_id = str;
    }

    public static /* synthetic */ ObPayment copy$default(ObPayment obPayment, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = obPayment.order_id;
        }
        return obPayment.copy(str);
    }

    public final String component1() {
        return this.order_id;
    }

    public final ObPayment copy(String str) {
        C7603l.m1980e(str, "order_id");
        return new ObPayment(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ObPayment) && C7603l.m1984a(this.order_id, ((ObPayment) obj).order_id);
    }

    public final String getOrder_id() {
        return this.order_id;
    }

    public int hashCode() {
        return this.order_id.hashCode();
    }

    public String toString() {
        return "ObPayment(order_id=" + this.order_id + ')';
    }
}
