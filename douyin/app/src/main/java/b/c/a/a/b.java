package b.c.a.a;

/* compiled from: CurveFit.java */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    public static final int f2456a = 0;

    /* renamed from: b  reason: collision with root package name */
    public static final int f2457b = 1;

    /* renamed from: c  reason: collision with root package name */
    public static final int f2458c = 2;

    /* compiled from: CurveFit.java */
    /* loaded from: classes.dex */
    static class a extends b {

        /* renamed from: d  reason: collision with root package name */
        double f2459d;
        double[] e;

        a(double d2, double[] dArr) {
            this.f2459d = d2;
            this.e = dArr;
        }

        @Override // b.c.a.a.b
        public void a(double d2, double[] dArr) {
            double[] dArr2 = this.e;
            System.arraycopy(dArr2, 0, dArr, 0, dArr2.length);
        }

        @Override // b.c.a.a.b
        public double b(double d2, int i) {
            return 0.0d;
        }

        @Override // b.c.a.a.b
        public void b(double d2, double[] dArr) {
            for (int i = 0; i < this.e.length; i++) {
                dArr[i] = 0.0d;
            }
        }

        @Override // b.c.a.a.b
        public void a(double d2, float[] fArr) {
            int i = 0;
            while (true) {
                double[] dArr = this.e;
                if (i < dArr.length) {
                    fArr[i] = (float) dArr[i];
                    i++;
                } else {
                    return;
                }
            }
        }

        @Override // b.c.a.a.b
        public double a(double d2, int i) {
            return this.e[i];
        }

        @Override // b.c.a.a.b
        public double[] a() {
            return new double[]{this.f2459d};
        }
    }

    public static b a(int i, double[] dArr, double[][] dArr2) {
        if (dArr.length == 1) {
            i = 2;
        }
        if (i == 0) {
            return new f(dArr, dArr2);
        }
        if (i != 2) {
            return new e(dArr, dArr2);
        }
        return new a(dArr[0], dArr2[0]);
    }

    public abstract double a(double d2, int i);

    public abstract void a(double d2, double[] dArr);

    public abstract void a(double d2, float[] fArr);

    public abstract double[] a();

    public abstract double b(double d2, int i);

    public abstract void b(double d2, double[] dArr);

    public static b a(int[] iArr, double[] dArr, double[][] dArr2) {
        return new b.c.a.a.a(iArr, dArr, dArr2);
    }
}
