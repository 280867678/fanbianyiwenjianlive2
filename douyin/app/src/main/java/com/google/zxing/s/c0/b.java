package com.google.zxing.s.c0;

/* compiled from: DataCharacter.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private final int f7564a;

    /* renamed from: b  reason: collision with root package name */
    private final int f7565b;

    public b(int i, int i2) {
        this.f7564a = i;
        this.f7565b = i2;
    }

    public final int a() {
        return this.f7565b;
    }

    public final int b() {
        return this.f7564a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f7564a == bVar.f7564a && this.f7565b == bVar.f7565b;
    }

    public final int hashCode() {
        return this.f7564a ^ this.f7565b;
    }

    public final String toString() {
        return this.f7564a + "(" + this.f7565b + ')';
    }
}
