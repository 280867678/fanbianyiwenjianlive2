package p063c.p118i.p195d.p211y.p212d.p213k;

/* renamed from: c.i.d.y.d.k.b */
/* loaded from: classes.dex */
public final class C3058b {

    /* renamed from: a */
    public static final C3058b f12767a = new C3058b(929, 3);

    /* renamed from: b */
    private final int[] f12768b;

    /* renamed from: c */
    private final int[] f12769c;

    /* renamed from: d */
    private final C3059c f12770d;

    /* renamed from: e */
    private final C3059c f12771e;

    /* renamed from: f */
    private final int f12772f;

    private C3058b(int i, int i2) {
        this.f12772f = i;
        this.f12768b = new int[i];
        this.f12769c = new int[i];
        int i3 = 1;
        for (int i4 = 0; i4 < i; i4++) {
            this.f12768b[i4] = i3;
            i3 = (i3 * i2) % i;
        }
        for (int i5 = 0; i5 < i - 1; i5++) {
            this.f12769c[this.f12768b[i5]] = i5;
        }
        this.f12770d = new C3059c(this, new int[]{0});
        this.f12771e = new C3059c(this, new int[]{1});
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m15247a(int i, int i2) {
        return (i + i2) % this.f12772f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public C3059c m15246b(int i, int i2) {
        if (i >= 0) {
            if (i2 == 0) {
                return this.f12770d;
            }
            int[] iArr = new int[i + 1];
            iArr[0] = i2;
            return new C3059c(this, iArr);
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m15245c(int i) {
        return this.f12768b[i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public C3059c m15244d() {
        return this.f12771e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public int m15243e() {
        return this.f12772f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public C3059c m15242f() {
        return this.f12770d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public int m15241g(int i) {
        if (i != 0) {
            return this.f12768b[(this.f12772f - this.f12769c[i]) - 1];
        }
        throw new ArithmeticException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public int m15240h(int i) {
        if (i != 0) {
            return this.f12769c[i];
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public int m15239i(int i, int i2) {
        if (i == 0 || i2 == 0) {
            return 0;
        }
        int[] iArr = this.f12768b;
        int[] iArr2 = this.f12769c;
        return iArr[(iArr2[i] + iArr2[i2]) % (this.f12772f - 1)];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public int m15238j(int i, int i2) {
        int i3 = this.f12772f;
        return ((i + i3) - i2) % i3;
    }
}
