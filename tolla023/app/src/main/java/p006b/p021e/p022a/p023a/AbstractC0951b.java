package p006b.p021e.p022a.p023a;

/* renamed from: b.e.a.a.b */
/* loaded from: classes.dex */
public abstract class AbstractC0951b {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.e.a.a.b$a */
    /* loaded from: classes.dex */
    public static class C0952a extends AbstractC0951b {

        /* renamed from: a */
        double f4950a;

        /* renamed from: b */
        double[] f4951b;

        C0952a(double d, double[] dArr) {
            this.f4950a = d;
            this.f4951b = dArr;
        }

        @Override // p006b.p021e.p022a.p023a.AbstractC0951b
        /* renamed from: c */
        public double mo23540c(double d, int i) {
            return this.f4951b[i];
        }

        @Override // p006b.p021e.p022a.p023a.AbstractC0951b
        /* renamed from: d */
        public void mo23539d(double d, double[] dArr) {
            double[] dArr2 = this.f4951b;
            System.arraycopy(dArr2, 0, dArr, 0, dArr2.length);
        }

        @Override // p006b.p021e.p022a.p023a.AbstractC0951b
        /* renamed from: e */
        public void mo23538e(double d, float[] fArr) {
            int i = 0;
            while (true) {
                double[] dArr = this.f4951b;
                if (i < dArr.length) {
                    fArr[i] = (float) dArr[i];
                    i++;
                } else {
                    return;
                }
            }
        }

        @Override // p006b.p021e.p022a.p023a.AbstractC0951b
        /* renamed from: f */
        public double mo23537f(double d, int i) {
            return 0.0d;
        }

        @Override // p006b.p021e.p022a.p023a.AbstractC0951b
        /* renamed from: g */
        public void mo23536g(double d, double[] dArr) {
            for (int i = 0; i < this.f4951b.length; i++) {
                dArr[i] = 0.0d;
            }
        }

        @Override // p006b.p021e.p022a.p023a.AbstractC0951b
        /* renamed from: h */
        public double[] mo23535h() {
            return new double[]{this.f4950a};
        }
    }

    /* renamed from: a */
    public static AbstractC0951b m23547a(int i, double[] dArr, double[][] dArr2) {
        if (dArr.length == 1) {
            i = 2;
        }
        return i != 0 ? i != 2 ? new C0955d(dArr, dArr2) : new C0952a(dArr[0], dArr2[0]) : new C0956e(dArr, dArr2);
    }

    /* renamed from: b */
    public static AbstractC0951b m23546b(int[] iArr, double[] dArr, double[][] dArr2) {
        return new C0949a(iArr, dArr, dArr2);
    }

    /* renamed from: c */
    public abstract double mo23540c(double d, int i);

    /* renamed from: d */
    public abstract void mo23539d(double d, double[] dArr);

    /* renamed from: e */
    public abstract void mo23538e(double d, float[] fArr);

    /* renamed from: f */
    public abstract double mo23537f(double d, int i);

    /* renamed from: g */
    public abstract void mo23536g(double d, double[] dArr);

    /* renamed from: h */
    public abstract double[] mo23535h();
}
