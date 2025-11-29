package tencent.p674v;

/* renamed from: tencent.v.d */
/* loaded from: classes.dex */
public class LinearCurveFit extends CurveFit {

    /* renamed from: a */
    public double[] f21614a;

    /* renamed from: b */
    public double[][] f21615b;

    public LinearCurveFit(double[] dArr, double[][] dArr2) {
        int length = dArr2[0].length;
        this.f21614a = dArr;
        this.f21615b = dArr2;
        if (length > 2) {
            double d = 0.0d;
            int i = 0;
            double d2 = 0.0d;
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
        }
    }

    @Override // tencent.p674v.CurveFit
    /* renamed from: b */
    public double mo2971b(double d, int i) {
        double[] dArr = this.f21614a;
        int length = dArr.length;
        int i2 = 0;
        if (d <= dArr[0]) {
            return this.f21615b[0][i];
        }
        int i3 = length - 1;
        if (d >= dArr[i3]) {
            return this.f21615b[i3][i];
        }
        while (i2 < i3) {
            double[] dArr2 = this.f21614a;
            if (d == dArr2[i2]) {
                return this.f21615b[i2][i];
            }
            int i4 = i2 + 1;
            if (d < dArr2[i4]) {
                double d2 = (d - dArr2[i2]) / (dArr2[i4] - dArr2[i2]);
                double[][] dArr3 = this.f21615b;
                return (dArr3[i4][i] * d2) + ((1.0d - d2) * dArr3[i2][i]);
            }
            i2 = i4;
        }
        return 0.0d;
    }

    @Override // tencent.p674v.CurveFit
    /* renamed from: c */
    public void mo2970c(double d, double[] dArr) {
        double[] dArr2 = this.f21614a;
        int length = dArr2.length;
        int i = 0;
        int length2 = this.f21615b[0].length;
        if (d <= dArr2[0]) {
            for (int i2 = 0; i2 < length2; i2++) {
                dArr[i2] = this.f21615b[0][i2];
            }
            return;
        }
        int i3 = length - 1;
        if (d >= dArr2[i3]) {
            while (i < length2) {
                dArr[i] = this.f21615b[i3][i];
                i++;
            }
            return;
        }
        int i4 = 0;
        while (i4 < i3) {
            if (d == this.f21614a[i4]) {
                for (int i5 = 0; i5 < length2; i5++) {
                    dArr[i5] = this.f21615b[i4][i5];
                }
            }
            double[] dArr3 = this.f21614a;
            int i6 = i4 + 1;
            if (d < dArr3[i6]) {
                double d2 = (d - dArr3[i4]) / (dArr3[i6] - dArr3[i4]);
                while (i < length2) {
                    double[][] dArr4 = this.f21615b;
                    dArr[i] = (dArr4[i6][i] * d2) + ((1.0d - d2) * dArr4[i4][i]);
                    i++;
                }
                return;
            }
            i4 = i6;
        }
    }

    @Override // tencent.p674v.CurveFit
    /* renamed from: d */
    public void mo2969d(double d, float[] fArr) {
        double[] dArr = this.f21614a;
        int length = dArr.length;
        int i = 0;
        int length2 = this.f21615b[0].length;
        if (d <= dArr[0]) {
            for (int i2 = 0; i2 < length2; i2++) {
                fArr[i2] = (float) this.f21615b[0][i2];
            }
            return;
        }
        int i3 = length - 1;
        if (d >= dArr[i3]) {
            while (i < length2) {
                fArr[i] = (float) this.f21615b[i3][i];
                i++;
            }
            return;
        }
        int i4 = 0;
        while (i4 < i3) {
            if (d == this.f21614a[i4]) {
                for (int i5 = 0; i5 < length2; i5++) {
                    fArr[i5] = (float) this.f21615b[i4][i5];
                }
            }
            double[] dArr2 = this.f21614a;
            int i6 = i4 + 1;
            if (d < dArr2[i6]) {
                double d2 = (d - dArr2[i4]) / (dArr2[i6] - dArr2[i4]);
                while (i < length2) {
                    double[][] dArr3 = this.f21615b;
                    fArr[i] = (float) ((dArr3[i6][i] * d2) + ((1.0d - d2) * dArr3[i4][i]));
                    i++;
                }
                return;
            }
            i4 = i6;
        }
    }

    @Override // tencent.p674v.CurveFit
    /* renamed from: e */
    public double mo2968e(double d, int i) {
        double[] dArr = this.f21614a;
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
            double[] dArr2 = this.f21614a;
            int i4 = i2 + 1;
            if (d <= dArr2[i4]) {
                double d2 = dArr2[i4] - dArr2[i2];
                double d3 = dArr2[i2];
                double[][] dArr3 = this.f21615b;
                return (dArr3[i4][i] - dArr3[i2][i]) / d2;
            }
            i2 = i4;
        }
        return 0.0d;
    }

    @Override // tencent.p674v.CurveFit
    /* renamed from: f */
    public void mo2967f(double d, double[] dArr) {
        double[] dArr2 = this.f21614a;
        int length = dArr2.length;
        int length2 = this.f21615b[0].length;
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
            double[] dArr3 = this.f21614a;
            int i3 = i2 + 1;
            if (d <= dArr3[i3]) {
                double d2 = dArr3[i3] - dArr3[i2];
                double d3 = dArr3[i2];
                for (int i4 = 0; i4 < length2; i4++) {
                    double[][] dArr4 = this.f21615b;
                    dArr[i4] = (dArr4[i3][i4] - dArr4[i2][i4]) / d2;
                }
                return;
            }
            i2 = i3;
        }
    }

    @Override // tencent.p674v.CurveFit
    /* renamed from: g */
    public double[] mo2966g() {
        return this.f21614a;
    }
}
