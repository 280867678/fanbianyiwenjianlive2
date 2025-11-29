package com.google.zxing.common.reedsolomon;

/* renamed from: com.google.zxing.common.reedsolomon.a */
/* loaded from: classes2.dex */
public final class GenericGF {

    /* renamed from: f */
    public static final GenericGF f25946f;

    /* renamed from: g */
    public static final GenericGF f25947g;

    /* renamed from: i */
    private final int[] f25949i;

    /* renamed from: j */
    private final int[] f25950j;

    /* renamed from: k */
    private final GenericGFPoly f25951k;

    /* renamed from: l */
    private final GenericGFPoly f25952l;

    /* renamed from: m */
    private final int f25953m;

    /* renamed from: n */
    private final int f25954n;

    /* renamed from: o */
    private final int f25955o;

    /* renamed from: a */
    public static final GenericGF f25941a = new GenericGF(4201, 4096, 1);

    /* renamed from: b */
    public static final GenericGF f25942b = new GenericGF(1033, 1024, 1);

    /* renamed from: c */
    public static final GenericGF f25943c = new GenericGF(67, 64, 1);

    /* renamed from: d */
    public static final GenericGF f25944d = new GenericGF(19, 16, 1);

    /* renamed from: e */
    public static final GenericGF f25945e = new GenericGF(285, 256, 0);

    /* renamed from: h */
    public static final GenericGF f25948h = f25943c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static int m15620b(int i, int i2) {
        return i ^ i2;
    }

    static {
        GenericGF aVar = new GenericGF(301, 256, 1);
        f25946f = aVar;
        f25947g = aVar;
    }

    public GenericGF(int i, int i2, int i3) {
        this.f25954n = i;
        this.f25953m = i2;
        this.f25955o = i3;
        this.f25949i = new int[i2];
        this.f25950j = new int[i2];
        int i4 = 1;
        for (int i5 = 0; i5 < i2; i5++) {
            this.f25949i[i5] = i4;
            i4 <<= 1;
            if (i4 >= i2) {
                i4 = (i4 ^ i) & (i2 - 1);
            }
        }
        for (int i6 = 0; i6 < i2 - 1; i6++) {
            this.f25950j[this.f25949i[i6]] = i6;
        }
        this.f25951k = new GenericGFPoly(this, new int[]{0});
        this.f25952l = new GenericGFPoly(this, new int[]{1});
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public GenericGFPoly m15625a() {
        return this.f25951k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public GenericGFPoly m15622b() {
        return this.f25952l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public GenericGFPoly m15623a(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException();
        } else if (i2 == 0) {
            return this.f25951k;
        } else {
            int[] iArr = new int[i + 1];
            iArr[0] = i2;
            return new GenericGFPoly(this, iArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m15624a(int i) {
        return this.f25949i[i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m15621b(int i) {
        if (i != 0) {
            return this.f25950j[i];
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m15618c(int i) {
        if (i != 0) {
            return this.f25949i[(this.f25953m - this.f25950j[i]) - 1];
        }
        throw new ArithmeticException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m15617c(int i, int i2) {
        if (i == 0 || i2 == 0) {
            return 0;
        }
        int[] iArr = this.f25949i;
        int[] iArr2 = this.f25950j;
        return iArr[(iArr2[i] + iArr2[i2]) % (this.f25953m - 1)];
    }

    /* renamed from: c */
    public int m15619c() {
        return this.f25953m;
    }

    /* renamed from: d */
    public int m15616d() {
        return this.f25955o;
    }

    public String toString() {
        return "GF(0x" + Integer.toHexString(this.f25954n) + ',' + this.f25953m + ')';
    }
}
