package androidx.constraintlayout.motion.p016a;

import java.lang.reflect.Array;

/* renamed from: androidx.constraintlayout.motion.a.d */
/* loaded from: classes.dex */
public class HyperSpline {

    /* renamed from: a */
    int f1991a;

    /* renamed from: b */
    C0309a[][] f1992b;

    /* renamed from: c */
    int f1993c;

    /* renamed from: d */
    double[] f1994d;

    /* renamed from: e */
    double f1995e;

    /* renamed from: f */
    double[][] f1996f;

    public HyperSpline(double[][] dArr) {
        m42057a(dArr);
    }

    public HyperSpline() {
    }

    /* renamed from: a */
    public void m42057a(double[][] dArr) {
        int i;
        this.f1993c = dArr[0].length;
        this.f1991a = dArr.length;
        this.f1996f = (double[][]) Array.newInstance(double.class, this.f1993c, this.f1991a);
        this.f1992b = new C0309a[this.f1993c];
        for (int i2 = 0; i2 < this.f1993c; i2++) {
            for (int i3 = 0; i3 < this.f1991a; i3++) {
                this.f1996f[i2][i3] = dArr[i3][i2];
            }
        }
        int i4 = 0;
        while (true) {
            i = this.f1993c;
            if (i4 >= i) {
                break;
            }
            C0309a[][] aVarArr = this.f1992b;
            double[][] dArr2 = this.f1996f;
            aVarArr[i4] = m42059a(dArr2[i4].length, dArr2[i4]);
            i4++;
        }
        this.f1994d = new double[this.f1991a - 1];
        this.f1995e = 0.0d;
        C0309a[] aVarArr2 = new C0309a[i];
        for (int i5 = 0; i5 < this.f1994d.length; i5++) {
            for (int i6 = 0; i6 < this.f1993c; i6++) {
                aVarArr2[i6] = this.f1992b[i6][i5];
            }
            double d = this.f1995e;
            double[] dArr3 = this.f1994d;
            double a = m42058a(aVarArr2);
            dArr3[i5] = a;
            this.f1995e = d + a;
        }
    }

    /* renamed from: a */
    public void m42061a(double d, double[] dArr) {
        double d2 = d * this.f1995e;
        int i = 0;
        while (true) {
            double[] dArr2 = this.f1994d;
            if (i >= dArr2.length - 1 || dArr2[i] >= d2) {
                break;
            }
            d2 -= dArr2[i];
            i++;
        }
        for (int i2 = 0; i2 < dArr.length; i2++) {
            dArr[i2] = this.f1992b[i2][i].m42054b(d2 / this.f1994d[i]);
        }
    }

    /* renamed from: b */
    public void m42056b(double d, double[] dArr) {
        double d2 = d * this.f1995e;
        int i = 0;
        while (true) {
            double[] dArr2 = this.f1994d;
            if (i >= dArr2.length - 1 || dArr2[i] >= d2) {
                break;
            }
            d2 -= dArr2[i];
            i++;
        }
        for (int i2 = 0; i2 < dArr.length; i2++) {
            dArr[i2] = this.f1992b[i2][i].m42055a(d2 / this.f1994d[i]);
        }
    }

    /* renamed from: a */
    public void m42060a(double d, float[] fArr) {
        double d2 = d * this.f1995e;
        int i = 0;
        while (true) {
            double[] dArr = this.f1994d;
            if (i >= dArr.length - 1 || dArr[i] >= d2) {
                break;
            }
            d2 -= dArr[i];
            i++;
        }
        for (int i2 = 0; i2 < fArr.length; i2++) {
            fArr[i2] = (float) this.f1992b[i2][i].m42055a(d2 / this.f1994d[i]);
        }
    }

    /* renamed from: a */
    public double m42062a(double d, int i) {
        double d2 = d * this.f1995e;
        int i2 = 0;
        while (true) {
            double[] dArr = this.f1994d;
            if (i2 >= dArr.length - 1 || dArr[i2] >= d2) {
                break;
            }
            d2 -= dArr[i2];
            i2++;
        }
        return this.f1992b[i][i2].m42055a(d2 / this.f1994d[i2]);
    }

    /* renamed from: a */
    public double m42058a(C0309a[] aVarArr) {
        int i;
        int length = aVarArr.length;
        double[] dArr = new double[aVarArr.length];
        double d = 0.0d;
        double d2 = 0.0d;
        double d3 = 0.0d;
        while (true) {
            i = 0;
            if (d2 < 1.0d) {
                double d4 = 0.0d;
                while (i < aVarArr.length) {
                    double d5 = dArr[i];
                    double a = aVarArr[i].m42055a(d2);
                    dArr[i] = a;
                    double d6 = d5 - a;
                    d4 += d6 * d6;
                    i++;
                }
                if (d2 > 0.0d) {
                    d3 += Math.sqrt(d4);
                }
                d2 += 0.1d;
            }
        }
        while (i < aVarArr.length) {
            double d7 = dArr[i];
            double a2 = aVarArr[i].m42055a(1.0d);
            dArr[i] = a2;
            double d8 = d7 - a2;
            d += d8 * d8;
            i++;
        }
        return d3 + Math.sqrt(d);
    }

    /* renamed from: a */
    static C0309a[] m42059a(int i, double[] dArr) {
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
        C0309a[] aVarArr = new C0309a[i2];
        while (i3 < i2) {
            int i9 = i3 + 1;
            aVarArr[i3] = new C0309a((float) dArr[i3], dArr4[i3], (((dArr[i9] - dArr[i3]) * 3.0d) - (dArr4[i3] * 2.0d)) - dArr4[i9], ((dArr[i3] - dArr[i9]) * 2.0d) + dArr4[i3] + dArr4[i9]);
            i3 = i9;
        }
        return aVarArr;
    }

    /* compiled from: HyperSpline.java */
    /* renamed from: androidx.constraintlayout.motion.a.d$a */
    /* loaded from: classes.dex */
    public static class C0309a {

        /* renamed from: e */
        public static final double f1997e = 0.3333333333333333d;

        /* renamed from: f */
        public static final double f1998f = 0.5d;

        /* renamed from: a */
        double f1999a;

        /* renamed from: b */
        double f2000b;

        /* renamed from: c */
        double f2001c;

        /* renamed from: d */
        double f2002d;

        public C0309a(double d, double d2, double d3, double d4) {
            this.f1999a = d;
            this.f2000b = d2;
            this.f2001c = d3;
            this.f2002d = d4;
        }

        /* renamed from: a */
        public double m42055a(double d) {
            return (((((this.f2002d * d) + this.f2001c) * d) + this.f2000b) * d) + this.f1999a;
        }

        /* renamed from: b */
        public double m42054b(double d) {
            return (((this.f2002d * 0.3333333333333333d * d) + (this.f2001c * 0.5d)) * d) + this.f2000b;
        }
    }
}
