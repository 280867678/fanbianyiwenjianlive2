package com.google.zxing.oned.rss;

/* renamed from: com.google.zxing.oned.rss.b */
/* loaded from: classes4.dex */
public class C7137b {

    /* renamed from: a */
    private final int f23507a;

    /* renamed from: b */
    private final int f23508b;

    public C7137b(int i, int i2) {
        this.f23507a = i;
        this.f23508b = i2;
    }

    /* renamed from: a */
    public final int m46477a() {
        return this.f23507a;
    }

    /* renamed from: b */
    public final int m46476b() {
        return this.f23508b;
    }

    public final String toString() {
        return this.f23507a + "(" + this.f23508b + ')';
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C7137b)) {
            return false;
        }
        C7137b bVar = (C7137b) obj;
        return this.f23507a == bVar.f23507a && this.f23508b == bVar.f23508b;
    }

    public final int hashCode() {
        return this.f23507a ^ this.f23508b;
    }
}
