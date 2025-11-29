package p006b.p021e.p022a.p023a;

/* renamed from: b.e.a.a.b */
/* loaded from: classes.dex */
public abstract class AbstractC0943b {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.e.a.a.b$a */
    /* loaded from: classes.dex */
    public static class C0944a extends AbstractC0943b {

        /* renamed from: a */
        double f4965a;

        /* renamed from: b */
        double[] f4966b;

        C0944a(double d, double[] dArr) {
            this.f4965a = d;
            this.f4966b = dArr;
        }

        @Override // p006b.p021e.p022a.p023a.AbstractC0943b
        /* renamed from: c */
        public double mo22495c(double d, int i) {
            return this.f4966b[i];
        }

        @Override // p006b.p021e.p022a.p023a.AbstractC0943b
        /* renamed from: d */
        public void mo22494d(double d, double[] dArr) {
            double[] dArr2 = this.f4966b;
            System.arraycopy(dArr2, 0, dArr, 0, dArr2.length);
        }

        @Override // p006b.p021e.p022a.p023a.AbstractC0943b
        /* renamed from: e */
        public void mo22493e(double d, float[] fArr) {
            int i = 0;
            while (true) {
                double[] dArr = this.f4966b;
                if (i < dArr.length) {
                    fArr[i] = (float) dArr[i];
                    i++;
                } else {
                    return;
                }
            }
        }

        @Override // p006b.p021e.p022a.p023a.AbstractC0943b
        /* renamed from: f */
        public double mo22492f(double d, int i) {
            return 0.0d;
        }

        @Override // p006b.p021e.p022a.p023a.AbstractC0943b
        /* renamed from: g */
        public void mo22491g(double d, double[] dArr) {
            for (int i = 0; i < this.f4966b.length; i++) {
                dArr[i] = 0.0d;
            }
        }

        @Override // p006b.p021e.p022a.p023a.AbstractC0943b
        /* renamed from: h */
        public double[] mo22490h() {
            return new double[]{this.f4965a};
        }
    }

    /* renamed from: a */
    public static AbstractC0943b m22502a(int i, double[] dArr, double[][] dArr2) {
        if (dArr.length == 1) {
            i = 2;
        }
        return i != 0 ? i != 2 ? new C0947d(dArr, dArr2) : new C0944a(dArr[0], dArr2[0]) : new C0948e(dArr, dArr2);
    }

    /* renamed from: b */
    public static AbstractC0943b m22501b(int[] iArr, double[] dArr, double[][] dArr2) {
        return new C0941a(iArr, dArr, dArr2);
    }

    /* renamed from: c */
    public abstract double mo22495c(double d, int i);

    /* renamed from: d */
    public abstract void mo22494d(double d, double[] dArr);

    /* renamed from: e */
    public abstract void mo22493e(double d, float[] fArr);

    /* renamed from: f */
    public abstract double mo22492f(double d, int i);

    /* renamed from: g */
    public abstract void mo22491g(double d, double[] dArr);

    /* renamed from: h */
    public abstract double[] mo22490h();
}
