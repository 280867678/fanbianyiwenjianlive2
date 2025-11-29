package com.google.zxing;

/* renamed from: com.google.zxing.c */
/* loaded from: classes2.dex */
public final class Dimension {

    /* renamed from: a */
    private final int f25751a;

    /* renamed from: b */
    private final int f25752b;

    public Dimension(int i, int i2) {
        if (i < 0 || i2 < 0) {
            throw new IllegalArgumentException();
        }
        this.f25751a = i;
        this.f25752b = i2;
    }

    /* renamed from: a */
    public int m15900a() {
        return this.f25751a;
    }

    /* renamed from: b */
    public int m15899b() {
        return this.f25752b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Dimension)) {
            return false;
        }
        Dimension cVar = (Dimension) obj;
        return this.f25751a == cVar.f25751a && this.f25752b == cVar.f25752b;
    }

    public int hashCode() {
        return (this.f25751a * 32713) + this.f25752b;
    }

    public String toString() {
        return this.f25751a + "x" + this.f25752b;
    }
}
