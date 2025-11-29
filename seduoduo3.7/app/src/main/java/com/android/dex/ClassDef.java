package com.android.dex;

/* loaded from: classes.dex */
public final class ClassDef {

    /* renamed from: a */
    public final Dex f9090a;

    /* renamed from: b */
    public final int f9091b;

    /* renamed from: c */
    public final int f9092c;

    /* renamed from: d */
    public final int f9093d;

    /* renamed from: e */
    public final int f9094e;

    /* renamed from: f */
    public final int f9095f;

    /* renamed from: g */
    public final int f9096g;

    /* renamed from: h */
    public final int f9097h;

    /* renamed from: i */
    public final int f9098i;

    /* renamed from: j */
    public final int f9099j;

    public ClassDef(Dex dex, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        this.f9090a = dex;
        this.f9091b = i;
        this.f9092c = i2;
        this.f9093d = i3;
        this.f9094e = i4;
        this.f9095f = i5;
        this.f9096g = i6;
        this.f9097h = i7;
        this.f9098i = i8;
        this.f9099j = i9;
    }

    /* renamed from: a */
    public int m35199a() {
        return this.f9092c;
    }

    public String toString() {
        if (this.f9090a == null) {
            return this.f9092c + " " + this.f9094e;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.f9090a.m35187e().get(this.f9092c));
        if (this.f9094e != -1) {
            sb.append(" extends ");
            sb.append(this.f9090a.m35187e().get(this.f9094e));
        }
        return sb.toString();
    }
}
