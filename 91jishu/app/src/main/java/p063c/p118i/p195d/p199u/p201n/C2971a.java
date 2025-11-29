package p063c.p118i.p195d.p199u.p201n;

import com.p380uc.crashsdk.export.LogType;

/* renamed from: c.i.d.u.n.a */
/* loaded from: classes.dex */
public final class C2971a {

    /* renamed from: c */
    public static final C2971a f12553c;

    /* renamed from: f */
    public static final C2971a f12556f;

    /* renamed from: g */
    public static final C2971a f12557g;

    /* renamed from: h */
    public static final C2971a f12558h;

    /* renamed from: i */
    private final int[] f12559i;

    /* renamed from: j */
    private final int[] f12560j;

    /* renamed from: k */
    private final C2972b f12561k;

    /* renamed from: l */
    private final C2972b f12562l;

    /* renamed from: m */
    private final int f12563m;

    /* renamed from: n */
    private final int f12564n;

    /* renamed from: o */
    private final int f12565o;

    /* renamed from: a */
    public static final C2971a f12551a = new C2971a(4201, 4096, 1);

    /* renamed from: b */
    public static final C2971a f12552b = new C2971a(1033, 1024, 1);

    /* renamed from: d */
    public static final C2971a f12554d = new C2971a(19, 16, 1);

    /* renamed from: e */
    public static final C2971a f12555e = new C2971a(285, LogType.UNEXP, 0);

    static {
        C2971a c2971a = new C2971a(67, 64, 1);
        f12553c = c2971a;
        C2971a c2971a2 = new C2971a(301, LogType.UNEXP, 1);
        f12556f = c2971a2;
        f12557g = c2971a2;
        f12558h = c2971a;
    }

    public C2971a(int i, int i2, int i3) {
        this.f12564n = i;
        this.f12563m = i2;
        this.f12565o = i3;
        this.f12559i = new int[i2];
        this.f12560j = new int[i2];
        int i4 = 1;
        for (int i5 = 0; i5 < i2; i5++) {
            this.f12559i[i5] = i4;
            i4 <<= 1;
            if (i4 >= i2) {
                i4 = (i4 ^ i) & (i2 - 1);
            }
        }
        for (int i6 = 0; i6 < i2 - 1; i6++) {
            this.f12560j[this.f12559i[i6]] = i6;
        }
        this.f12561k = new C2972b(this, new int[]{0});
        this.f12562l = new C2972b(this, new int[]{1});
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m15616a(int i, int i2) {
        return i ^ i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public C2972b m15615b(int i, int i2) {
        if (i >= 0) {
            if (i2 == 0) {
                return this.f12561k;
            }
            int[] iArr = new int[i + 1];
            iArr[0] = i2;
            return new C2972b(this, iArr);
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m15614c(int i) {
        return this.f12559i[i];
    }

    /* renamed from: d */
    public int m15613d() {
        return this.f12565o;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public C2972b m15612e() {
        return this.f12562l;
    }

    /* renamed from: f */
    public int m15611f() {
        return this.f12563m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public C2972b m15610g() {
        return this.f12561k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public int m15609h(int i) {
        if (i != 0) {
            return this.f12559i[(this.f12563m - this.f12560j[i]) - 1];
        }
        throw new ArithmeticException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public int m15608i(int i) {
        if (i != 0) {
            return this.f12560j[i];
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public int m15607j(int i, int i2) {
        if (i == 0 || i2 == 0) {
            return 0;
        }
        int[] iArr = this.f12559i;
        int[] iArr2 = this.f12560j;
        return iArr[(iArr2[i] + iArr2[i2]) % (this.f12563m - 1)];
    }

    public String toString() {
        return "GF(0x" + Integer.toHexString(this.f12564n) + ',' + this.f12563m + ')';
    }
}
