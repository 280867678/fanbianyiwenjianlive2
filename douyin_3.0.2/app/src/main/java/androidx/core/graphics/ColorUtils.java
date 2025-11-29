package androidx.core.graphics;

import android.graphics.Color;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.ViewCompat;
import java.util.Objects;

/* renamed from: androidx.core.graphics.b */
/* loaded from: classes.dex */
public final class ColorUtils {

    /* renamed from: a */
    private static final double f3371a = 95.047d;

    /* renamed from: b */
    private static final double f3372b = 100.0d;

    /* renamed from: c */
    private static final double f3373c = 108.883d;

    /* renamed from: d */
    private static final double f3374d = 0.008856d;

    /* renamed from: e */
    private static final double f3375e = 903.3d;

    /* renamed from: f */
    private static final int f3376f = 10;

    /* renamed from: g */
    private static final int f3377g = 1;

    /* renamed from: h */
    private static final ThreadLocal<double[]> f3378h = new ThreadLocal<>();

    /* renamed from: a */
    private static int m35761a(int i, int i2, int i3) {
        return i < i2 ? i2 : i > i3 ? i3 : i;
    }

    /* renamed from: b */
    private static float m35748b(float f, float f2, float f3) {
        return f < f2 ? f2 : f > f3 ? f3 : f;
    }

    private ColorUtils() {
    }

    /* renamed from: a */
    public static int m35763a(@ColorInt int i, @ColorInt int i2) {
        int alpha = Color.alpha(i2);
        int alpha2 = Color.alpha(i);
        int d = m35742d(alpha2, alpha);
        return Color.argb(d, m35760a(Color.red(i), alpha2, Color.red(i2), alpha, d), m35760a(Color.green(i), alpha2, Color.green(i2), alpha, d), m35760a(Color.blue(i), alpha2, Color.blue(i2), alpha, d));
    }

    @NonNull
    @RequiresApi(26)
    /* renamed from: a */
    public static Color m35755a(@NonNull Color color, @NonNull Color color2) {
        if (Objects.equals(color.getModel(), color2.getModel())) {
            if (!Objects.equals(color2.getColorSpace(), color.getColorSpace())) {
                color = color.convert(color2.getColorSpace());
            }
            float[] components = color.getComponents();
            float[] components2 = color2.getComponents();
            float alpha = color.alpha();
            float alpha2 = color2.alpha() * (1.0f - alpha);
            int componentCount = color2.getComponentCount() - 1;
            components2[componentCount] = alpha + alpha2;
            if (components2[componentCount] > 0.0f) {
                alpha /= components2[componentCount];
                alpha2 /= components2[componentCount];
            }
            for (int i = 0; i < componentCount; i++) {
                components2[i] = (components[i] * alpha) + (components2[i] * alpha2);
            }
            return Color.valueOf(components2, color2.getColorSpace());
        }
        throw new IllegalArgumentException("Color models must match (" + color.getModel() + " vs. " + color2.getModel() + ")");
    }

    /* renamed from: d */
    private static int m35742d(int i, int i2) {
        return 255 - (((255 - i2) * (255 - i)) / 255);
    }

    /* renamed from: a */
    private static int m35760a(int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            return 0;
        }
        return (((i * 255) * i2) + ((i3 * i4) * (255 - i2))) / (i5 * 255);
    }

    @FloatRange(from = 0.0d, m38906to = 1.0d)
    /* renamed from: a */
    public static double m35764a(@ColorInt int i) {
        double[] a = m35769a();
        m35744b(i, a);
        return a[1] / f3372b;
    }

    /* renamed from: b */
    public static double m35747b(@ColorInt int i, @ColorInt int i2) {
        if (Color.alpha(i2) == 255) {
            if (Color.alpha(i) < 255) {
                i = m35763a(i, i2);
            }
            double a = m35764a(i) + 0.05d;
            double a2 = m35764a(i2) + 0.05d;
            return Math.max(a, a2) / Math.min(a, a2);
        }
        throw new IllegalArgumentException("background can not be translucent: #" + Integer.toHexString(i2));
    }

    /* renamed from: a */
    public static int m35762a(@ColorInt int i, @ColorInt int i2, float f) {
        int i3 = 255;
        if (Color.alpha(i2) == 255) {
            double d = f;
            if (m35747b(m35743c(i, 255), i2) < d) {
                return -1;
            }
            int i4 = 0;
            for (int i5 = 0; i5 <= 10 && i3 - i4 > 1; i5++) {
                int i6 = (i4 + i3) / 2;
                if (m35747b(m35743c(i, i6), i2) < d) {
                    i4 = i6;
                } else {
                    i3 = i6;
                }
            }
            return i3;
        }
        throw new IllegalArgumentException("background can not be translucent: #" + Integer.toHexString(i2));
    }

    /* renamed from: a */
    public static void m35758a(@IntRange(from = 0, m38905to = 255) int i, @IntRange(from = 0, m38905to = 255) int i2, @IntRange(from = 0, m38905to = 255) int i3, @NonNull float[] fArr) {
        float f;
        float f2;
        float f3 = i / 255.0f;
        float f4 = i2 / 255.0f;
        float f5 = i3 / 255.0f;
        float max = Math.max(f3, Math.max(f4, f5));
        float min = Math.min(f3, Math.min(f4, f5));
        float f6 = max - min;
        float f7 = (max + min) / 2.0f;
        if (max == min) {
            f2 = 0.0f;
            f = 0.0f;
        } else {
            f2 = max == f3 ? ((f4 - f5) / f6) % 6.0f : max == f4 ? ((f5 - f3) / f6) + 2.0f : ((f3 - f4) / f6) + 4.0f;
            f = f6 / (1.0f - Math.abs((2.0f * f7) - 1.0f));
        }
        float f8 = (f2 * 60.0f) % 360.0f;
        if (f8 < 0.0f) {
            f8 += 360.0f;
        }
        fArr[0] = m35748b(f8, 0.0f, 360.0f);
        fArr[1] = m35748b(f, 0.0f, 1.0f);
        fArr[2] = m35748b(f7, 0.0f, 1.0f);
    }

    /* renamed from: a */
    public static void m35756a(@ColorInt int i, @NonNull float[] fArr) {
        m35758a(Color.red(i), Color.green(i), Color.blue(i), fArr);
    }

    @ColorInt
    /* renamed from: a */
    public static int m35752a(@NonNull float[] fArr) {
        int i;
        int i2;
        int i3;
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float abs = (1.0f - Math.abs((f3 * 2.0f) - 1.0f)) * f2;
        float f4 = f3 - (0.5f * abs);
        float abs2 = (1.0f - Math.abs(((f / 60.0f) % 2.0f) - 1.0f)) * abs;
        switch (((int) f) / 60) {
            case 0:
                i3 = Math.round((abs + f4) * 255.0f);
                i2 = Math.round((abs2 + f4) * 255.0f);
                i = Math.round(f4 * 255.0f);
                break;
            case 1:
                i3 = Math.round((abs2 + f4) * 255.0f);
                i2 = Math.round((abs + f4) * 255.0f);
                i = Math.round(f4 * 255.0f);
                break;
            case 2:
                i3 = Math.round(f4 * 255.0f);
                i2 = Math.round((abs + f4) * 255.0f);
                i = Math.round((abs2 + f4) * 255.0f);
                break;
            case 3:
                i3 = Math.round(f4 * 255.0f);
                i2 = Math.round((abs2 + f4) * 255.0f);
                i = Math.round((abs + f4) * 255.0f);
                break;
            case 4:
                i3 = Math.round((abs2 + f4) * 255.0f);
                i2 = Math.round(f4 * 255.0f);
                i = Math.round((abs + f4) * 255.0f);
                break;
            case 5:
            case 6:
                i3 = Math.round((abs + f4) * 255.0f);
                i2 = Math.round(f4 * 255.0f);
                i = Math.round((abs2 + f4) * 255.0f);
                break;
            default:
                i = 0;
                i3 = 0;
                i2 = 0;
                break;
        }
        return Color.rgb(m35761a(i3, 0, 255), m35761a(i2, 0, 255), m35761a(i, 0, 255));
    }

    @ColorInt
    /* renamed from: c */
    public static int m35743c(@ColorInt int i, @IntRange(from = 0, m38905to = 255) int i2) {
        if (i2 >= 0 && i2 <= 255) {
            return (i & ViewCompat.f3798r) | (i2 << 24);
        }
        throw new IllegalArgumentException("alpha must be between 0 and 255.");
    }

    /* renamed from: a */
    public static void m35757a(@ColorInt int i, @NonNull double[] dArr) {
        m35759a(Color.red(i), Color.green(i), Color.blue(i), dArr);
    }

    /* renamed from: a */
    public static void m35759a(@IntRange(from = 0, m38905to = 255) int i, @IntRange(from = 0, m38905to = 255) int i2, @IntRange(from = 0, m38905to = 255) int i3, @NonNull double[] dArr) {
        m35745b(i, i2, i3, dArr);
        m35766a(dArr[0], dArr[1], dArr[2], dArr);
    }

    /* renamed from: b */
    public static void m35744b(@ColorInt int i, @NonNull double[] dArr) {
        m35745b(Color.red(i), Color.green(i), Color.blue(i), dArr);
    }

    /* renamed from: b */
    public static void m35745b(@IntRange(from = 0, m38905to = 255) int i, @IntRange(from = 0, m38905to = 255) int i2, @IntRange(from = 0, m38905to = 255) int i3, @NonNull double[] dArr) {
        if (dArr.length == 3) {
            double d = i / 255.0d;
            double pow = d < 0.04045d ? d / 12.92d : Math.pow((d + 0.055d) / 1.055d, 2.4d);
            double d2 = i2 / 255.0d;
            double pow2 = d2 < 0.04045d ? d2 / 12.92d : Math.pow((d2 + 0.055d) / 1.055d, 2.4d);
            double d3 = i3 / 255.0d;
            double pow3 = d3 < 0.04045d ? d3 / 12.92d : Math.pow((d3 + 0.055d) / 1.055d, 2.4d);
            dArr[0] = ((0.4124d * pow) + (0.3576d * pow2) + (0.1805d * pow3)) * f3372b;
            dArr[1] = ((0.2126d * pow) + (0.7152d * pow2) + (0.0722d * pow3)) * f3372b;
            dArr[2] = ((pow * 0.0193d) + (pow2 * 0.1192d) + (pow3 * 0.9505d)) * f3372b;
            return;
        }
        throw new IllegalArgumentException("outXyz must have a length of 3.");
    }

    /* renamed from: a */
    public static void m35766a(@FloatRange(from = 0.0d, m38906to = 95.047d) double d, @FloatRange(from = 0.0d, m38906to = 100.0d) double d2, @FloatRange(from = 0.0d, m38906to = 108.883d) double d3, @NonNull double[] dArr) {
        if (dArr.length == 3) {
            double a = m35768a(d / f3371a);
            double a2 = m35768a(d2 / f3372b);
            double a3 = m35768a(d3 / f3373c);
            dArr[0] = Math.max(0.0d, (116.0d * a2) - 16.0d);
            dArr[1] = (a - a2) * 500.0d;
            dArr[2] = (a2 - a3) * 200.0d;
            return;
        }
        throw new IllegalArgumentException("outLab must have a length of 3.");
    }

    /* renamed from: b */
    public static void m35749b(@FloatRange(from = 0.0d, m38906to = 100.0d) double d, @FloatRange(from = -128.0d, m38906to = 127.0d) double d2, @FloatRange(from = -128.0d, m38906to = 127.0d) double d3, @NonNull double[] dArr) {
        double d4 = (d + 16.0d) / 116.0d;
        double d5 = (d2 / 500.0d) + d4;
        double d6 = d4 - (d3 / 200.0d);
        double pow = Math.pow(d5, 3.0d);
        if (pow <= f3374d) {
            pow = ((d5 * 116.0d) - 16.0d) / f3375e;
        }
        double pow2 = d > 7.9996247999999985d ? Math.pow(d4, 3.0d) : d / f3375e;
        double pow3 = Math.pow(d6, 3.0d);
        if (pow3 <= f3374d) {
            pow3 = ((d6 * 116.0d) - 16.0d) / f3375e;
        }
        dArr[0] = pow * f3371a;
        dArr[1] = pow2 * f3372b;
        dArr[2] = pow3 * f3373c;
    }

    @ColorInt
    /* renamed from: a */
    public static int m35767a(@FloatRange(from = 0.0d, m38906to = 95.047d) double d, @FloatRange(from = 0.0d, m38906to = 100.0d) double d2, @FloatRange(from = 0.0d, m38906to = 108.883d) double d3) {
        double d4 = (((3.2406d * d) + ((-1.5372d) * d2)) + ((-0.4986d) * d3)) / f3372b;
        double d5 = ((((-0.9689d) * d) + (1.8758d * d2)) + (0.0415d * d3)) / f3372b;
        double d6 = (((0.0557d * d) + ((-0.204d) * d2)) + (1.057d * d3)) / f3372b;
        return Color.rgb(m35761a((int) Math.round((d4 > 0.0031308d ? (Math.pow(d4, 0.4166666666666667d) * 1.055d) - 0.055d : d4 * 12.92d) * 255.0d), 0, 255), m35761a((int) Math.round((d5 > 0.0031308d ? (Math.pow(d5, 0.4166666666666667d) * 1.055d) - 0.055d : d5 * 12.92d) * 255.0d), 0, 255), m35761a((int) Math.round((d6 > 0.0031308d ? (Math.pow(d6, 0.4166666666666667d) * 1.055d) - 0.055d : d6 * 12.92d) * 255.0d), 0, 255));
    }

    @ColorInt
    /* renamed from: b */
    public static int m35750b(@FloatRange(from = 0.0d, m38906to = 100.0d) double d, @FloatRange(from = -128.0d, m38906to = 127.0d) double d2, @FloatRange(from = -128.0d, m38906to = 127.0d) double d3) {
        double[] a = m35769a();
        m35749b(d, d2, d3, a);
        return m35767a(a[0], a[1], a[2]);
    }

    /* renamed from: a */
    public static double m35754a(@NonNull double[] dArr, @NonNull double[] dArr2) {
        return Math.sqrt(Math.pow(dArr[0] - dArr2[0], 2.0d) + Math.pow(dArr[1] - dArr2[1], 2.0d) + Math.pow(dArr[2] - dArr2[2], 2.0d));
    }

    /* renamed from: a */
    private static double m35768a(double d) {
        return d > f3374d ? Math.pow(d, 0.3333333333333333d) : ((d * f3375e) + 16.0d) / 116.0d;
    }

    @ColorInt
    /* renamed from: b */
    public static int m35746b(@ColorInt int i, @ColorInt int i2, @FloatRange(from = 0.0d, m38906to = 1.0d) float f) {
        float f2 = 1.0f - f;
        return Color.argb((int) ((Color.alpha(i) * f2) + (Color.alpha(i2) * f)), (int) ((Color.red(i) * f2) + (Color.red(i2) * f)), (int) ((Color.green(i) * f2) + (Color.green(i2) * f)), (int) ((Color.blue(i) * f2) + (Color.blue(i2) * f)));
    }

    /* renamed from: a */
    public static void m35751a(@NonNull float[] fArr, @NonNull float[] fArr2, @FloatRange(from = 0.0d, m38906to = 1.0d) float f, @NonNull float[] fArr3) {
        if (fArr3.length == 3) {
            float f2 = 1.0f - f;
            fArr3[0] = m35765a(fArr[0], fArr2[0], f);
            fArr3[1] = (fArr[1] * f2) + (fArr2[1] * f);
            fArr3[2] = (fArr[2] * f2) + (fArr2[2] * f);
            return;
        }
        throw new IllegalArgumentException("result must have a length of 3.");
    }

    /* renamed from: a */
    public static void m35753a(@NonNull double[] dArr, @NonNull double[] dArr2, @FloatRange(from = 0.0d, m38906to = 1.0d) double d, @NonNull double[] dArr3) {
        if (dArr3.length == 3) {
            double d2 = 1.0d - d;
            dArr3[0] = (dArr[0] * d2) + (dArr2[0] * d);
            dArr3[1] = (dArr[1] * d2) + (dArr2[1] * d);
            dArr3[2] = (dArr[2] * d2) + (dArr2[2] * d);
            return;
        }
        throw new IllegalArgumentException("outResult must have a length of 3.");
    }

    @VisibleForTesting
    /* renamed from: a */
    static float m35765a(float f, float f2, float f3) {
        if (Math.abs(f2 - f) > 180.0f) {
            if (f2 > f) {
                f += 360.0f;
            } else {
                f2 += 360.0f;
            }
        }
        return (f + ((f2 - f) * f3)) % 360.0f;
    }

    /* renamed from: a */
    private static double[] m35769a() {
        double[] dArr = f3378h.get();
        if (dArr != null) {
            return dArr;
        }
        double[] dArr2 = new double[3];
        f3378h.set(dArr2);
        return dArr2;
    }
}
