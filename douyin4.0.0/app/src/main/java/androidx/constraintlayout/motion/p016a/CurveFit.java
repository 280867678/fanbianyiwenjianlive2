package androidx.constraintlayout.motion.p016a;

/* renamed from: androidx.constraintlayout.motion.a.b */
/* loaded from: classes.dex */
public abstract class CurveFit {

    /* renamed from: f */
    public static final int f1969f = 0;

    /* renamed from: g */
    public static final int f1970g = 1;

    /* renamed from: h */
    public static final int f1971h = 2;

    /* renamed from: a */
    public abstract double mo42050a(double d, int i);

    /* renamed from: a */
    public abstract void mo42049a(double d, double[] dArr);

    /* renamed from: a */
    public abstract void mo42048a(double d, float[] fArr);

    /* renamed from: a */
    public abstract double[] mo42052a();

    /* renamed from: b */
    public abstract double mo42046b(double d, int i);

    /* renamed from: b */
    public abstract void mo42045b(double d, double[] dArr);

    /* renamed from: a */
    public static CurveFit m42072a(int i, double[] dArr, double[][] dArr2) {
        if (dArr.length == 1) {
            i = 2;
        }
        if (i == 0) {
            return new MonotonicCurveFit(dArr, dArr2);
        }
        if (i != 2) {
            return new LinearCurveFit(dArr, dArr2);
        }
        return new C0307a(dArr[0], dArr2[0]);
    }

    /* renamed from: a */
    public static CurveFit m42071a(int[] iArr, double[] dArr, double[][] dArr2) {
        return new ArcCurveFit(iArr, dArr, dArr2);
    }

    /* compiled from: CurveFit.java */
    /* renamed from: androidx.constraintlayout.motion.a.b$a */
    /* loaded from: classes.dex */
    static class C0307a extends CurveFit {

        /* renamed from: a */
        double f1972a;

        /* renamed from: b */
        double[] f1973b;

        @Override // androidx.constraintlayout.motion.p016a.CurveFit
        /* renamed from: b */
        public double mo42046b(double d, int i) {
            return 0.0d;
        }

        C0307a(double d, double[] dArr) {
            this.f1972a = d;
            this.f1973b = dArr;
        }

        @Override // androidx.constraintlayout.motion.p016a.CurveFit
        /* renamed from: a */
        public void mo42049a(double d, double[] dArr) {
            double[] dArr2 = this.f1973b;
            System.arraycopy(dArr2, 0, dArr, 0, dArr2.length);
        }

        @Override // androidx.constraintlayout.motion.p016a.CurveFit
        /* renamed from: a */
        public void mo42048a(double d, float[] fArr) {
            int i = 0;
            while (true) {
                double[] dArr = this.f1973b;
                if (i < dArr.length) {
                    fArr[i] = (float) dArr[i];
                    i++;
                } else {
                    return;
                }
            }
        }

        @Override // androidx.constraintlayout.motion.p016a.CurveFit
        /* renamed from: a */
        public double mo42050a(double d, int i) {
            return this.f1973b[i];
        }

        @Override // androidx.constraintlayout.motion.p016a.CurveFit
        /* renamed from: b */
        public void mo42045b(double d, double[] dArr) {
            for (int i = 0; i < this.f1973b.length; i++) {
                dArr[i] = 0.0d;
            }
        }

        @Override // androidx.constraintlayout.motion.p016a.CurveFit
        /* renamed from: a */
        public double[] mo42052a() {
            return new double[]{this.f1972a};
        }
    }
}
