package p063c.p120j.p197d.p213y.p214d.p215k;

/* renamed from: c.j.d.y.d.k.b */
/* loaded from: classes.dex */
public final class C3082b {

    /* renamed from: a */
    public static final C3082b f12795a = new C3082b(929, 3);

    /* renamed from: b */
    private final int[] f12796b;

    /* renamed from: c */
    private final int[] f12797c;

    /* renamed from: d */
    private final C3083c f12798d;

    /* renamed from: e */
    private final C3083c f12799e;

    /* renamed from: f */
    private final int f12800f;

    private C3082b(int i, int i2) {
        this.f12800f = i;
        this.f12796b = new int[i];
        this.f12797c = new int[i];
        int i3 = 1;
        for (int i4 = 0; i4 < i; i4++) {
            this.f12796b[i4] = i3;
            i3 = (i3 * i2) % i;
        }
        for (int i5 = 0; i5 < i - 1; i5++) {
            this.f12797c[this.f12796b[i5]] = i5;
        }
        this.f12798d = new C3083c(this, new int[]{0});
        this.f12799e = new C3083c(this, new int[]{1});
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m16254a(int i, int i2) {
        return (i + i2) % this.f12800f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public C3083c m16253b(int i, int i2) {
        if (i >= 0) {
            if (i2 == 0) {
                return this.f12798d;
            }
            int[] iArr = new int[i + 1];
            iArr[0] = i2;
            return new C3083c(this, iArr);
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m16252c(int i) {
        return this.f12796b[i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public C3083c m16251d() {
        return this.f12799e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public int m16250e() {
        return this.f12800f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public C3083c m16249f() {
        return this.f12798d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public int m16248g(int i) {
        if (i != 0) {
            return this.f12796b[(this.f12800f - this.f12797c[i]) - 1];
        }
        throw new ArithmeticException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public int m16247h(int i) {
        if (i != 0) {
            return this.f12797c[i];
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public int m16246i(int i, int i2) {
        if (i == 0 || i2 == 0) {
            return 0;
        }
        int[] iArr = this.f12796b;
        int[] iArr2 = this.f12797c;
        return iArr[(iArr2[i] + iArr2[i2]) % (this.f12800f - 1)];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public int m16245j(int i, int i2) {
        int i3 = this.f12800f;
        return ((i + i3) - i2) % i3;
    }
}
