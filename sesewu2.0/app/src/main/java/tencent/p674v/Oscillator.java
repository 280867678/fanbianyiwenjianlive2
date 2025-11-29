package tencent.p674v;

import java.util.Arrays;
import tencent.p583s1.outline;

/* renamed from: tencent.v.f */
/* loaded from: classes.dex */
public class Oscillator {

    /* renamed from: a */
    public float[] f21619a = new float[0];

    /* renamed from: b */
    public double[] f21620b = new double[0];

    /* renamed from: c */
    public double[] f21621c;

    /* renamed from: d */
    public int f21622d;

    /* renamed from: a */
    public void m2963a(double d, float f) {
        int length = this.f21619a.length + 1;
        int binarySearch = Arrays.binarySearch(this.f21620b, d);
        if (binarySearch < 0) {
            binarySearch = (-binarySearch) - 1;
        }
        this.f21620b = Arrays.copyOf(this.f21620b, length);
        this.f21619a = Arrays.copyOf(this.f21619a, length);
        this.f21621c = new double[length];
        double[] dArr = this.f21620b;
        System.arraycopy(dArr, binarySearch, dArr, binarySearch + 1, (length - binarySearch) - 1);
        this.f21620b[binarySearch] = d;
        this.f21619a[binarySearch] = f;
    }

    /* renamed from: b */
    public double m2962b(double d) {
        if (d <= 0.0d) {
            d = 1.0E-5d;
        } else if (d >= 1.0d) {
            d = 0.999999d;
        }
        int binarySearch = Arrays.binarySearch(this.f21620b, d);
        if (binarySearch > 0 || binarySearch == 0) {
            return 0.0d;
        }
        int i = (-binarySearch) - 1;
        float[] fArr = this.f21619a;
        int i2 = i - 1;
        double d2 = fArr[i] - fArr[i2];
        double[] dArr = this.f21620b;
        double d3 = d2 / (dArr[i] - dArr[i2]);
        return (fArr[i2] - (d3 * dArr[i2])) + (d * d3);
    }

    /* renamed from: c */
    public double m2961c(double d) {
        if (d < 0.0d) {
            d = 0.0d;
        } else if (d > 1.0d) {
            d = 1.0d;
        }
        int binarySearch = Arrays.binarySearch(this.f21620b, d);
        if (binarySearch > 0) {
            return 1.0d;
        }
        if (binarySearch == 0) {
            return 0.0d;
        }
        int i = (-binarySearch) - 1;
        float[] fArr = this.f21619a;
        int i2 = i - 1;
        double d2 = fArr[i] - fArr[i2];
        double[] dArr = this.f21620b;
        double d3 = d2 / (dArr[i] - dArr[i2]);
        return ((((d * d) - (dArr[i2] * dArr[i2])) * d3) / 2.0d) + ((d - dArr[i2]) * (fArr[i2] - (dArr[i2] * d3))) + this.f21621c[i2];
    }

    /* renamed from: d */
    public double m2960d(double d) {
        double abs;
        switch (this.f21622d) {
            case 1:
                return Math.signum(0.5d - (m2961c(d) % 1.0d));
            case 2:
                abs = Math.abs((((m2961c(d) * 4.0d) + 1.0d) % 4.0d) - 2.0d);
                break;
            case 3:
                return (((m2961c(d) * 2.0d) + 1.0d) % 2.0d) - 1.0d;
            case 4:
                abs = ((m2961c(d) * 2.0d) + 1.0d) % 2.0d;
                break;
            case 5:
                return Math.cos(m2961c(d) * 6.283185307179586d);
            case 6:
                double abs2 = 1.0d - Math.abs(((m2961c(d) * 4.0d) % 4.0d) - 2.0d);
                abs = abs2 * abs2;
                break;
            default:
                return Math.sin(m2961c(d) * 6.283185307179586d);
        }
        return 1.0d - abs;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("pos =");
        T.append(Arrays.toString(this.f21620b));
        T.append(" period=");
        T.append(Arrays.toString(this.f21619a));
        return T.toString();
    }
}
