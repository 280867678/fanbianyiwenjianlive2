package com.google.zxing.oned.rss;

import com.google.zxing.C7108l;

/* renamed from: com.google.zxing.oned.rss.c */
/* loaded from: classes4.dex */
public final class C7138c {

    /* renamed from: a */
    private final int f23509a;

    /* renamed from: b */
    private final int[] f23510b;

    /* renamed from: c */
    private final C7108l[] f23511c;

    public C7138c(int i, int[] iArr, int i2, int i3, int i4) {
        this.f23509a = i;
        this.f23510b = iArr;
        float f = i4;
        this.f23511c = new C7108l[]{new C7108l(i2, f), new C7108l(i3, f)};
    }

    /* renamed from: a */
    public int m46475a() {
        return this.f23509a;
    }

    /* renamed from: b */
    public int[] m46474b() {
        return this.f23510b;
    }

    /* renamed from: c */
    public C7108l[] m46473c() {
        return this.f23511c;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C7138c) && this.f23509a == ((C7138c) obj).f23509a;
    }

    public int hashCode() {
        return this.f23509a;
    }
}
