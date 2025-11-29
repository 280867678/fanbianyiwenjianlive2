package com.qq.ssw.v2.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: PayConfig.kt */
/* renamed from: com.qq.ssw.v2.api.model.VipType */
/* loaded from: classes.dex */
public final class VipType {
    private boolean isSelected;
    private final String memo;
    private final int original;
    private final int payId;
    private final int price;

    public VipType(String str, int i, int i2, int i3, boolean z) {
        C5964j.m2153e(str, "memo");
        this.memo = str;
        this.original = i;
        this.payId = i2;
        this.price = i3;
        this.isSelected = z;
    }

    public static /* synthetic */ VipType copy$default(VipType vipType, String str, int i, int i2, int i3, boolean z, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = vipType.memo;
        }
        if ((i4 & 2) != 0) {
            i = vipType.original;
        }
        int i5 = i;
        if ((i4 & 4) != 0) {
            i2 = vipType.payId;
        }
        int i6 = i2;
        if ((i4 & 8) != 0) {
            i3 = vipType.price;
        }
        int i7 = i3;
        if ((i4 & 16) != 0) {
            z = vipType.isSelected;
        }
        return vipType.copy(str, i5, i6, i7, z);
    }

    public final String component1() {
        return this.memo;
    }

    public final int component2() {
        return this.original;
    }

    public final int component3() {
        return this.payId;
    }

    public final int component4() {
        return this.price;
    }

    public final boolean component5() {
        return this.isSelected;
    }

    public final VipType copy(String str, int i, int i2, int i3, boolean z) {
        C5964j.m2153e(str, "memo");
        return new VipType(str, i, i2, i3, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VipType)) {
            return false;
        }
        VipType vipType = (VipType) obj;
        return C5964j.m2157a(this.memo, vipType.memo) && this.original == vipType.original && this.payId == vipType.payId && this.price == vipType.price && this.isSelected == vipType.isSelected;
    }

    public final String getMemo() {
        return this.memo;
    }

    public final int getOriginal() {
        return this.original;
    }

    public final int getPayId() {
        return this.payId;
    }

    public final int getPrice() {
        return this.price;
    }

    public int hashCode() {
        int b = outline.m3637b(this.price, outline.m3637b(this.payId, outline.m3637b(this.original, this.memo.hashCode() * 31, 31), 31), 31);
        boolean z = this.isSelected;
        if (z) {
            z = true;
        }
        int i = z ? 1 : 0;
        int i2 = z ? 1 : 0;
        return b + i;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final void setSelected(boolean z) {
        this.isSelected = z;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("VipType(memo=");
        T.append(this.memo);
        T.append(", original=");
        T.append(this.original);
        T.append(", payId=");
        T.append(this.payId);
        T.append(", price=");
        T.append(this.price);
        T.append(", isSelected=");
        T.append(this.isSelected);
        T.append(')');
        return T.toString();
    }

    public /* synthetic */ VipType(String str, int i, int i2, int i3, boolean z, int i4, DefaultConstructorMarker fVar) {
        this(str, i, i2, i3, (i4 & 16) != 0 ? false : z);
    }
}
