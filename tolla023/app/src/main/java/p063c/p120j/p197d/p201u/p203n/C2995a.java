package p063c.p120j.p197d.p201u.p203n;

import com.p385uc.crashsdk.export.LogType;

/* renamed from: c.j.d.u.n.a */
/* loaded from: classes.dex */
public final class C2995a {

    /* renamed from: c */
    public static final C2995a f12581c;

    /* renamed from: f */
    public static final C2995a f12584f;

    /* renamed from: g */
    public static final C2995a f12585g;

    /* renamed from: h */
    public static final C2995a f12586h;

    /* renamed from: i */
    private final int[] f12587i;

    /* renamed from: j */
    private final int[] f12588j;

    /* renamed from: k */
    private final C2996b f12589k;

    /* renamed from: l */
    private final C2996b f12590l;

    /* renamed from: m */
    private final int f12591m;

    /* renamed from: n */
    private final int f12592n;

    /* renamed from: o */
    private final int f12593o;

    /* renamed from: a */
    public static final C2995a f12579a = new C2995a(4201, 4096, 1);

    /* renamed from: b */
    public static final C2995a f12580b = new C2995a(1033, 1024, 1);

    /* renamed from: d */
    public static final C2995a f12582d = new C2995a(19, 16, 1);

    /* renamed from: e */
    public static final C2995a f12583e = new C2995a(285, LogType.UNEXP, 0);

    static {
        C2995a c2995a = new C2995a(67, 64, 1);
        f12581c = c2995a;
        C2995a c2995a2 = new C2995a(301, LogType.UNEXP, 1);
        f12584f = c2995a2;
        f12585g = c2995a2;
        f12586h = c2995a;
    }

    public C2995a(int i, int i2, int i3) {
        this.f12592n = i;
        this.f12591m = i2;
        this.f12593o = i3;
        this.f12587i = new int[i2];
        this.f12588j = new int[i2];
        int i4 = 1;
        for (int i5 = 0; i5 < i2; i5++) {
            this.f12587i[i5] = i4;
            i4 <<= 1;
            if (i4 >= i2) {
                i4 = (i4 ^ i) & (i2 - 1);
            }
        }
        for (int i6 = 0; i6 < i2 - 1; i6++) {
            this.f12588j[this.f12587i[i6]] = i6;
        }
        this.f12589k = new C2996b(this, new int[]{0});
        this.f12590l = new C2996b(this, new int[]{1});
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m16623a(int i, int i2) {
        return i ^ i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public C2996b m16622b(int i, int i2) {
        if (i >= 0) {
            if (i2 == 0) {
                return this.f12589k;
            }
            int[] iArr = new int[i + 1];
            iArr[0] = i2;
            return new C2996b(this, iArr);
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m16621c(int i) {
        return this.f12587i[i];
    }

    /* renamed from: d */
    public int m16620d() {
        return this.f12593o;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public C2996b m16619e() {
        return this.f12590l;
    }

    /* renamed from: f */
    public int m16618f() {
        return this.f12591m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public C2996b m16617g() {
        return this.f12589k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public int m16616h(int i) {
        if (i != 0) {
            return this.f12587i[(this.f12591m - this.f12588j[i]) - 1];
        }
        throw new ArithmeticException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public int m16615i(int i) {
        if (i != 0) {
            return this.f12588j[i];
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public int m16614j(int i, int i2) {
        if (i == 0 || i2 == 0) {
            return 0;
        }
        int[] iArr = this.f12587i;
        int[] iArr2 = this.f12588j;
        return iArr[(iArr2[i] + iArr2[i2]) % (this.f12591m - 1)];
    }

    public String toString() {
        return "GF(0x" + Integer.toHexString(this.f12592n) + ',' + this.f12591m + ')';
    }
}
