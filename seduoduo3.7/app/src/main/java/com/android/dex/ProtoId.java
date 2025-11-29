package com.android.dex;

import com.android.dex.util.Unsigned;

/* loaded from: classes.dex */
public final class ProtoId implements Comparable<ProtoId> {

    /* renamed from: a */
    public final Dex f9141a;

    /* renamed from: b */
    public final int f9142b;

    /* renamed from: c */
    public final int f9143c;

    /* renamed from: d */
    public final int f9144d;

    public ProtoId(Dex dex, int i, int i2, int i3) {
        this.f9141a = dex;
        this.f9142b = i;
        this.f9143c = i2;
        this.f9144d = i3;
    }

    /* renamed from: a */
    public int compareTo(ProtoId protoId) {
        int i = this.f9143c;
        int i2 = protoId.f9143c;
        if (i != i2) {
            return Unsigned.m35146a(i, i2);
        }
        return Unsigned.m35146a(this.f9144d, protoId.f9144d);
    }

    public String toString() {
        if (this.f9141a == null) {
            return this.f9142b + " " + this.f9143c + " " + this.f9144d;
        }
        return this.f9141a.m35188d().get(this.f9142b) + ": " + this.f9141a.m35187e().get(this.f9143c) + " " + this.f9141a.m35189c(this.f9144d);
    }

    /* renamed from: a */
    public int m35154a() {
        return this.f9144d;
    }
}
