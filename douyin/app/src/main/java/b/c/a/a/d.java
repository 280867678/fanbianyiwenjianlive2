package b.c.a.a;

import java.lang.reflect.Array;

/* compiled from: HyperSpline.java */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    int f2464a;

    /* renamed from: b  reason: collision with root package name */
    a[][] f2465b;

    /* renamed from: c  reason: collision with root package name */
    int f2466c;

    /* renamed from: d  reason: collision with root package name */
    double[] f2467d;
    double e;
    double[][] f;

    /* compiled from: HyperSpline.java */
    /* loaded from: classes.dex */
    public static class a {
        public static final double e = 0.3333333333333333d;
        public static final double f = 0.5d;

        /* renamed from: a  reason: collision with root package name */
        double f2468a;

        /* renamed from: b  reason: collision with root package name */
        double f2469b;

        /* renamed from: c  reason: collision with root package name */
        double f2470c;

        /* renamed from: d  reason: collision with root package name */
        double f2471d;

        public a(double d2, double d3, double d4, double d5) {
            this.f2468a = d2;
            this.f2469b = d3;
            this.f2470c = d4;
            this.f2471d = d5;
        }

        public double a(double d2) {
            return (((((this.f2471d * d2) + this.f2470c) * d2) + this.f2469b) * d2) + this.f2468a;
        }

        public double b(double d2) {
            return (((this.f2471d * 0.3333333333333333d * d2) + (this.f2470c * 0.5d)) * d2) + this.f2469b;
        }
    }

    public d(double[][] dArr) {
        a(dArr);
    }

    public void a(double[][] dArr) {
        int i;
        this.f2466c = dArr[0].length;
        this.f2464a = dArr.length;
        this.f = (double[][]) Array.newInstance(double.class, this.f2466c, this.f2464a);
        this.f2465b = new a[this.f2466c];
        for (int i2 = 0; i2 < this.f2466c; i2++) {
            for (int i3 = 0; i3 < this.f2464a; i3++) {
                this.f[i2][i3] = dArr[i3][i2];
            }
        }
        int i4 = 0;
        while (true) {
            i = this.f2466c;
            if (i4 >= i) {
                break;
            }
            a[][] aVarArr = this.f2465b;
            double[][] dArr2 = this.f;
            aVarArr[i4] = a(dArr2[i4].length, dArr2[i4]);
            i4++;
        }
        this.f2467d = new double[this.f2464a - 1];
        this.e = 0.0d;
        a[] aVarArr2 = new a[i];
        for (int i5 = 0; i5 < this.f2467d.length; i5++) {
            for (int i6 = 0; i6 < this.f2466c; i6++) {
                aVarArr2[i6] = this.f2465b[i6][i5];
            }
            double d2 = this.e;
            double[] dArr3 = this.f2467d;
            double a2 = a(aVarArr2);
            dArr3[i5] = a2;
            this.e = d2 + a2;
        }
    }

    public void b(double d2, double[] dArr) {
        double d3 = d2 * this.e;
        int i = 0;
        while (true) {
            double[] dArr2 = this.f2467d;
            if (i >= dArr2.length - 1 || dArr2[i] >= d3) {
                break;
            }
            d3 -= dArr2[i];
            i++;
        }
        for (int i2 = 0; i2 < dArr.length; i2++) {
            dArr[i2] = this.f2465b[i2][i].b(d3 / this.f2467d[i]);
        }
    }

    public d() {
    }

    public void a(double d2, double[] dArr) {
        double d3 = d2 * this.e;
        int i = 0;
        while (true) {
            double[] dArr2 = this.f2467d;
            if (i >= dArr2.length - 1 || dArr2[i] >= d3) {
                break;
            }
            d3 -= dArr2[i];
            i++;
        }
        for (int i2 = 0; i2 < dArr.length; i2++) {
            dArr[i2] = this.f2465b[i2][i].a(d3 / this.f2467d[i]);
        }
    }

    public void a(double d2, float[] fArr) {
        double d3 = d2 * this.e;
        int i = 0;
        while (true) {
            double[] dArr = this.f2467d;
            if (i >= dArr.length - 1 || dArr[i] >= d3) {
                break;
            }
            d3 -= dArr[i];
            i++;
        }
        for (int i2 = 0; i2 < fArr.length; i2++) {
            fArr[i2] = (float) this.f2465b[i2][i].a(d3 / this.f2467d[i]);
        }
    }

    public double a(double d2, int i) {
        double d3 = d2 * this.e;
        int i2 = 0;
        while (true) {
            double[] dArr = this.f2467d;
            if (i2 >= dArr.length - 1 || dArr[i2] >= d3) {
                break;
            }
            d3 -= dArr[i2];
            i2++;
        }
        return this.f2465b[i][i2].a(d3 / this.f2467d[i2]);
    }

    public double a(a[] aVarArr) {
        int i;
        int length = aVarArr.length;
        double[] dArr = new double[aVarArr.length];
        double d2 = 0.0d;
        double d3 = 0.0d;
        double d4 = 0.0d;
        while (true) {
            i = 0;
            if (d3 < 1.0d) {
                double d5 = 0.0d;
                while (i < aVarArr.length) {
                    double d6 = dArr[i];
                    double a2 = aVarArr[i].a(d3);
                    dArr[i] = a2;
                    double d7 = d6 - a2;
                    d5 += d7 * d7;
                    i++;
                }
                if (d3 > 0.0d) {
                    d4 += Math.sqrt(d5);
                }
                d3 += 0.1d;
            }
        }
        while (i < aVarArr.length) {
            double d8 = dArr[i];
            double a3 = aVarArr[i].a(1.0d);
            dArr[i] = a3;
            double d9 = d8 - a3;
            d2 += d9 * d9;
            i++;
        }
        return d4 + Math.sqrt(d2);
    }

    static a[] a(int i, double[] dArr) {
        double[] dArr2 = new double[i];
        double[] dArr3 = new double[i];
        double[] dArr4 = new double[i];
        int i2 = i - 1;
        int i3 = 0;
        dArr2[0] = 0.5d;
        int i4 = 1;
        for (int i5 = 1; i5 < i2; i5++) {
            dArr2[i5] = 1.0d / (4.0d - dArr2[i5 - 1]);
        }
        int i6 = i2 - 1;
        dArr2[i2] = 1.0d / (2.0d - dArr2[i6]);
        dArr3[0] = (dArr[1] - dArr[0]) * 3.0d * dArr2[0];
        while (i4 < i2) {
            int i7 = i4 + 1;
            int i8 = i4 - 1;
            dArr3[i4] = (((dArr[i7] - dArr[i8]) * 3.0d) - dArr3[i8]) * dArr2[i4];
            i4 = i7;
        }
        dArr3[i2] = (((dArr[i2] - dArr[i6]) * 3.0d) - dArr3[i6]) * dArr2[i2];
        dArr4[i2] = dArr3[i2];
        while (i6 >= 0) {
            dArr4[i6] = dArr3[i6] - (dArr2[i6] * dArr4[i6 + 1]);
            i6--;
        }
        a[] aVarArr = new a[i2];
        while (i3 < i2) {
            int i9 = i3 + 1;
            aVarArr[i3] = new a((float) dArr[i3], dArr4[i3], (((dArr[i9] - dArr[i3]) * 3.0d) - (dArr4[i3] * 2.0d)) - dArr4[i9], ((dArr[i3] - dArr[i9]) * 2.0d) + dArr4[i3] + dArr4[i9]);
            i3 = i9;
        }
        return aVarArr;
    }
}
