package androidx.constraintlayout.motion.p016a;

import java.util.Arrays;

/* renamed from: androidx.constraintlayout.motion.a.g */
/* loaded from: classes.dex */
public class Oscillator {

    /* renamed from: a */
    public static String f2011a = "Oscillator";

    /* renamed from: e */
    public static final int f2012e = 0;

    /* renamed from: f */
    public static final int f2013f = 1;

    /* renamed from: g */
    public static final int f2014g = 2;

    /* renamed from: h */
    public static final int f2015h = 3;

    /* renamed from: i */
    public static final int f2016i = 4;

    /* renamed from: j */
    public static final int f2017j = 5;

    /* renamed from: k */
    public static final int f2018k = 6;

    /* renamed from: d */
    double[] f2021d;

    /* renamed from: l */
    int f2022l;

    /* renamed from: b */
    float[] f2019b = new float[0];

    /* renamed from: c */
    double[] f2020c = new double[0];

    /* renamed from: m */
    double f2023m = 6.283185307179586d;

    /* renamed from: n */
    private boolean f2024n = false;

    public String toString() {
        return "pos =" + Arrays.toString(this.f2020c) + " period=" + Arrays.toString(this.f2019b);
    }

    /* renamed from: a */
    public void m42041a(int i) {
        this.f2022l = i;
    }

    /* renamed from: a */
    public void m42042a(double d, float f) {
        int length = this.f2019b.length + 1;
        int binarySearch = Arrays.binarySearch(this.f2020c, d);
        if (binarySearch < 0) {
            binarySearch = (-binarySearch) - 1;
        }
        this.f2020c = Arrays.copyOf(this.f2020c, length);
        this.f2019b = Arrays.copyOf(this.f2019b, length);
        this.f2021d = new double[length];
        double[] dArr = this.f2020c;
        System.arraycopy(dArr, binarySearch, dArr, binarySearch + 1, (length - binarySearch) - 1);
        this.f2020c[binarySearch] = d;
        this.f2019b[binarySearch] = f;
        this.f2024n = false;
    }

    /* renamed from: a */
    public void m42044a() {
        float[] fArr;
        float[] fArr2;
        float[] fArr3;
        int i;
        double d = 0.0d;
        int i2 = 0;
        while (true) {
            if (i2 >= this.f2019b.length) {
                break;
            }
            d += fArr[i2];
            i2++;
        }
        double d2 = 0.0d;
        int i3 = 1;
        while (true) {
            if (i3 >= this.f2019b.length) {
                break;
            }
            double[] dArr = this.f2020c;
            d2 += (dArr[i3] - dArr[i3 - 1]) * ((fArr2[i] + fArr2[i3]) / 2.0f);
            i3++;
        }
        int i4 = 0;
        while (true) {
            float[] fArr4 = this.f2019b;
            if (i4 >= fArr4.length) {
                break;
            }
            fArr4[i4] = (float) (fArr4[i4] * (d / d2));
            i4++;
        }
        this.f2021d[0] = 0.0d;
        int i5 = 1;
        while (true) {
            if (i5 < this.f2019b.length) {
                int i6 = i5 - 1;
                double[] dArr2 = this.f2020c;
                double d3 = dArr2[i5] - dArr2[i6];
                double[] dArr3 = this.f2021d;
                dArr3[i5] = dArr3[i6] + (d3 * ((fArr3[i6] + fArr3[i5]) / 2.0f));
                i5++;
            } else {
                this.f2024n = true;
                return;
            }
        }
    }

    /* renamed from: a */
    double m42043a(double d) {
        if (d < 0.0d) {
            d = 0.0d;
        } else if (d > 1.0d) {
            d = 1.0d;
        }
        int binarySearch = Arrays.binarySearch(this.f2020c, d);
        if (binarySearch > 0) {
            return 1.0d;
        }
        if (binarySearch == 0) {
            return 0.0d;
        }
        int i = (-binarySearch) - 1;
        float[] fArr = this.f2019b;
        int i2 = i - 1;
        double d2 = fArr[i] - fArr[i2];
        double[] dArr = this.f2020c;
        double d3 = d2 / (dArr[i] - dArr[i2]);
        return this.f2021d[i2] + ((fArr[i2] - (dArr[i2] * d3)) * (d - dArr[i2])) + ((d3 * ((d * d) - (dArr[i2] * dArr[i2]))) / 2.0d);
    }

    /* renamed from: b */
    public double m42040b(double d) {
        switch (this.f2022l) {
            case 1:
                return Math.signum(0.5d - (m42043a(d) % 1.0d));
            case 2:
                return 1.0d - Math.abs((((m42043a(d) * 4.0d) + 1.0d) % 4.0d) - 2.0d);
            case 3:
                return (((m42043a(d) * 2.0d) + 1.0d) % 2.0d) - 1.0d;
            case 4:
                return 1.0d - (((m42043a(d) * 2.0d) + 1.0d) % 2.0d);
            case 5:
                return Math.cos(this.f2023m * m42043a(d));
            case 6:
                double abs = 1.0d - Math.abs(((m42043a(d) * 4.0d) % 4.0d) - 2.0d);
                return 1.0d - (abs * abs);
            default:
                return Math.sin(this.f2023m * m42043a(d));
        }
    }

    /* renamed from: c */
    double m42039c(double d) {
        if (d <= 0.0d) {
            d = 1.0E-5d;
        } else if (d >= 1.0d) {
            d = 0.999999d;
        }
        int binarySearch = Arrays.binarySearch(this.f2020c, d);
        if (binarySearch > 0 || binarySearch == 0) {
            return 0.0d;
        }
        int i = (-binarySearch) - 1;
        float[] fArr = this.f2019b;
        int i2 = i - 1;
        double d2 = fArr[i] - fArr[i2];
        double[] dArr = this.f2020c;
        double d3 = d2 / (dArr[i] - dArr[i2]);
        return (fArr[i2] - (d3 * dArr[i2])) + (d * d3);
    }

    /* renamed from: d */
    public double m42038d(double d) {
        switch (this.f2022l) {
            case 1:
                return 0.0d;
            case 2:
                return m42039c(d) * 4.0d * Math.signum((((m42043a(d) * 4.0d) + 3.0d) % 4.0d) - 2.0d);
            case 3:
                return m42039c(d) * 2.0d;
            case 4:
                return (-m42039c(d)) * 2.0d;
            case 5:
                return (-this.f2023m) * m42039c(d) * Math.sin(this.f2023m * m42043a(d));
            case 6:
                return m42039c(d) * 4.0d * ((((m42043a(d) * 4.0d) + 2.0d) % 4.0d) - 2.0d);
            default:
                return this.f2023m * m42039c(d) * Math.cos(this.f2023m * m42043a(d));
        }
    }
}
