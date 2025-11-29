package p006b.p021e.p022a.p023a;

import java.util.Arrays;

/* renamed from: b.e.a.a.f */
/* loaded from: classes.dex */
public class C0957f {

    /* renamed from: c */
    double[] f4969c;

    /* renamed from: d */
    int f4970d;

    /* renamed from: a */
    float[] f4967a = new float[0];

    /* renamed from: b */
    double[] f4968b = new double[0];

    /* renamed from: e */
    double f4971e = 6.283185307179586d;

    /* renamed from: f */
    private boolean f4972f = false;

    /* renamed from: a */
    public void m23532a(double d, float f) {
        int length = this.f4967a.length + 1;
        int binarySearch = Arrays.binarySearch(this.f4968b, d);
        if (binarySearch < 0) {
            binarySearch = (-binarySearch) - 1;
        }
        this.f4968b = Arrays.copyOf(this.f4968b, length);
        this.f4967a = Arrays.copyOf(this.f4967a, length);
        this.f4969c = new double[length];
        double[] dArr = this.f4968b;
        System.arraycopy(dArr, binarySearch, dArr, binarySearch + 1, (length - binarySearch) - 1);
        this.f4968b[binarySearch] = d;
        this.f4967a[binarySearch] = f;
        this.f4972f = false;
    }

    /* renamed from: b */
    double m23531b(double d) {
        if (d <= 0.0d) {
            d = 1.0E-5d;
        } else if (d >= 1.0d) {
            d = 0.999999d;
        }
        int binarySearch = Arrays.binarySearch(this.f4968b, d);
        if (binarySearch <= 0 && binarySearch != 0) {
            int i = (-binarySearch) - 1;
            float[] fArr = this.f4967a;
            int i2 = i - 1;
            double d2 = fArr[i] - fArr[i2];
            double[] dArr = this.f4968b;
            double d3 = d2 / (dArr[i] - dArr[i2]);
            return (fArr[i2] - (d3 * dArr[i2])) + (d * d3);
        }
        return 0.0d;
    }

    /* renamed from: c */
    double m23530c(double d) {
        if (d < 0.0d) {
            d = 0.0d;
        } else if (d > 1.0d) {
            d = 1.0d;
        }
        int binarySearch = Arrays.binarySearch(this.f4968b, d);
        if (binarySearch > 0) {
            return 1.0d;
        }
        if (binarySearch == 0) {
            return 0.0d;
        }
        int i = (-binarySearch) - 1;
        float[] fArr = this.f4967a;
        int i2 = i - 1;
        double d2 = fArr[i] - fArr[i2];
        double[] dArr = this.f4968b;
        double d3 = d2 / (dArr[i] - dArr[i2]);
        return this.f4969c[i2] + ((fArr[i2] - (dArr[i2] * d3)) * (d - dArr[i2])) + ((d3 * ((d * d) - (dArr[i2] * dArr[i2]))) / 2.0d);
    }

    /* renamed from: d */
    public double m23529d(double d) {
        double m23531b;
        double signum;
        double m23531b2;
        double m23531b3;
        double sin;
        switch (this.f4970d) {
            case 1:
                return 0.0d;
            case 2:
                m23531b = m23531b(d) * 4.0d;
                signum = Math.signum((((m23530c(d) * 4.0d) + 3.0d) % 4.0d) - 2.0d);
                return m23531b * signum;
            case 3:
                m23531b2 = m23531b(d);
                return m23531b2 * 2.0d;
            case 4:
                m23531b2 = -m23531b(d);
                return m23531b2 * 2.0d;
            case 5:
                m23531b3 = (-this.f4971e) * m23531b(d);
                sin = Math.sin(this.f4971e * m23530c(d));
                return m23531b3 * sin;
            case 6:
                m23531b = m23531b(d) * 4.0d;
                signum = (((m23530c(d) * 4.0d) + 2.0d) % 4.0d) - 2.0d;
                return m23531b * signum;
            default:
                m23531b3 = this.f4971e * m23531b(d);
                sin = Math.cos(this.f4971e * m23530c(d));
                return m23531b3 * sin;
        }
    }

    /* renamed from: e */
    public double m23528e(double d) {
        double abs;
        switch (this.f4970d) {
            case 1:
                return Math.signum(0.5d - (m23530c(d) % 1.0d));
            case 2:
                abs = Math.abs((((m23530c(d) * 4.0d) + 1.0d) % 4.0d) - 2.0d);
                break;
            case 3:
                return (((m23530c(d) * 2.0d) + 1.0d) % 2.0d) - 1.0d;
            case 4:
                abs = ((m23530c(d) * 2.0d) + 1.0d) % 2.0d;
                break;
            case 5:
                return Math.cos(this.f4971e * m23530c(d));
            case 6:
                double abs2 = 1.0d - Math.abs(((m23530c(d) * 4.0d) % 4.0d) - 2.0d);
                abs = abs2 * abs2;
                break;
            default:
                return Math.sin(this.f4971e * m23530c(d));
        }
        return 1.0d - abs;
    }

    /* renamed from: f */
    public void m23527f() {
        float[] fArr;
        float[] fArr2;
        float[] fArr3;
        int i;
        double d = 0.0d;
        int i2 = 0;
        while (true) {
            if (i2 >= this.f4967a.length) {
                break;
            }
            d += fArr[i2];
            i2++;
        }
        double d2 = 0.0d;
        int i3 = 1;
        while (true) {
            if (i3 >= this.f4967a.length) {
                break;
            }
            double[] dArr = this.f4968b;
            d2 += (dArr[i3] - dArr[i3 - 1]) * ((fArr2[i] + fArr2[i3]) / 2.0f);
            i3++;
        }
        int i4 = 0;
        while (true) {
            float[] fArr4 = this.f4967a;
            if (i4 >= fArr4.length) {
                break;
            }
            fArr4[i4] = (float) (fArr4[i4] * (d / d2));
            i4++;
        }
        this.f4969c[0] = 0.0d;
        int i5 = 1;
        while (true) {
            if (i5 >= this.f4967a.length) {
                this.f4972f = true;
                return;
            }
            int i6 = i5 - 1;
            double[] dArr2 = this.f4968b;
            double d3 = dArr2[i5] - dArr2[i6];
            double[] dArr3 = this.f4969c;
            dArr3[i5] = dArr3[i6] + (d3 * ((fArr3[i6] + fArr3[i5]) / 2.0f));
            i5++;
        }
    }

    /* renamed from: g */
    public void m23526g(int i) {
        this.f4970d = i;
    }

    public String toString() {
        return "pos =" + Arrays.toString(this.f4968b) + " period=" + Arrays.toString(this.f4967a);
    }
}
