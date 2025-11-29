package p063c.p118i.p195d.p211y.p212d.p213k;

/* renamed from: c.i.d.y.d.k.b */
/* loaded from: classes.dex */
public final class C3040b {

    /* renamed from: a */
    public static final C3040b f12761a = new C3040b(929, 3);

    /* renamed from: b */
    private final int[] f12762b;

    /* renamed from: c */
    private final int[] f12763c;

    /* renamed from: d */
    private final C3041c f12764d;

    /* renamed from: e */
    private final C3041c f12765e;

    /* renamed from: f */
    private final int f12766f;

    private C3040b(int i, int i2) {
        this.f12766f = i;
        this.f12762b = new int[i];
        this.f12763c = new int[i];
        int i3 = 1;
        for (int i4 = 0; i4 < i; i4++) {
            this.f12762b[i4] = i3;
            i3 = (i3 * i2) % i;
        }
        for (int i5 = 0; i5 < i - 1; i5++) {
            this.f12763c[this.f12762b[i5]] = i5;
        }
        this.f12764d = new C3041c(this, new int[]{0});
        this.f12765e = new C3041c(this, new int[]{1});
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int mo10415a(int i, int i2) {
        return (i + i2) % this.f12766f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public C3041c mo10416b(int i, int i2) {
        if (i >= 0) {
            if (i2 == 0) {
                return this.f12764d;
            }
            int[] iArr = new int[i + 1];
            iArr[0] = i2;
            return new C3041c(this, iArr);
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int mo10417c(int i) {
        return this.f12762b[i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public C3041c mo10418d() {
        return this.f12765e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public int mo10419e() {
        return this.f12766f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public C3041c mo10420f() {
        return this.f12764d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public int mo10421g(int i) {
        if (i != 0) {
            return this.f12762b[(this.f12766f - this.f12763c[i]) - 1];
        }
        throw new ArithmeticException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public int mo10422h(int i) {
        if (i != 0) {
            return this.f12763c[i];
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public int mo10423i(int i, int i2) {
        if (i == 0 || i2 == 0) {
            return 0;
        }
        int[] iArr = this.f12762b;
        int[] iArr2 = this.f12763c;
        return iArr[(iArr2[i] + iArr2[i2]) % (this.f12766f - 1)];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public int mo10424j(int i, int i2) {
        int i3 = this.f12766f;
        return ((i + i3) - i2) % i3;
    }
}
