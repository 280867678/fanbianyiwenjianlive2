package p067e.p170j.p222b.p239t.p240e.p241j;

/* renamed from: e.j.b.t.e.j.b */
/* loaded from: classes.dex */
public final class ModulusGF {

    /* renamed from: f */
    public static final ModulusGF f16935f = new ModulusGF(929, 3);

    /* renamed from: a */
    public final int[] f16936a;

    /* renamed from: b */
    public final int[] f16937b;

    /* renamed from: c */
    public final ModulusPoly f16938c;

    /* renamed from: d */
    public final ModulusPoly f16939d;

    /* renamed from: e */
    public final int f16940e;

    public ModulusGF(int i, int i2) {
        this.f16940e = i;
        this.f16936a = new int[i];
        this.f16937b = new int[i];
        int i3 = 1;
        for (int i4 = 0; i4 < i; i4++) {
            this.f16936a[i4] = i3;
            i3 = (i3 * i2) % i;
        }
        for (int i5 = 0; i5 < i - 1; i5++) {
            this.f16937b[this.f16936a[i5]] = i5;
        }
        this.f16938c = new ModulusPoly(this, new int[]{0});
        this.f16939d = new ModulusPoly(this, new int[]{1});
    }

    /* renamed from: a */
    public ModulusPoly m5341a() {
        return this.f16939d;
    }

    /* renamed from: b */
    public ModulusPoly m5336b(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException();
        } else if (i2 == 0) {
            return this.f16938c;
        } else {
            int[] iArr = new int[i + 1];
            iArr[0] = i2;
            return new ModulusPoly(this, iArr);
        }
    }

    /* renamed from: c */
    public ModulusPoly m5335c() {
        return this.f16938c;
    }

    /* renamed from: d */
    public int m5332d(int i, int i2) {
        int i3 = this.f16940e;
        return ((i + i3) - i2) % i3;
    }

    /* renamed from: a */
    public int m5339a(int i, int i2) {
        return (i + i2) % this.f16940e;
    }

    /* renamed from: c */
    public int m5334c(int i) {
        if (i != 0) {
            return this.f16937b[i];
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: a */
    public int m5340a(int i) {
        return this.f16936a[i];
    }

    /* renamed from: c */
    public int m5333c(int i, int i2) {
        if (i == 0 || i2 == 0) {
            return 0;
        }
        int[] iArr = this.f16936a;
        int[] iArr2 = this.f16937b;
        return iArr[(iArr2[i] + iArr2[i2]) % (this.f16940e - 1)];
    }

    /* renamed from: b */
    public int m5337b(int i) {
        if (i != 0) {
            return this.f16936a[(this.f16940e - this.f16937b[i]) - 1];
        }
        throw new ArithmeticException();
    }

    /* renamed from: b */
    public int m5338b() {
        return this.f16940e;
    }
}
