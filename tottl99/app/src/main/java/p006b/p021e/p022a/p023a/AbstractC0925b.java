package p006b.p021e.p022a.p023a;

/* renamed from: b.e.a.a.b */
/* loaded from: classes.dex */
public abstract class AbstractC0925b {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.e.a.a.b$a */
    /* loaded from: classes.dex */
    public static class C0926a extends AbstractC0925b {

        /* renamed from: a */
        double f4959a;

        /* renamed from: b */
        double[] f4960b;

        C0926a(double d, double[] dArr) {
            this.f4959a = d;
            this.f4960b = dArr;
        }

        @Override // p006b.p021e.p022a.p023a.AbstractC0925b
        /* renamed from: c */
        public double mo5412c(double d, int i) {
            return this.f4960b[i];
        }

        @Override // p006b.p021e.p022a.p023a.AbstractC0925b
        /* renamed from: d */
        public void mo5413d(double d, double[] dArr) {
            double[] dArr2 = this.f4960b;
            System.arraycopy(dArr2, 0, dArr, 0, dArr2.length);
        }

        @Override // p006b.p021e.p022a.p023a.AbstractC0925b
        /* renamed from: e */
        public void mo5414e(double d, float[] fArr) {
            int i = 0;
            while (true) {
                double[] dArr = this.f4960b;
                if (i < dArr.length) {
                    fArr[i] = (float) dArr[i];
                    i++;
                } else {
                    return;
                }
            }
        }

        @Override // p006b.p021e.p022a.p023a.AbstractC0925b
        /* renamed from: f */
        public double mo5415f(double d, int i) {
            return 0.0d;
        }

        @Override // p006b.p021e.p022a.p023a.AbstractC0925b
        /* renamed from: g */
        public void mo5416g(double d, double[] dArr) {
            for (int i = 0; i < this.f4960b.length; i++) {
                dArr[i] = 0.0d;
            }
        }

        @Override // p006b.p021e.p022a.p023a.AbstractC0925b
        /* renamed from: h */
        public double[] mo5417h() {
            return new double[]{this.f4959a};
        }
    }

    /* renamed from: a */
    public static AbstractC0925b m5178a(int i, double[] dArr, double[][] dArr2) {
        if (dArr.length == 1) {
            i = 2;
        }
        return i != 0 ? i != 2 ? new C0929d(dArr, dArr2) : new C0926a(dArr[0], dArr2[0]) : new C0930e(dArr, dArr2);
    }

    /* renamed from: b */
    public static AbstractC0925b m5179b(int[] iArr, double[] dArr, double[][] dArr2) {
        return new C0923a(iArr, dArr, dArr2);
    }

    /* renamed from: c */
    public abstract double mo5412c(double d, int i);

    /* renamed from: d */
    public abstract void mo5413d(double d, double[] dArr);

    /* renamed from: e */
    public abstract void mo5414e(double d, float[] fArr);

    /* renamed from: f */
    public abstract double mo5415f(double d, int i);

    /* renamed from: g */
    public abstract void mo5416g(double d, double[] dArr);

    /* renamed from: h */
    public abstract double[] mo5417h();
}
