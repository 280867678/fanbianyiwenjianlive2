package com.google.zxing;

/* renamed from: com.google.zxing.c */
/* loaded from: classes4.dex */
public final class C7020c {

    /* renamed from: a */
    private final int f23089a;

    /* renamed from: b */
    private final int f23090b;

    public C7020c(int i, int i2) {
        if (i < 0 || i2 < 0) {
            throw new IllegalArgumentException();
        }
        this.f23089a = i;
        this.f23090b = i2;
    }

    /* renamed from: a */
    public int m46994a() {
        return this.f23089a;
    }

    /* renamed from: b */
    public int m46993b() {
        return this.f23090b;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C7020c) {
            C7020c cVar = (C7020c) obj;
            if (this.f23089a == cVar.f23089a && this.f23090b == cVar.f23090b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.f23089a * 32713) + this.f23090b;
    }

    public String toString() {
        return this.f23089a + "x" + this.f23090b;
    }
}
