package com.android.dex;

import com.android.dex.util.Unsigned;

/* loaded from: classes.dex */
public final class MethodId implements Comparable<MethodId> {

    /* renamed from: a */
    public final Dex f9137a;

    /* renamed from: b */
    public final int f9138b;

    /* renamed from: c */
    public final int f9139c;

    /* renamed from: d */
    public final int f9140d;

    public MethodId(Dex dex, int i, int i2, int i3) {
        this.f9137a = dex;
        this.f9138b = i;
        this.f9139c = i2;
        this.f9140d = i3;
    }

    /* renamed from: a */
    public int compareTo(MethodId methodId) {
        int i = this.f9138b;
        int i2 = methodId.f9138b;
        if (i != i2) {
            return Unsigned.m35146a(i, i2);
        }
        int i3 = this.f9140d;
        int i4 = methodId.f9140d;
        if (i3 != i4) {
            return Unsigned.m35146a(i3, i4);
        }
        return Unsigned.m35146a(this.f9139c, methodId.f9139c);
    }

    public String toString() {
        if (this.f9137a == null) {
            return this.f9138b + " " + this.f9139c + " " + this.f9140d;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.f9137a.m35187e().get(this.f9138b));
        sb.append(".");
        sb.append(this.f9137a.m35188d().get(this.f9140d));
        Dex dex = this.f9137a;
        sb.append(dex.m35189c(dex.m35190c().get(this.f9139c).m35154a()));
        return sb.toString();
    }
}
