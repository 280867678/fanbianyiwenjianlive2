package b.c.a.a;

/* compiled from: LinearCurveFit.java */
/* loaded from: classes.dex */
public class e extends b {
    private static final String g = "LinearCurveFit";

    /* renamed from: d  reason: collision with root package name */
    private double[] f2472d;
    private double[][] e;
    private double f;

    public e(double[] dArr, double[][] dArr2) {
        this.f = Double.NaN;
        int length = dArr.length;
        int length2 = dArr2[0].length;
        this.f2472d = dArr;
        this.e = dArr2;
        if (length2 > 2) {
            double d2 = 0.0d;
            double d3 = 0.0d;
            int i = 0;
            while (i < dArr.length) {
                double d4 = dArr2[i][0];
                double d5 = dArr2[i][0];
                if (i > 0) {
                    Math.hypot(d4 - d2, d5 - d3);
                }
                i++;
                d2 = d4;
                d3 = d5;
            }
            this.f = 0.0d;
        }
    }

    private double a(double d2) {
        if (Double.isNaN(this.f)) {
            return 0.0d;
        }
        double[] dArr = this.f2472d;
        int length = dArr.length;
        if (d2 <= dArr[0]) {
            return 0.0d;
        }
        int i = length - 1;
        if (d2 >= dArr[i]) {
            return this.f;
        }
        double d3 = 0.0d;
        double d4 = 0.0d;
        double d5 = 0.0d;
        int i2 = 0;
        while (i2 < i) {
            double[][] dArr2 = this.e;
            double d6 = dArr2[i2][0];
            double d7 = dArr2[i2][1];
            if (i2 > 0) {
                d3 += Math.hypot(d6 - d4, d7 - d5);
            }
            double[] dArr3 = this.f2472d;
            if (d2 == dArr3[i2]) {
                return d3;
            }
            int i3 = i2 + 1;
            if (d2 < dArr3[i3]) {
                double d8 = (d2 - dArr3[i2]) / (dArr3[i3] - dArr3[i2]);
                double[][] dArr4 = this.e;
                double d9 = 1.0d - d8;
                return d3 + Math.hypot(d7 - ((dArr4[i2][1] * d9) + (dArr4[i3][1] * d8)), d6 - ((dArr4[i2][0] * d9) + (dArr4[i3][0] * d8)));
            }
            i2 = i3;
            d4 = d6;
            d5 = d7;
        }
        return 0.0d;
    }

    @Override // b.c.a.a.b
    public void b(double d2, double[] dArr) {
        double[] dArr2 = this.f2472d;
        int length = dArr2.length;
        int length2 = this.e[0].length;
        if (d2 <= dArr2[0]) {
            d2 = dArr2[0];
        } else {
            int i = length - 1;
            if (d2 >= dArr2[i]) {
                d2 = dArr2[i];
            }
        }
        int i2 = 0;
        while (i2 < length - 1) {
            double[] dArr3 = this.f2472d;
            int i3 = i2 + 1;
            if (d2 <= dArr3[i3]) {
                double d3 = dArr3[i3] - dArr3[i2];
                double d4 = dArr3[i2];
                for (int i4 = 0; i4 < length2; i4++) {
                    double[][] dArr4 = this.e;
                    dArr[i4] = (dArr4[i3][i4] - dArr4[i2][i4]) / d3;
                }
                return;
            }
            i2 = i3;
        }
    }

    @Override // b.c.a.a.b
    public double b(double d2, int i) {
        double[] dArr = this.f2472d;
        int length = dArr.length;
        int i2 = 0;
        if (d2 < dArr[0]) {
            d2 = dArr[0];
        } else {
            int i3 = length - 1;
            if (d2 >= dArr[i3]) {
                d2 = dArr[i3];
            }
        }
        while (i2 < length - 1) {
            double[] dArr2 = this.f2472d;
            int i4 = i2 + 1;
            if (d2 <= dArr2[i4]) {
                double d3 = dArr2[i4] - dArr2[i2];
                double d4 = dArr2[i2];
                double[][] dArr3 = this.e;
                return (dArr3[i4][i] - dArr3[i2][i]) / d3;
            }
            i2 = i4;
        }
        return 0.0d;
    }

    @Override // b.c.a.a.b
    public void a(double d2, double[] dArr) {
        double[] dArr2 = this.f2472d;
        int length = dArr2.length;
        int i = 0;
        int length2 = this.e[0].length;
        if (d2 <= dArr2[0]) {
            for (int i2 = 0; i2 < length2; i2++) {
                dArr[i2] = this.e[0][i2];
            }
            return;
        }
        int i3 = length - 1;
        if (d2 >= dArr2[i3]) {
            while (i < length2) {
                dArr[i] = this.e[i3][i];
                i++;
            }
            return;
        }
        int i4 = 0;
        while (i4 < i3) {
            if (d2 == this.f2472d[i4]) {
                for (int i5 = 0; i5 < length2; i5++) {
                    dArr[i5] = this.e[i4][i5];
                }
            }
            double[] dArr3 = this.f2472d;
            int i6 = i4 + 1;
            if (d2 < dArr3[i6]) {
                double d3 = (d2 - dArr3[i4]) / (dArr3[i6] - dArr3[i4]);
                while (i < length2) {
                    double[][] dArr4 = this.e;
                    dArr[i] = (dArr4[i4][i] * (1.0d - d3)) + (dArr4[i6][i] * d3);
                    i++;
                }
                return;
            }
            i4 = i6;
        }
    }

    @Override // b.c.a.a.b
    public void a(double d2, float[] fArr) {
        double[] dArr = this.f2472d;
        int length = dArr.length;
        int i = 0;
        int length2 = this.e[0].length;
        if (d2 <= dArr[0]) {
            for (int i2 = 0; i2 < length2; i2++) {
                fArr[i2] = (float) this.e[0][i2];
            }
            return;
        }
        int i3 = length - 1;
        if (d2 >= dArr[i3]) {
            while (i < length2) {
                fArr[i] = (float) this.e[i3][i];
                i++;
            }
            return;
        }
        int i4 = 0;
        while (i4 < i3) {
            if (d2 == this.f2472d[i4]) {
                for (int i5 = 0; i5 < length2; i5++) {
                    fArr[i5] = (float) this.e[i4][i5];
                }
            }
            double[] dArr2 = this.f2472d;
            int i6 = i4 + 1;
            if (d2 < dArr2[i6]) {
                double d3 = (d2 - dArr2[i4]) / (dArr2[i6] - dArr2[i4]);
                while (i < length2) {
                    double[][] dArr3 = this.e;
                    fArr[i] = (float) ((dArr3[i4][i] * (1.0d - d3)) + (dArr3[i6][i] * d3));
                    i++;
                }
                return;
            }
            i4 = i6;
        }
    }

    @Override // b.c.a.a.b
    public double a(double d2, int i) {
        double[] dArr = this.f2472d;
        int length = dArr.length;
        int i2 = 0;
        if (d2 <= dArr[0]) {
            return this.e[0][i];
        }
        int i3 = length - 1;
        if (d2 >= dArr[i3]) {
            return this.e[i3][i];
        }
        while (i2 < i3) {
            double[] dArr2 = this.f2472d;
            if (d2 == dArr2[i2]) {
                return this.e[i2][i];
            }
            int i4 = i2 + 1;
            if (d2 < dArr2[i4]) {
                double d3 = (d2 - dArr2[i2]) / (dArr2[i4] - dArr2[i2]);
                double[][] dArr3 = this.e;
                return (dArr3[i2][i] * (1.0d - d3)) + (dArr3[i4][i] * d3);
            }
            i2 = i4;
        }
        return 0.0d;
    }

    @Override // b.c.a.a.b
    public double[] a() {
        return this.f2472d;
    }
}
