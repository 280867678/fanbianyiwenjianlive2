package com.google.zxing.common.reedsolomon;

/* renamed from: com.google.zxing.common.reedsolomon.a */
/* loaded from: classes.dex */
public final class GenericGF {

    /* renamed from: f */
    public static final GenericGF f23920f;

    /* renamed from: g */
    public static final GenericGF f23921g;

    /* renamed from: i */
    private final int[] f23923i;

    /* renamed from: j */
    private final int[] f23924j;

    /* renamed from: k */
    private final GenericGFPoly f23925k;

    /* renamed from: l */
    private final GenericGFPoly f23926l;

    /* renamed from: m */
    private final int f23927m;

    /* renamed from: n */
    private final int f23928n;

    /* renamed from: o */
    private final int f23929o;

    /* renamed from: a */
    public static final GenericGF f23915a = new GenericGF(4201, 4096, 1);

    /* renamed from: b */
    public static final GenericGF f23916b = new GenericGF(1033, 1024, 1);

    /* renamed from: c */
    public static final GenericGF f23917c = new GenericGF(67, 64, 1);

    /* renamed from: d */
    public static final GenericGF f23918d = new GenericGF(19, 16, 1);

    /* renamed from: e */
    public static final GenericGF f23919e = new GenericGF(285, 256, 0);

    /* renamed from: h */
    public static final GenericGF f23922h = f23917c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static int m13035b(int i, int i2) {
        return i ^ i2;
    }

    static {
        GenericGF aVar = new GenericGF(301, 256, 1);
        f23920f = aVar;
        f23921g = aVar;
    }

    public GenericGF(int i, int i2, int i3) {
        this.f23928n = i;
        this.f23927m = i2;
        this.f23929o = i3;
        this.f23923i = new int[i2];
        this.f23924j = new int[i2];
        int i4 = 1;
        for (int i5 = 0; i5 < i2; i5++) {
            this.f23923i[i5] = i4;
            i4 <<= 1;
            if (i4 >= i2) {
                i4 = (i4 ^ i) & (i2 - 1);
            }
        }
        for (int i6 = 0; i6 < i2 - 1; i6++) {
            this.f23924j[this.f23923i[i6]] = i6;
        }
        this.f23925k = new GenericGFPoly(this, new int[]{0});
        this.f23926l = new GenericGFPoly(this, new int[]{1});
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public GenericGFPoly m13040a() {
        return this.f23925k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public GenericGFPoly m13037b() {
        return this.f23926l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public GenericGFPoly m13038a(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException();
        } else if (i2 == 0) {
            return this.f23925k;
        } else {
            int[] iArr = new int[i + 1];
            iArr[0] = i2;
            return new GenericGFPoly(this, iArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m13039a(int i) {
        return this.f23923i[i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m13036b(int i) {
        if (i != 0) {
            return this.f23924j[i];
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m13033c(int i) {
        if (i != 0) {
            return this.f23923i[(this.f23927m - this.f23924j[i]) - 1];
        }
        throw new ArithmeticException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m13032c(int i, int i2) {
        if (i == 0 || i2 == 0) {
            return 0;
        }
        int[] iArr = this.f23923i;
        int[] iArr2 = this.f23924j;
        return iArr[(iArr2[i] + iArr2[i2]) % (this.f23927m - 1)];
    }

    /* renamed from: c */
    public int m13034c() {
        return this.f23927m;
    }

    /* renamed from: d */
    public int m13031d() {
        return this.f23929o;
    }

    public String toString() {
        return "GF(0x" + Integer.toHexString(this.f23928n) + ',' + this.f23927m + ')';
    }
}
