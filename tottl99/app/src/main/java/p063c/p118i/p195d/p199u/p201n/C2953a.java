package p063c.p118i.p195d.p199u.p201n;

import com.p381uc.crashsdk.export.LogType;

/* renamed from: c.i.d.u.n.a */
/* loaded from: classes.dex */
public final class C2953a {

    /* renamed from: c */
    public static final C2953a f12547c;

    /* renamed from: f */
    public static final C2953a f12550f;

    /* renamed from: g */
    public static final C2953a f12551g;

    /* renamed from: h */
    public static final C2953a f12552h;

    /* renamed from: i */
    private final int[] f12553i;

    /* renamed from: j */
    private final int[] f12554j;

    /* renamed from: k */
    private final C2954b f12555k;

    /* renamed from: l */
    private final C2954b f12556l;

    /* renamed from: m */
    private final int f12557m;

    /* renamed from: n */
    private final int f12558n;

    /* renamed from: o */
    private final int f12559o;

    /* renamed from: a */
    public static final C2953a f12545a = new C2953a(4201, 4096, 1);

    /* renamed from: b */
    public static final C2953a f12546b = new C2953a(1033, 1024, 1);

    /* renamed from: d */
    public static final C2953a f12548d = new C2953a(19, 16, 1);

    /* renamed from: e */
    public static final C2953a f12549e = new C2953a(285, LogType.UNEXP, 0);

    static {
        C2953a c2953a = new C2953a(67, 64, 1);
        f12547c = c2953a;
        C2953a c2953a2 = new C2953a(301, LogType.UNEXP, 1);
        f12550f = c2953a2;
        f12551g = c2953a2;
        f12552h = c2953a;
    }

    public C2953a(int i, int i2, int i3) {
        this.f12558n = i;
        this.f12557m = i2;
        this.f12559o = i3;
        this.f12553i = new int[i2];
        this.f12554j = new int[i2];
        int i4 = 1;
        for (int i5 = 0; i5 < i2; i5++) {
            this.f12553i[i5] = i4;
            i4 <<= 1;
            if (i4 >= i2) {
                i4 = (i4 ^ i) & (i2 - 1);
            }
        }
        for (int i6 = 0; i6 < i2 - 1; i6++) {
            this.f12554j[this.f12553i[i6]] = i6;
        }
        this.f12555k = new C2954b(this, new int[]{0});
        this.f12556l = new C2954b(this, new int[]{1});
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m14104a(int i, int i2) {
        return i ^ i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public C2954b mo10230b(int i, int i2) {
        if (i >= 0) {
            if (i2 == 0) {
                return this.f12555k;
            }
            int[] iArr = new int[i + 1];
            iArr[0] = i2;
            return new C2954b(this, iArr);
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int mo10231c(int i) {
        return this.f12553i[i];
    }

    /* renamed from: d */
    public int mo10232d() {
        return this.f12559o;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public C2954b mo10233e() {
        return this.f12556l;
    }

    /* renamed from: f */
    public int mo10234f() {
        return this.f12557m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public C2954b mo10235g() {
        return this.f12555k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public int mo10236h(int i) {
        if (i != 0) {
            return this.f12553i[(this.f12557m - this.f12554j[i]) - 1];
        }
        throw new ArithmeticException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public int mo10237i(int i) {
        if (i != 0) {
            return this.f12554j[i];
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public int mo10238j(int i, int i2) {
        if (i == 0 || i2 == 0) {
            return 0;
        }
        int[] iArr = this.f12553i;
        int[] iArr2 = this.f12554j;
        return iArr[(iArr2[i] + iArr2[i2]) % (this.f12557m - 1)];
    }

    public String toString() {
        return "GF(0x" + Integer.toHexString(this.f12558n) + ',' + this.f12557m + ')';
    }
}
