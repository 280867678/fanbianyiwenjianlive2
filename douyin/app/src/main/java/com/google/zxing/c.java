package com.google.zxing;

/* compiled from: Dimension.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final int f7308a;

    /* renamed from: b  reason: collision with root package name */
    private final int f7309b;

    public c(int i, int i2) {
        if (i < 0 || i2 < 0) {
            throw new IllegalArgumentException();
        }
        this.f7308a = i;
        this.f7309b = i2;
    }

    public int a() {
        return this.f7309b;
    }

    public int b() {
        return this.f7308a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f7308a == cVar.f7308a && this.f7309b == cVar.f7309b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.f7308a * 32713) + this.f7309b;
    }

    public String toString() {
        return this.f7308a + "x" + this.f7309b;
    }
}
