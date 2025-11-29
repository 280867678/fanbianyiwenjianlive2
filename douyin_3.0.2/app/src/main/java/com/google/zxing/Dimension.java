package com.google.zxing;

/* renamed from: com.google.zxing.c */
/* loaded from: classes.dex */
public final class Dimension {

    /* renamed from: a */
    private final int f23725a;

    /* renamed from: b */
    private final int f23726b;

    public Dimension(int i, int i2) {
        if (i < 0 || i2 < 0) {
            throw new IllegalArgumentException();
        }
        this.f23725a = i;
        this.f23726b = i2;
    }

    /* renamed from: a */
    public int m13315a() {
        return this.f23725a;
    }

    /* renamed from: b */
    public int m13314b() {
        return this.f23726b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Dimension)) {
            return false;
        }
        Dimension cVar = (Dimension) obj;
        return this.f23725a == cVar.f23725a && this.f23726b == cVar.f23726b;
    }

    public int hashCode() {
        return (this.f23725a * 32713) + this.f23726b;
    }

    public String toString() {
        return this.f23725a + "x" + this.f23726b;
    }
}
