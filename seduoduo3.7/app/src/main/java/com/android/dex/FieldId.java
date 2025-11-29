package com.android.dex;

import com.android.dex.util.Unsigned;

/* loaded from: classes.dex */
public final class FieldId implements Comparable<FieldId> {

    /* renamed from: a */
    public final Dex f9118a;

    /* renamed from: b */
    public final int f9119b;

    /* renamed from: c */
    public final int f9120c;

    /* renamed from: d */
    public final int f9121d;

    public FieldId(Dex dex, int i, int i2, int i3) {
        this.f9118a = dex;
        this.f9119b = i;
        this.f9120c = i2;
        this.f9121d = i3;
    }

    /* renamed from: a */
    public int compareTo(FieldId fieldId) {
        int i = this.f9119b;
        int i2 = fieldId.f9119b;
        if (i != i2) {
            return Unsigned.m35146a(i, i2);
        }
        int i3 = this.f9121d;
        int i4 = fieldId.f9121d;
        if (i3 != i4) {
            return Unsigned.m35146a(i3, i4);
        }
        return Unsigned.m35146a(this.f9120c, fieldId.f9120c);
    }

    public String toString() {
        if (this.f9118a == null) {
            return this.f9119b + " " + this.f9120c + " " + this.f9121d;
        }
        return this.f9118a.m35187e().get(this.f9120c) + "." + this.f9118a.m35188d().get(this.f9121d);
    }
}
