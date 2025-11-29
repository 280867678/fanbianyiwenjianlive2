package com.google.p277a.p278a.p279a;

import com.tencent.openqq.protocol.imsdk.im_common;

/* renamed from: com.google.a.a.a.a */
/* loaded from: classes.dex */
public final class GenericGF {

    /* renamed from: f */
    public static final GenericGF f14962f;

    /* renamed from: g */
    public static final GenericGF f14963g;

    /* renamed from: i */
    private final int[] f14965i;

    /* renamed from: j */
    private final int[] f14966j;

    /* renamed from: k */
    private final GenericGFPoly f14967k;

    /* renamed from: l */
    private final GenericGFPoly f14968l;

    /* renamed from: m */
    private final int f14969m;

    /* renamed from: n */
    private final int f14970n;

    /* renamed from: o */
    private final int f14971o;

    /* renamed from: a */
    public static final GenericGF f14957a = new GenericGF(4201, 4096, 1);

    /* renamed from: b */
    public static final GenericGF f14958b = new GenericGF(1033, 1024, 1);

    /* renamed from: c */
    public static final GenericGF f14959c = new GenericGF(67, 64, 1);

    /* renamed from: d */
    public static final GenericGF f14960d = new GenericGF(19, 16, 1);

    /* renamed from: e */
    public static final GenericGF f14961e = new GenericGF(285, 256, 0);

    /* renamed from: h */
    public static final GenericGF f14964h = f14959c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static int m9814b(int i, int i2) {
        return i ^ i2;
    }

    static {
        GenericGF aVar = new GenericGF(im_common.IMAGENT_MSF_TMP_MSG, 256, 1);
        f14962f = aVar;
        f14963g = aVar;
    }

    public GenericGF(int i, int i2, int i3) {
        this.f14970n = i;
        this.f14969m = i2;
        this.f14971o = i3;
        this.f14965i = new int[i2];
        this.f14966j = new int[i2];
        int i4 = 1;
        for (int i5 = 0; i5 < i2; i5++) {
            this.f14965i[i5] = i4;
            i4 <<= 1;
            if (i4 >= i2) {
                i4 = (i4 ^ i) & (i2 - 1);
            }
        }
        for (int i6 = 0; i6 < i2 - 1; i6++) {
            this.f14966j[this.f14965i[i6]] = i6;
        }
        this.f14967k = new GenericGFPoly(this, new int[]{0});
        this.f14968l = new GenericGFPoly(this, new int[]{1});
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public GenericGFPoly m9819a() {
        return this.f14967k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public GenericGFPoly m9817a(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException();
        } else if (i2 == 0) {
            return this.f14967k;
        } else {
            int[] iArr = new int[i + 1];
            iArr[0] = i2;
            return new GenericGFPoly(this, iArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m9818a(int i) {
        return this.f14965i[i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m9815b(int i) {
        if (i != 0) {
            return this.f14966j[i];
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m9813c(int i) {
        if (i != 0) {
            return this.f14965i[(this.f14969m - this.f14966j[i]) - 1];
        }
        throw new ArithmeticException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m9812c(int i, int i2) {
        if (i == 0 || i2 == 0) {
            return 0;
        }
        int[] iArr = this.f14965i;
        int[] iArr2 = this.f14966j;
        return iArr[(iArr2[i] + iArr2[i2]) % (this.f14969m - 1)];
    }

    /* renamed from: b */
    public int m9816b() {
        return this.f14971o;
    }

    public String toString() {
        return "GF(0x" + Integer.toHexString(this.f14970n) + ',' + this.f14969m + ')';
    }
}
