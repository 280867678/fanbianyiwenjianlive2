package b.c.a.a;

import java.lang.reflect.Array;

/* compiled from: MonotonicCurveFit.java */
/* loaded from: classes.dex */
public class f extends b {
    private static final String g = "MonotonicCurveFit";

    /* renamed from: d  reason: collision with root package name */
    private double[] f2473d;
    private double[][] e;
    private double[][] f;

    public f(double[] dArr, double[][] dArr2) {
        int length = dArr.length;
        int length2 = dArr2[0].length;
        int i = length - 1;
        double[][] dArr3 = (double[][]) Array.newInstance(double.class, i, length2);
        double[][] dArr4 = (double[][]) Array.newInstance(double.class, length, length2);
        for (int i2 = 0; i2 < length2; i2++) {
            int i3 = 0;
            while (i3 < i) {
                int i4 = i3 + 1;
                dArr3[i3][i2] = (dArr2[i4][i2] - dArr2[i3][i2]) / (dArr[i4] - dArr[i3]);
                if (i3 == 0) {
                    dArr4[i3][i2] = dArr3[i3][i2];
                } else {
                    dArr4[i3][i2] = (dArr3[i3 - 1][i2] + dArr3[i3][i2]) * 0.5d;
                }
                i3 = i4;
            }
            dArr4[i][i2] = dArr3[length - 2][i2];
        }
        for (int i5 = 0; i5 < i; i5++) {
            for (int i6 = 0; i6 < length2; i6++) {
                if (dArr3[i5][i6] == 0.0d) {
                    dArr4[i5][i6] = 0.0d;
                    dArr4[i5 + 1][i6] = 0.0d;
                } else {
                    double d2 = dArr4[i5][i6] / dArr3[i5][i6];
                    int i7 = i5 + 1;
                    double d3 = dArr4[i7][i6] / dArr3[i5][i6];
                    double hypot = Math.hypot(d2, d3);
                    if (hypot > 9.0d) {
                        double d4 = 3.0d / hypot;
                        dArr4[i5][i6] = d2 * d4 * dArr3[i5][i6];
                        dArr4[i7][i6] = d4 * d3 * dArr3[i5][i6];
                    }
                }
            }
        }
        this.f2473d = dArr;
        this.e = dArr2;
        this.f = dArr4;
    }

    private static double a(double d2, double d3, double d4, double d5, double d6, double d7) {
        double d8 = d3 * d3;
        double d9 = d3 * 6.0d;
        double d10 = 3.0d * d2;
        return ((((((((((-6.0d) * d8) * d5) + (d9 * d5)) + ((6.0d * d8) * d4)) - (d9 * d4)) + ((d10 * d7) * d8)) + ((d10 * d6) * d8)) - (((2.0d * d2) * d7) * d3)) - (((4.0d * d2) * d6) * d3)) + (d2 * d6);
    }

    private static double b(double d2, double d3, double d4, double d5, double d6, double d7) {
        double d8 = d3 * d3;
        double d9 = d8 * d3;
        double d10 = 3.0d * d8;
        double d11 = d2 * d7;
        double d12 = d2 * d6;
        return (((((((((((-2.0d) * d9) * d5) + (d10 * d5)) + ((d9 * 2.0d) * d4)) - (d10 * d4)) + d4) + (d11 * d9)) + (d9 * d12)) - (d11 * d8)) - (((d2 * 2.0d) * d6) * d8)) + (d12 * d3);
    }

    @Override // b.c.a.a.b
    public void a(double d2, double[] dArr) {
        double[] dArr2 = this.f2473d;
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
            if (d2 == this.f2473d[i4]) {
                for (int i5 = 0; i5 < length2; i5++) {
                    dArr[i5] = this.e[i4][i5];
                }
            }
            double[] dArr3 = this.f2473d;
            int i6 = i4 + 1;
            if (d2 < dArr3[i6]) {
                double d3 = dArr3[i6] - dArr3[i4];
                double d4 = (d2 - dArr3[i4]) / d3;
                while (i < length2) {
                    double[][] dArr4 = this.e;
                    double d5 = dArr4[i4][i];
                    double d6 = dArr4[i6][i];
                    double[][] dArr5 = this.f;
                    dArr[i] = b(d3, d4, d5, d6, dArr5[i4][i], dArr5[i6][i]);
                    i++;
                }
                return;
            }
            i4 = i6;
        }
    }

    @Override // b.c.a.a.b
    public void b(double d2, double[] dArr) {
        double d3;
        double[] dArr2 = this.f2473d;
        int length = dArr2.length;
        int length2 = this.e[0].length;
        if (d2 <= dArr2[0]) {
            d3 = dArr2[0];
        } else {
            int i = length - 1;
            d3 = d2 >= dArr2[i] ? dArr2[i] : d2;
        }
        int i2 = 0;
        while (i2 < length - 1) {
            double[] dArr3 = this.f2473d;
            int i3 = i2 + 1;
            if (d3 <= dArr3[i3]) {
                double d4 = dArr3[i3] - dArr3[i2];
                double d5 = (d3 - dArr3[i2]) / d4;
                for (int i4 = 0; i4 < length2; i4++) {
                    double[][] dArr4 = this.e;
                    double d6 = dArr4[i2][i4];
                    double d7 = dArr4[i3][i4];
                    double[][] dArr5 = this.f;
                    dArr[i4] = a(d4, d5, d6, d7, dArr5[i2][i4], dArr5[i3][i4]) / d4;
                }
                return;
            }
            i2 = i3;
        }
    }

    @Override // b.c.a.a.b
    public double b(double d2, int i) {
        double d3;
        double[] dArr = this.f2473d;
        int length = dArr.length;
        int i2 = 0;
        if (d2 < dArr[0]) {
            d3 = dArr[0];
        } else {
            int i3 = length - 1;
            d3 = d2 >= dArr[i3] ? dArr[i3] : d2;
        }
        while (i2 < length - 1) {
            double[] dArr2 = this.f2473d;
            int i4 = i2 + 1;
            if (d3 <= dArr2[i4]) {
                double d4 = dArr2[i4] - dArr2[i2];
                double[][] dArr3 = this.e;
                double d5 = dArr3[i2][i];
                double d6 = dArr3[i4][i];
                double[][] dArr4 = this.f;
                return a(d4, (d3 - dArr2[i2]) / d4, d5, d6, dArr4[i2][i], dArr4[i4][i]) / d4;
            }
            i2 = i4;
        }
        return 0.0d;
    }

    @Override // b.c.a.a.b
    public void a(double d2, float[] fArr) {
        double[] dArr = this.f2473d;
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
            if (d2 == this.f2473d[i4]) {
                for (int i5 = 0; i5 < length2; i5++) {
                    fArr[i5] = (float) this.e[i4][i5];
                }
            }
            double[] dArr2 = this.f2473d;
            int i6 = i4 + 1;
            if (d2 < dArr2[i6]) {
                double d3 = dArr2[i6] - dArr2[i4];
                double d4 = (d2 - dArr2[i4]) / d3;
                while (i < length2) {
                    double[][] dArr3 = this.e;
                    double d5 = dArr3[i4][i];
                    double d6 = dArr3[i6][i];
                    double[][] dArr4 = this.f;
                    fArr[i] = (float) b(d3, d4, d5, d6, dArr4[i4][i], dArr4[i6][i]);
                    i++;
                }
                return;
            }
            i4 = i6;
        }
    }

    @Override // b.c.a.a.b
    public double a(double d2, int i) {
        double[] dArr = this.f2473d;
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
            double[] dArr2 = this.f2473d;
            if (d2 == dArr2[i2]) {
                return this.e[i2][i];
            }
            int i4 = i2 + 1;
            if (d2 < dArr2[i4]) {
                double d3 = dArr2[i4] - dArr2[i2];
                double d4 = (d2 - dArr2[i2]) / d3;
                double[][] dArr3 = this.e;
                double d5 = dArr3[i2][i];
                double d6 = dArr3[i4][i];
                double[][] dArr4 = this.f;
                return b(d3, d4, d5, d6, dArr4[i2][i], dArr4[i4][i]);
            }
            i2 = i4;
        }
        return 0.0d;
    }

    @Override // b.c.a.a.b
    public double[] a() {
        return this.f2473d;
    }
}
