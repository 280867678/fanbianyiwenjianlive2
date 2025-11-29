package com.qq.ssw.v2.api.model;

import tencent.p583s1.outline;

/* compiled from: PayConfig.kt */
/* renamed from: com.qq.ssw.v2.api.model.PayWay */
/* loaded from: classes.dex */
public final class PayWay {
    private final boolean isEnable;
    private final int payWay;

    public PayWay(boolean z, int i) {
        this.isEnable = z;
        this.payWay = i;
    }

    public static /* synthetic */ PayWay copy$default(PayWay payWay, boolean z, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = payWay.isEnable;
        }
        if ((i2 & 2) != 0) {
            i = payWay.payWay;
        }
        return payWay.copy(z, i);
    }

    public final boolean component1() {
        return this.isEnable;
    }

    public final int component2() {
        return this.payWay;
    }

    public final PayWay copy(boolean z, int i) {
        return new PayWay(z, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PayWay)) {
            return false;
        }
        PayWay payWay = (PayWay) obj;
        return this.isEnable == payWay.isEnable && this.payWay == payWay.payWay;
    }

    public final int getPayWay() {
        return this.payWay;
    }

    public int hashCode() {
        boolean z = this.isEnable;
        if (z) {
            z = true;
        }
        int i = z ? 1 : 0;
        int i2 = z ? 1 : 0;
        return Integer.hashCode(this.payWay) + (i * 31);
    }

    public final boolean isEnable() {
        return this.isEnable;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("PayWay(isEnable=");
        T.append(this.isEnable);
        T.append(", payWay=");
        return outline.m3658H(T, this.payWay, ')');
    }
}
