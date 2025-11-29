package tencent.p674v;

/* renamed from: tencent.v.b */
/* loaded from: classes.dex */
public abstract class CurveFit {

    /* compiled from: CurveFit.java */
    /* renamed from: tencent.v.b$a */
    /* loaded from: classes.dex */
    public static class C5690a extends CurveFit {

        /* renamed from: a */
        public double f21605a;

        /* renamed from: b */
        public double[] f21606b;

        public C5690a(double d, double[] dArr) {
            this.f21605a = d;
            this.f21606b = dArr;
        }

        @Override // tencent.p674v.CurveFit
        /* renamed from: b */
        public double mo2971b(double d, int i) {
            return this.f21606b[i];
        }

        @Override // tencent.p674v.CurveFit
        /* renamed from: c */
        public void mo2970c(double d, double[] dArr) {
            double[] dArr2 = this.f21606b;
            System.arraycopy(dArr2, 0, dArr, 0, dArr2.length);
        }

        @Override // tencent.p674v.CurveFit
        /* renamed from: d */
        public void mo2969d(double d, float[] fArr) {
            int i = 0;
            while (true) {
                double[] dArr = this.f21606b;
                if (i < dArr.length) {
                    fArr[i] = (float) dArr[i];
                    i++;
                } else {
                    return;
                }
            }
        }

        @Override // tencent.p674v.CurveFit
        /* renamed from: e */
        public double mo2968e(double d, int i) {
            return 0.0d;
        }

        @Override // tencent.p674v.CurveFit
        /* renamed from: f */
        public void mo2967f(double d, double[] dArr) {
            for (int i = 0; i < this.f21606b.length; i++) {
                dArr[i] = 0.0d;
            }
        }

        @Override // tencent.p674v.CurveFit
        /* renamed from: g */
        public double[] mo2966g() {
            return new double[]{this.f21605a};
        }
    }

    /* renamed from: a */
    public static CurveFit m2977a(int i, double[] dArr, double[][] dArr2) {
        if (dArr.length == 1) {
            i = 2;
        }
        if (i == 0) {
            return new MonotonicCurveFit(dArr, dArr2);
        }
        if (i != 2) {
            return new LinearCurveFit(dArr, dArr2);
        }
        return new C5690a(dArr[0], dArr2[0]);
    }

    /* renamed from: b */
    public abstract double mo2971b(double d, int i);

    /* renamed from: c */
    public abstract void mo2970c(double d, double[] dArr);

    /* renamed from: d */
    public abstract void mo2969d(double d, float[] fArr);

    /* renamed from: e */
    public abstract double mo2968e(double d, int i);

    /* renamed from: f */
    public abstract void mo2967f(double d, double[] dArr);

    /* renamed from: g */
    public abstract double[] mo2966g();
}
