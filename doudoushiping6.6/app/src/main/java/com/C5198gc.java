package com;

/* compiled from: ۖۖۢۖۢۖۢۖۢۖۖۖۢۢۖۖۖۖۢۢۢۖۖۢۖۖۢۖۖۢ */
/* renamed from: com.gc */
/* loaded from: classes6.dex */
public final class C5198gc {

    /* renamed from: a */
    public int f15456a;

    /* renamed from: b */
    public final int[] f15457b = new int[10];

    /* renamed from: a */
    public int m52361a() {
        if ((this.f15456a & 128) != 0) {
            return this.f15457b[7];
        }
        return 65535;
    }

    /* renamed from: a */
    public C5198gc m52360a(int i, int i2) {
        int[] iArr = this.f15457b;
        if (i >= iArr.length) {
            return this;
        }
        this.f15456a = (1 << i) | this.f15456a;
        iArr[i] = i2;
        return this;
    }
}
