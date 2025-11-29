package b.c.a.a;

import java.util.Arrays;

/* compiled from: Oscillator.java */
/* loaded from: classes.dex */
public class g {
    public static String g = "Oscillator";
    public static final int h = 0;
    public static final int i = 1;
    public static final int j = 2;
    public static final int k = 3;
    public static final int l = 4;
    public static final int m = 5;
    public static final int n = 6;

    /* renamed from: c  reason: collision with root package name */
    double[] f2476c;

    /* renamed from: d  reason: collision with root package name */
    int f2477d;

    /* renamed from: a  reason: collision with root package name */
    float[] f2474a = new float[0];

    /* renamed from: b  reason: collision with root package name */
    double[] f2475b = new double[0];
    double e = 6.283185307179586d;
    private boolean f = false;

    public void a(int i2) {
        this.f2477d = i2;
    }

    double b(double d2) {
        if (d2 < 0.0d) {
            d2 = 0.0d;
        } else if (d2 > 1.0d) {
            d2 = 1.0d;
        }
        int binarySearch = Arrays.binarySearch(this.f2475b, d2);
        if (binarySearch > 0) {
            return 1.0d;
        }
        if (binarySearch == 0) {
            return 0.0d;
        }
        int i2 = (-binarySearch) - 1;
        float[] fArr = this.f2474a;
        int i3 = i2 - 1;
        double d3 = fArr[i2] - fArr[i3];
        double[] dArr = this.f2475b;
        double d4 = d3 / (dArr[i2] - dArr[i3]);
        return this.f2476c[i3] + ((fArr[i3] - (dArr[i3] * d4)) * (d2 - dArr[i3])) + ((d4 * ((d2 * d2) - (dArr[i3] * dArr[i3]))) / 2.0d);
    }

    public double c(double d2) {
        double a2;
        double signum;
        double a3;
        double a4;
        double sin;
        switch (this.f2477d) {
            case 1:
                return 0.0d;
            case 2:
                a2 = a(d2) * 4.0d;
                signum = Math.signum((((b(d2) * 4.0d) + 3.0d) % 4.0d) - 2.0d);
                return a2 * signum;
            case 3:
                a3 = a(d2);
                return a3 * 2.0d;
            case 4:
                a3 = -a(d2);
                return a3 * 2.0d;
            case 5:
                a4 = (-this.e) * a(d2);
                sin = Math.sin(this.e * b(d2));
                return a4 * sin;
            case 6:
                a2 = a(d2) * 4.0d;
                signum = (((b(d2) * 4.0d) + 2.0d) % 4.0d) - 2.0d;
                return a2 * signum;
            default:
                a4 = this.e * a(d2);
                sin = Math.cos(this.e * b(d2));
                return a4 * sin;
        }
    }

    public double d(double d2) {
        double abs;
        switch (this.f2477d) {
            case 1:
                return Math.signum(0.5d - (b(d2) % 1.0d));
            case 2:
                abs = Math.abs((((b(d2) * 4.0d) + 1.0d) % 4.0d) - 2.0d);
                break;
            case 3:
                return (((b(d2) * 2.0d) + 1.0d) % 2.0d) - 1.0d;
            case 4:
                abs = ((b(d2) * 2.0d) + 1.0d) % 2.0d;
                break;
            case 5:
                return Math.cos(this.e * b(d2));
            case 6:
                double abs2 = 1.0d - Math.abs(((b(d2) * 4.0d) % 4.0d) - 2.0d);
                abs = abs2 * abs2;
                break;
            default:
                return Math.sin(this.e * b(d2));
        }
        return 1.0d - abs;
    }

    public String toString() {
        return "pos =" + Arrays.toString(this.f2475b) + " period=" + Arrays.toString(this.f2474a);
    }

    public void a(double d2, float f) {
        int length = this.f2474a.length + 1;
        int binarySearch = Arrays.binarySearch(this.f2475b, d2);
        if (binarySearch < 0) {
            binarySearch = (-binarySearch) - 1;
        }
        this.f2475b = Arrays.copyOf(this.f2475b, length);
        this.f2474a = Arrays.copyOf(this.f2474a, length);
        this.f2476c = new double[length];
        double[] dArr = this.f2475b;
        System.arraycopy(dArr, binarySearch, dArr, binarySearch + 1, (length - binarySearch) - 1);
        this.f2475b[binarySearch] = d2;
        this.f2474a[binarySearch] = f;
        this.f = false;
    }

    public void a() {
        float[] fArr;
        float[] fArr2;
        float[] fArr3;
        int i2;
        double d2 = 0.0d;
        int i3 = 0;
        while (true) {
            if (i3 >= this.f2474a.length) {
                break;
            }
            d2 += fArr[i3];
            i3++;
        }
        double d3 = 0.0d;
        int i4 = 1;
        while (true) {
            if (i4 >= this.f2474a.length) {
                break;
            }
            double[] dArr = this.f2475b;
            d3 += (dArr[i4] - dArr[i4 - 1]) * ((fArr2[i2] + fArr2[i4]) / 2.0f);
            i4++;
        }
        int i5 = 0;
        while (true) {
            float[] fArr4 = this.f2474a;
            if (i5 >= fArr4.length) {
                break;
            }
            fArr4[i5] = (float) (fArr4[i5] * (d2 / d3));
            i5++;
        }
        this.f2476c[0] = 0.0d;
        int i6 = 1;
        while (true) {
            if (i6 < this.f2474a.length) {
                int i7 = i6 - 1;
                double[] dArr2 = this.f2475b;
                double d4 = dArr2[i6] - dArr2[i7];
                double[] dArr3 = this.f2476c;
                dArr3[i6] = dArr3[i7] + (d4 * ((fArr3[i7] + fArr3[i6]) / 2.0f));
                i6++;
            } else {
                this.f = true;
                return;
            }
        }
    }

    double a(double d2) {
        if (d2 <= 0.0d) {
            d2 = 1.0E-5d;
        } else if (d2 >= 1.0d) {
            d2 = 0.999999d;
        }
        int binarySearch = Arrays.binarySearch(this.f2475b, d2);
        if (binarySearch > 0 || binarySearch == 0) {
            return 0.0d;
        }
        int i2 = (-binarySearch) - 1;
        float[] fArr = this.f2474a;
        int i3 = i2 - 1;
        double d3 = fArr[i2] - fArr[i3];
        double[] dArr = this.f2475b;
        double d4 = d3 / (dArr[i2] - dArr[i3]);
        return (fArr[i3] - (d4 * dArr[i3])) + (d2 * d4);
    }
}
