package com.google.zxing.common.reedsolomon;

/* renamed from: com.google.zxing.common.reedsolomon.a */
/* loaded from: classes4.dex */
public final class C7071a {

    /* renamed from: f */
    public static final C7071a f23274f;

    /* renamed from: g */
    public static final C7071a f23275g;

    /* renamed from: i */
    private final int[] f23277i;

    /* renamed from: j */
    private final int[] f23278j;

    /* renamed from: k */
    private final C7072b f23279k;

    /* renamed from: l */
    private final C7072b f23280l;

    /* renamed from: m */
    private final int f23281m;

    /* renamed from: n */
    private final int f23282n;

    /* renamed from: o */
    private final int f23283o;

    /* renamed from: a */
    public static final C7071a f23269a = new C7071a(4201, 4096, 1);

    /* renamed from: b */
    public static final C7071a f23270b = new C7071a(1033, 1024, 1);

    /* renamed from: c */
    public static final C7071a f23271c = new C7071a(67, 64, 1);

    /* renamed from: d */
    public static final C7071a f23272d = new C7071a(19, 16, 1);

    /* renamed from: e */
    public static final C7071a f23273e = new C7071a(285, 256, 0);

    /* renamed from: h */
    public static final C7071a f23276h = f23271c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static int m46724b(int i, int i2) {
        return i ^ i2;
    }

    static {
        C7071a aVar = new C7071a(301, 256, 1);
        f23274f = aVar;
        f23275g = aVar;
    }

    public C7071a(int i, int i2, int i3) {
        this.f23282n = i;
        this.f23281m = i2;
        this.f23283o = i3;
        this.f23277i = new int[i2];
        this.f23278j = new int[i2];
        int i4 = 1;
        for (int i5 = 0; i5 < i2; i5++) {
            this.f23277i[i5] = i4;
            i4 <<= 1;
            if (i4 >= i2) {
                i4 = (i4 ^ i) & (i2 - 1);
            }
        }
        for (int i6 = 0; i6 < i2 - 1; i6++) {
            this.f23278j[this.f23277i[i6]] = i6;
        }
        this.f23279k = new C7072b(this, new int[]{0});
        this.f23280l = new C7072b(this, new int[]{1});
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public C7072b m46729a() {
        return this.f23279k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public C7072b m46726b() {
        return this.f23280l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public C7072b m46727a(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException();
        } else if (i2 == 0) {
            return this.f23279k;
        } else {
            int[] iArr = new int[i + 1];
            iArr[0] = i2;
            return new C7072b(this, iArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m46728a(int i) {
        return this.f23277i[i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m46725b(int i) {
        if (i != 0) {
            return this.f23278j[i];
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m46722c(int i) {
        if (i != 0) {
            return this.f23277i[(this.f23281m - this.f23278j[i]) - 1];
        }
        throw new ArithmeticException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m46721c(int i, int i2) {
        if (i == 0 || i2 == 0) {
            return 0;
        }
        int[] iArr = this.f23277i;
        int[] iArr2 = this.f23278j;
        return iArr[(iArr2[i] + iArr2[i2]) % (this.f23281m - 1)];
    }

    /* renamed from: c */
    public int m46723c() {
        return this.f23281m;
    }

    /* renamed from: d */
    public int m46720d() {
        return this.f23283o;
    }

    public String toString() {
        return "GF(0x" + Integer.toHexString(this.f23282n) + ',' + this.f23281m + ')';
    }
}
