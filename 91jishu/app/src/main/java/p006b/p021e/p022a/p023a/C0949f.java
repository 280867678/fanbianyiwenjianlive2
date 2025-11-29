package p006b.p021e.p022a.p023a;

import java.util.Arrays;

/* renamed from: b.e.a.a.f */
/* loaded from: classes.dex */
public class C0949f {

    /* renamed from: c */
    double[] f4984c;

    /* renamed from: d */
    int f4985d;

    /* renamed from: a */
    float[] f4982a = new float[0];

    /* renamed from: b */
    double[] f4983b = new double[0];

    /* renamed from: e */
    double f4986e = 6.283185307179586d;

    /* renamed from: f */
    private boolean f4987f = false;

    /* renamed from: a */
    public void m22487a(double d, float f) {
        int length = this.f4982a.length + 1;
        int binarySearch = Arrays.binarySearch(this.f4983b, d);
        if (binarySearch < 0) {
            binarySearch = (-binarySearch) - 1;
        }
        this.f4983b = Arrays.copyOf(this.f4983b, length);
        this.f4982a = Arrays.copyOf(this.f4982a, length);
        this.f4984c = new double[length];
        double[] dArr = this.f4983b;
        System.arraycopy(dArr, binarySearch, dArr, binarySearch + 1, (length - binarySearch) - 1);
        this.f4983b[binarySearch] = d;
        this.f4982a[binarySearch] = f;
        this.f4987f = false;
    }

    /* renamed from: b */
    double m22486b(double d) {
        if (d <= 0.0d) {
            d = 1.0E-5d;
        } else if (d >= 1.0d) {
            d = 0.999999d;
        }
        int binarySearch = Arrays.binarySearch(this.f4983b, d);
        if (binarySearch <= 0 && binarySearch != 0) {
            int i = (-binarySearch) - 1;
            float[] fArr = this.f4982a;
            int i2 = i - 1;
            double d2 = fArr[i] - fArr[i2];
            double[] dArr = this.f4983b;
            double d3 = d2 / (dArr[i] - dArr[i2]);
            return (fArr[i2] - (d3 * dArr[i2])) + (d * d3);
        }
        return 0.0d;
    }

    /* renamed from: c */
    double m22485c(double d) {
        if (d < 0.0d) {
            d = 0.0d;
        } else if (d > 1.0d) {
            d = 1.0d;
        }
        int binarySearch = Arrays.binarySearch(this.f4983b, d);
        if (binarySearch > 0) {
            return 1.0d;
        }
        if (binarySearch == 0) {
            return 0.0d;
        }
        int i = (-binarySearch) - 1;
        float[] fArr = this.f4982a;
        int i2 = i - 1;
        double d2 = fArr[i] - fArr[i2];
        double[] dArr = this.f4983b;
        double d3 = d2 / (dArr[i] - dArr[i2]);
        return this.f4984c[i2] + ((fArr[i2] - (dArr[i2] * d3)) * (d - dArr[i2])) + ((d3 * ((d * d) - (dArr[i2] * dArr[i2]))) / 2.0d);
    }

    /* renamed from: d */
    public double m22484d(double d) {
        double m22486b;
        double signum;
        double m22486b2;
        double m22486b3;
        double sin;
        switch (this.f4985d) {
            case 1:
                return 0.0d;
            case 2:
                m22486b = m22486b(d) * 4.0d;
                signum = Math.signum((((m22485c(d) * 4.0d) + 3.0d) % 4.0d) - 2.0d);
                return m22486b * signum;
            case 3:
                m22486b2 = m22486b(d);
                return m22486b2 * 2.0d;
            case 4:
                m22486b2 = -m22486b(d);
                return m22486b2 * 2.0d;
            case 5:
                m22486b3 = (-this.f4986e) * m22486b(d);
                sin = Math.sin(this.f4986e * m22485c(d));
                return m22486b3 * sin;
            case 6:
                m22486b = m22486b(d) * 4.0d;
                signum = (((m22485c(d) * 4.0d) + 2.0d) % 4.0d) - 2.0d;
                return m22486b * signum;
            default:
                m22486b3 = this.f4986e * m22486b(d);
                sin = Math.cos(this.f4986e * m22485c(d));
                return m22486b3 * sin;
        }
    }

    /* renamed from: e */
    public double m22483e(double d) {
        double abs;
        switch (this.f4985d) {
            case 1:
                return Math.signum(0.5d - (m22485c(d) % 1.0d));
            case 2:
                abs = Math.abs((((m22485c(d) * 4.0d) + 1.0d) % 4.0d) - 2.0d);
                break;
            case 3:
                return (((m22485c(d) * 2.0d) + 1.0d) % 2.0d) - 1.0d;
            case 4:
                abs = ((m22485c(d) * 2.0d) + 1.0d) % 2.0d;
                break;
            case 5:
                return Math.cos(this.f4986e * m22485c(d));
            case 6:
                double abs2 = 1.0d - Math.abs(((m22485c(d) * 4.0d) % 4.0d) - 2.0d);
                abs = abs2 * abs2;
                break;
            default:
                return Math.sin(this.f4986e * m22485c(d));
        }
        return 1.0d - abs;
    }

    /* renamed from: f */
    public void m22482f() {
        float[] fArr;
        float[] fArr2;
        float[] fArr3;
        int i;
        double d = 0.0d;
        int i2 = 0;
        while (true) {
            if (i2 >= this.f4982a.length) {
                break;
            }
            d += fArr[i2];
            i2++;
        }
        double d2 = 0.0d;
        int i3 = 1;
        while (true) {
            if (i3 >= this.f4982a.length) {
                break;
            }
            double[] dArr = this.f4983b;
            d2 += (dArr[i3] - dArr[i3 - 1]) * ((fArr2[i] + fArr2[i3]) / 2.0f);
            i3++;
        }
        int i4 = 0;
        while (true) {
            float[] fArr4 = this.f4982a;
            if (i4 >= fArr4.length) {
                break;
            }
            fArr4[i4] = (float) (fArr4[i4] * (d / d2));
            i4++;
        }
        this.f4984c[0] = 0.0d;
        int i5 = 1;
        while (true) {
            if (i5 >= this.f4982a.length) {
                this.f4987f = true;
                return;
            }
            int i6 = i5 - 1;
            double[] dArr2 = this.f4983b;
            double d3 = dArr2[i5] - dArr2[i6];
            double[] dArr3 = this.f4984c;
            dArr3[i5] = dArr3[i6] + (d3 * ((fArr3[i6] + fArr3[i5]) / 2.0f));
            i5++;
        }
    }

    /* renamed from: g */
    public void m22481g(int i) {
        this.f4985d = i;
    }

    public String toString() {
        return "pos =" + Arrays.toString(this.f4983b) + " period=" + Arrays.toString(this.f4982a);
    }
}
