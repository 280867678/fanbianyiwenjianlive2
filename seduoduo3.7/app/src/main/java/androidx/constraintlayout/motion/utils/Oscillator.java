package androidx.constraintlayout.motion.utils;

import java.util.Arrays;

/* loaded from: classes.dex */
public class Oscillator {

    /* renamed from: c */
    public double[] f1634c;

    /* renamed from: d */
    public int f1635d;

    /* renamed from: a */
    public float[] f1632a = new float[0];

    /* renamed from: b */
    public double[] f1633b = new double[0];

    /* renamed from: e */
    public double f1636e = 6.283185307179586d;

    /* renamed from: f */
    public boolean f1637f = false;

    /* renamed from: a */
    public void m41378a(int i) {
        this.f1635d = i;
    }

    /* renamed from: b */
    public double m41377b(double d) {
        if (d < 0.0d) {
            d = 0.0d;
        } else if (d > 1.0d) {
            d = 1.0d;
        }
        int binarySearch = Arrays.binarySearch(this.f1633b, d);
        if (binarySearch > 0) {
            return 1.0d;
        }
        if (binarySearch == 0) {
            return 0.0d;
        }
        int i = (-binarySearch) - 1;
        float[] fArr = this.f1632a;
        int i2 = i - 1;
        double d2 = fArr[i] - fArr[i2];
        double[] dArr = this.f1633b;
        double d3 = d2 / (dArr[i] - dArr[i2]);
        return this.f1634c[i2] + ((fArr[i2] - (dArr[i2] * d3)) * (d - dArr[i2])) + ((d3 * ((d * d) - (dArr[i2] * dArr[i2]))) / 2.0d);
    }

    /* renamed from: c */
    public double m41376c(double d) {
        double a;
        double signum;
        double a2;
        double a3;
        double sin;
        switch (this.f1635d) {
            case 1:
                return 0.0d;
            case 2:
                a = m41380a(d) * 4.0d;
                signum = Math.signum((((m41377b(d) * 4.0d) + 3.0d) % 4.0d) - 2.0d);
                return a * signum;
            case 3:
                a2 = m41380a(d);
                return a2 * 2.0d;
            case 4:
                a2 = -m41380a(d);
                return a2 * 2.0d;
            case 5:
                a3 = (-this.f1636e) * m41380a(d);
                sin = Math.sin(this.f1636e * m41377b(d));
                return a3 * sin;
            case 6:
                a = m41380a(d) * 4.0d;
                signum = (((m41377b(d) * 4.0d) + 2.0d) % 4.0d) - 2.0d;
                return a * signum;
            default:
                a3 = this.f1636e * m41380a(d);
                sin = Math.cos(this.f1636e * m41377b(d));
                return a3 * sin;
        }
    }

    /* renamed from: d */
    public double m41375d(double d) {
        double abs;
        switch (this.f1635d) {
            case 1:
                return Math.signum(0.5d - (m41377b(d) % 1.0d));
            case 2:
                abs = Math.abs((((m41377b(d) * 4.0d) + 1.0d) % 4.0d) - 2.0d);
                break;
            case 3:
                return (((m41377b(d) * 2.0d) + 1.0d) % 2.0d) - 1.0d;
            case 4:
                abs = ((m41377b(d) * 2.0d) + 1.0d) % 2.0d;
                break;
            case 5:
                return Math.cos(this.f1636e * m41377b(d));
            case 6:
                double abs2 = 1.0d - Math.abs(((m41377b(d) * 4.0d) % 4.0d) - 2.0d);
                abs = abs2 * abs2;
                break;
            default:
                return Math.sin(this.f1636e * m41377b(d));
        }
        return 1.0d - abs;
    }

    public String toString() {
        return "pos =" + Arrays.toString(this.f1633b) + " period=" + Arrays.toString(this.f1632a);
    }

    /* renamed from: a */
    public void m41379a(double d, float f) {
        int length = this.f1632a.length + 1;
        int binarySearch = Arrays.binarySearch(this.f1633b, d);
        if (binarySearch < 0) {
            binarySearch = (-binarySearch) - 1;
        }
        this.f1633b = Arrays.copyOf(this.f1633b, length);
        this.f1632a = Arrays.copyOf(this.f1632a, length);
        this.f1634c = new double[length];
        double[] dArr = this.f1633b;
        System.arraycopy(dArr, binarySearch, dArr, binarySearch + 1, (length - binarySearch) - 1);
        this.f1633b[binarySearch] = d;
        this.f1632a[binarySearch] = f;
        this.f1637f = false;
    }

    /* renamed from: a */
    public void m41381a() {
        float[] fArr;
        float[] fArr2;
        float[] fArr3;
        int i;
        double d = 0.0d;
        int i2 = 0;
        while (true) {
            if (i2 >= this.f1632a.length) {
                break;
            }
            d += fArr[i2];
            i2++;
        }
        double d2 = 0.0d;
        int i3 = 1;
        while (true) {
            if (i3 >= this.f1632a.length) {
                break;
            }
            double[] dArr = this.f1633b;
            d2 += (dArr[i3] - dArr[i3 - 1]) * ((fArr2[i] + fArr2[i3]) / 2.0f);
            i3++;
        }
        int i4 = 0;
        while (true) {
            float[] fArr4 = this.f1632a;
            if (i4 >= fArr4.length) {
                break;
            }
            fArr4[i4] = (float) (fArr4[i4] * (d / d2));
            i4++;
        }
        this.f1634c[0] = 0.0d;
        int i5 = 1;
        while (true) {
            if (i5 < this.f1632a.length) {
                int i6 = i5 - 1;
                double[] dArr2 = this.f1633b;
                double d3 = dArr2[i5] - dArr2[i6];
                double[] dArr3 = this.f1634c;
                dArr3[i5] = dArr3[i6] + (d3 * ((fArr3[i6] + fArr3[i5]) / 2.0f));
                i5++;
            } else {
                this.f1637f = true;
                return;
            }
        }
    }

    /* renamed from: a */
    public double m41380a(double d) {
        if (d <= 0.0d) {
            d = 1.0E-5d;
        } else if (d >= 1.0d) {
            d = 0.999999d;
        }
        int binarySearch = Arrays.binarySearch(this.f1633b, d);
        if (binarySearch > 0 || binarySearch == 0) {
            return 0.0d;
        }
        int i = (-binarySearch) - 1;
        float[] fArr = this.f1632a;
        int i2 = i - 1;
        double d2 = fArr[i] - fArr[i2];
        double[] dArr = this.f1633b;
        double d3 = d2 / (dArr[i] - dArr[i2]);
        return (fArr[i2] - (d3 * dArr[i2])) + (d * d3);
    }
}
