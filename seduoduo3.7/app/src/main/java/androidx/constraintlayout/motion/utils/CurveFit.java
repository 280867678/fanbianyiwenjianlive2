package androidx.constraintlayout.motion.utils;

/* loaded from: classes.dex */
public abstract class CurveFit {

    /* loaded from: classes.dex */
    static class Constant extends CurveFit {

        /* renamed from: a */
        public double f1615a;

        /* renamed from: b */
        public double[] f1616b;

        public Constant(double d, double[] dArr) {
            this.f1615a = d;
            this.f1616b = dArr;
        }

        @Override // androidx.constraintlayout.motion.utils.CurveFit
        /* renamed from: a */
        public void mo41386a(double d, double[] dArr) {
            double[] dArr2 = this.f1616b;
            System.arraycopy(dArr2, 0, dArr, 0, dArr2.length);
        }

        @Override // androidx.constraintlayout.motion.utils.CurveFit
        /* renamed from: b */
        public double mo41383b(double d, int i) {
            return 0.0d;
        }

        @Override // androidx.constraintlayout.motion.utils.CurveFit
        /* renamed from: b */
        public void mo41382b(double d, double[] dArr) {
            for (int i = 0; i < this.f1616b.length; i++) {
                dArr[i] = 0.0d;
            }
        }

        @Override // androidx.constraintlayout.motion.utils.CurveFit
        /* renamed from: a */
        public void mo41385a(double d, float[] fArr) {
            int i = 0;
            while (true) {
                double[] dArr = this.f1616b;
                if (i < dArr.length) {
                    fArr[i] = (float) dArr[i];
                    i++;
                } else {
                    return;
                }
            }
        }

        @Override // androidx.constraintlayout.motion.utils.CurveFit
        /* renamed from: a */
        public double mo41387a(double d, int i) {
            return this.f1616b[i];
        }

        @Override // androidx.constraintlayout.motion.utils.CurveFit
        /* renamed from: a */
        public double[] mo41389a() {
            return new double[]{this.f1615a};
        }
    }

    /* renamed from: a */
    public static CurveFit m41396a(int i, double[] dArr, double[][] dArr2) {
        if (dArr.length == 1) {
            i = 2;
        }
        if (i == 0) {
            return new MonotonicCurveFit(dArr, dArr2);
        }
        if (i != 2) {
            return new LinearCurveFit(dArr, dArr2);
        }
        return new Constant(dArr[0], dArr2[0]);
    }

    /* renamed from: a */
    public abstract double mo41387a(double d, int i);

    /* renamed from: a */
    public abstract void mo41386a(double d, double[] dArr);

    /* renamed from: a */
    public abstract void mo41385a(double d, float[] fArr);

    /* renamed from: a */
    public abstract double[] mo41389a();

    /* renamed from: b */
    public abstract double mo41383b(double d, int i);

    /* renamed from: b */
    public abstract void mo41382b(double d, double[] dArr);

    /* renamed from: a */
    public static CurveFit m41395a(int[] iArr, double[] dArr, double[][] dArr2) {
        return new ArcCurveFit(iArr, dArr, dArr2);
    }
}
