package com.google.zxing.common.reedsolomon;

/* loaded from: classes2.dex */
public final class GenericGF {

    /* renamed from: a */
    public static final GenericGF f28214a = new GenericGF(4201, 4096, 1);

    /* renamed from: b */
    public static final GenericGF f28215b = new GenericGF(1033, 1024, 1);

    /* renamed from: c */
    public static final GenericGF f28216c = new GenericGF(67, 64, 1);

    /* renamed from: d */
    public static final GenericGF f28217d = new GenericGF(19, 16, 1);

    /* renamed from: e */
    public static final GenericGF f28218e = new GenericGF(285, 256, 0);

    /* renamed from: f */
    public static final GenericGF f28219f = new GenericGF(301, 256, 1);

    /* renamed from: g */
    public static final GenericGF f28220g = f28219f;

    /* renamed from: h */
    public static final GenericGF f28221h = f28216c;

    /* renamed from: i */
    public final int[] f28222i;

    /* renamed from: j */
    public final int[] f28223j;

    /* renamed from: k */
    public final GenericGFPoly f28224k;

    /* renamed from: l */
    public final GenericGFPoly f28225l;

    /* renamed from: m */
    public final int f28226m;

    /* renamed from: n */
    public final int f28227n;

    /* renamed from: o */
    public final int f28228o;

    public GenericGF(int i, int i2, int i3) {
        this.f28227n = i;
        this.f28226m = i2;
        this.f28228o = i3;
        this.f28222i = new int[i2];
        this.f28223j = new int[i2];
        int i4 = 1;
        for (int i5 = 0; i5 < i2; i5++) {
            this.f28222i[i5] = i4;
            i4 *= 2;
            if (i4 >= i2) {
                i4 = (i4 ^ i) & (i2 - 1);
            }
        }
        for (int i6 = 0; i6 < i2 - 1; i6++) {
            this.f28223j[this.f28222i[i6]] = i6;
        }
        this.f28224k = new GenericGFPoly(this, new int[]{0});
        this.f28225l = new GenericGFPoly(this, new int[]{1});
    }

    /* renamed from: a */
    public static int m15112a(int i, int i2) {
        return i ^ i2;
    }

    /* renamed from: a */
    public int m15113a(int i) {
        return this.f28222i[i];
    }

    /* renamed from: b */
    public GenericGFPoly m15111b() {
        return this.f28224k;
    }

    /* renamed from: c */
    public int m15108c(int i) {
        if (i != 0) {
            return this.f28223j[i];
        }
        throw new IllegalArgumentException();
    }

    public String toString() {
        return "GF(0x" + Integer.toHexString(this.f28227n) + ',' + this.f28226m + ')';
    }

    /* renamed from: a */
    public int m15114a() {
        return this.f28228o;
    }

    /* renamed from: b */
    public GenericGFPoly m15109b(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException();
        } else if (i2 == 0) {
            return this.f28224k;
        } else {
            int[] iArr = new int[i + 1];
            iArr[0] = i2;
            return new GenericGFPoly(this, iArr);
        }
    }

    /* renamed from: c */
    public int m15107c(int i, int i2) {
        if (i == 0 || i2 == 0) {
            return 0;
        }
        int[] iArr = this.f28222i;
        int[] iArr2 = this.f28223j;
        return iArr[(iArr2[i] + iArr2[i2]) % (this.f28226m - 1)];
    }

    /* renamed from: b */
    public int m15110b(int i) {
        if (i != 0) {
            return this.f28222i[(this.f28226m - this.f28223j[i]) - 1];
        }
        throw new ArithmeticException();
    }
}
