package p006b.p021e.p022a.p023a;

/* renamed from: b.e.a.a.d */
/* loaded from: classes.dex */
public class C0955d extends AbstractC0951b {

    /* renamed from: a */
    private double[] f4961a;

    /* renamed from: b */
    private double[][] f4962b;

    /* renamed from: c */
    private double f4963c;

    public C0955d(double[] dArr, double[][] dArr2) {
        this.f4963c = Double.NaN;
        int length = dArr.length;
        int length2 = dArr2[0].length;
        this.f4961a = dArr;
        this.f4962b = dArr2;
        if (length2 > 2) {
            double d = 0.0d;
            double d2 = 0.0d;
            int i = 0;
            while (i < dArr.length) {
                double d3 = dArr2[i][0];
                double d4 = dArr2[i][0];
                if (i > 0) {
                    Math.hypot(d3 - d, d4 - d2);
                }
                i++;
                d = d3;
                d2 = d4;
            }
            this.f4963c = 0.0d;
        }
    }

    @Override // p006b.p021e.p022a.p023a.AbstractC0951b
    /* renamed from: c */
    public double mo23540c(double d, int i) {
        double[] dArr = this.f4961a;
        int length = dArr.length;
        int i2 = 0;
        if (d <= dArr[0]) {
            return this.f4962b[0][i];
        }
        int i3 = length - 1;
        if (d >= dArr[i3]) {
            return this.f4962b[i3][i];
        }
        while (i2 < i3) {
            double[] dArr2 = this.f4961a;
            if (d == dArr2[i2]) {
                return this.f4962b[i2][i];
            }
            int i4 = i2 + 1;
            if (d < dArr2[i4]) {
                double d2 = (d - dArr2[i2]) / (dArr2[i4] - dArr2[i2]);
                double[][] dArr3 = this.f4962b;
                return (dArr3[i2][i] * (1.0d - d2)) + (dArr3[i4][i] * d2);
            }
            i2 = i4;
        }
        return 0.0d;
    }

    @Override // p006b.p021e.p022a.p023a.AbstractC0951b
    /* renamed from: d */
    public void mo23539d(double d, double[] dArr) {
        double[] dArr2 = this.f4961a;
        int length = dArr2.length;
        int i = 0;
        int length2 = this.f4962b[0].length;
        if (d <= dArr2[0]) {
            for (int i2 = 0; i2 < length2; i2++) {
                dArr[i2] = this.f4962b[0][i2];
            }
            return;
        }
        int i3 = length - 1;
        if (d >= dArr2[i3]) {
            while (i < length2) {
                dArr[i] = this.f4962b[i3][i];
                i++;
            }
            return;
        }
        int i4 = 0;
        while (i4 < i3) {
            if (d == this.f4961a[i4]) {
                for (int i5 = 0; i5 < length2; i5++) {
                    dArr[i5] = this.f4962b[i4][i5];
                }
            }
            double[] dArr3 = this.f4961a;
            int i6 = i4 + 1;
            if (d < dArr3[i6]) {
                double d2 = (d - dArr3[i4]) / (dArr3[i6] - dArr3[i4]);
                while (i < length2) {
                    double[][] dArr4 = this.f4962b;
                    dArr[i] = (dArr4[i4][i] * (1.0d - d2)) + (dArr4[i6][i] * d2);
                    i++;
                }
                return;
            }
            i4 = i6;
        }
    }

    @Override // p006b.p021e.p022a.p023a.AbstractC0951b
    /* renamed from: e */
    public void mo23538e(double d, float[] fArr) {
        double[] dArr = this.f4961a;
        int length = dArr.length;
        int i = 0;
        int length2 = this.f4962b[0].length;
        if (d <= dArr[0]) {
            for (int i2 = 0; i2 < length2; i2++) {
                fArr[i2] = (float) this.f4962b[0][i2];
            }
            return;
        }
        int i3 = length - 1;
        if (d >= dArr[i3]) {
            while (i < length2) {
                fArr[i] = (float) this.f4962b[i3][i];
                i++;
            }
            return;
        }
        int i4 = 0;
        while (i4 < i3) {
            if (d == this.f4961a[i4]) {
                for (int i5 = 0; i5 < length2; i5++) {
                    fArr[i5] = (float) this.f4962b[i4][i5];
                }
            }
            double[] dArr2 = this.f4961a;
            int i6 = i4 + 1;
            if (d < dArr2[i6]) {
                double d2 = (d - dArr2[i4]) / (dArr2[i6] - dArr2[i4]);
                while (i < length2) {
                    double[][] dArr3 = this.f4962b;
                    fArr[i] = (float) ((dArr3[i4][i] * (1.0d - d2)) + (dArr3[i6][i] * d2));
                    i++;
                }
                return;
            }
            i4 = i6;
        }
    }

    @Override // p006b.p021e.p022a.p023a.AbstractC0951b
    /* renamed from: f */
    public double mo23537f(double d, int i) {
        double[] dArr = this.f4961a;
        int length = dArr.length;
        int i2 = 0;
        if (d < dArr[0]) {
            d = dArr[0];
        } else {
            int i3 = length - 1;
            if (d >= dArr[i3]) {
                d = dArr[i3];
            }
        }
        while (i2 < length - 1) {
            double[] dArr2 = this.f4961a;
            int i4 = i2 + 1;
            if (d <= dArr2[i4]) {
                double d2 = dArr2[i4] - dArr2[i2];
                double d3 = dArr2[i2];
                double[][] dArr3 = this.f4962b;
                return (dArr3[i4][i] - dArr3[i2][i]) / d2;
            }
            i2 = i4;
        }
        return 0.0d;
    }

    @Override // p006b.p021e.p022a.p023a.AbstractC0951b
    /* renamed from: g */
    public void mo23536g(double d, double[] dArr) {
        double[] dArr2 = this.f4961a;
        int length = dArr2.length;
        int length2 = this.f4962b[0].length;
        if (d <= dArr2[0]) {
            d = dArr2[0];
        } else {
            int i = length - 1;
            if (d >= dArr2[i]) {
                d = dArr2[i];
            }
        }
        int i2 = 0;
        while (i2 < length - 1) {
            double[] dArr3 = this.f4961a;
            int i3 = i2 + 1;
            if (d <= dArr3[i3]) {
                double d2 = dArr3[i3] - dArr3[i2];
                double d3 = dArr3[i2];
                for (int i4 = 0; i4 < length2; i4++) {
                    double[][] dArr4 = this.f4962b;
                    dArr[i4] = (dArr4[i3][i4] - dArr4[i2][i4]) / d2;
                }
                return;
            }
            i2 = i3;
        }
    }

    @Override // p006b.p021e.p022a.p023a.AbstractC0951b
    /* renamed from: h */
    public double[] mo23535h() {
        return this.f4961a;
    }
}
