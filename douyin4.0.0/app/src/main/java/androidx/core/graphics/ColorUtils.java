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

/* renamed from: androidx.core.graphics.d */
/* loaded from: classes.dex */
public final class ColorUtils {

    /* renamed from: a */
    private static final double f4734a = 95.047d;

    /* renamed from: b */
    private static final double f4735b = 100.0d;

    /* renamed from: c */
    private static final double f4736c = 108.883d;

    /* renamed from: d */
    private static final double f4737d = 0.008856d;

    /* renamed from: e */
    private static final double f4738e = 903.3d;

    /* renamed from: f */
    private static final int f4739f = 10;

    /* renamed from: g */
    private static final int f4740g = 1;

    /* renamed from: h */
    private static final ThreadLocal<double[]> f4741h = new ThreadLocal<>();

    /* renamed from: a */
    private static int m39547a(int i, int i2, int i3) {
        return i < i2 ? i2 : i > i3 ? i3 : i;
    }

    /* renamed from: b */
    private static float m39534b(float f, float f2, float f3) {
        return f < f2 ? f2 : f > f3 ? f3 : f;
    }

    private ColorUtils() {
    }

    /* renamed from: a */
    public static int m39549a(@ColorInt int i, @ColorInt int i2) {
        int alpha = Color.alpha(i2);
        int alpha2 = Color.alpha(i);
        int d = m39528d(alpha2, alpha);
        return Color.argb(d, m39546a(Color.red(i), alpha2, Color.red(i2), alpha, d), m39546a(Color.green(i), alpha2, Color.green(i2), alpha, d), m39546a(Color.blue(i), alpha2, Color.blue(i2), alpha, d));
    }

    @NonNull
    @RequiresApi(26)
    /* renamed from: a */
    public static Color m39541a(@NonNull Color color, @NonNull Color color2) {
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
    private static int m39528d(int i, int i2) {
        return 255 - (((255 - i2) * (255 - i)) / 255);
    }

    /* renamed from: a */
    private static int m39546a(int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            return 0;
        }
        return (((i * 255) * i2) + ((i3 * i4) * (255 - i2))) / (i5 * 255);
    }

    @FloatRange(from = 0.0d, m43839to = 1.0d)
    /* renamed from: a */
    public static double m39550a(@ColorInt int i) {
        double[] a = m39555a();
        m39530b(i, a);
        return a[1] / f4735b;
    }

    /* renamed from: b */
    public static double m39533b(@ColorInt int i, @ColorInt int i2) {
        if (Color.alpha(i2) == 255) {
            if (Color.alpha(i) < 255) {
                i = m39549a(i, i2);
            }
            double a = m39550a(i) + 0.05d;
            double a2 = m39550a(i2) + 0.05d;
            return Math.max(a, a2) / Math.min(a, a2);
        }
        throw new IllegalArgumentException("background can not be translucent: #" + Integer.toHexString(i2));
    }

    /* renamed from: a */
    public static int m39548a(@ColorInt int i, @ColorInt int i2, float f) {
        int i3 = 255;
        if (Color.alpha(i2) == 255) {
            double d = f;
            if (m39533b(m39529c(i, 255), i2) < d) {
                return -1;
            }
            int i4 = 0;
            for (int i5 = 0; i5 <= 10 && i3 - i4 > 1; i5++) {
                int i6 = (i4 + i3) / 2;
                if (m39533b(m39529c(i, i6), i2) < d) {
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
    public static void m39544a(@IntRange(from = 0, m43838to = 255) int i, @IntRange(from = 0, m43838to = 255) int i2, @IntRange(from = 0, m43838to = 255) int i3, @NonNull float[] fArr) {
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
        fArr[0] = m39534b(f8, 0.0f, 360.0f);
        fArr[1] = m39534b(f, 0.0f, 1.0f);
        fArr[2] = m39534b(f7, 0.0f, 1.0f);
    }

    /* renamed from: a */
    public static void m39542a(@ColorInt int i, @NonNull float[] fArr) {
        m39544a(Color.red(i), Color.green(i), Color.blue(i), fArr);
    }

    @ColorInt
    /* renamed from: a */
    public static int m39538a(@NonNull float[] fArr) {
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
        return Color.rgb(m39547a(i3, 0, 255), m39547a(i2, 0, 255), m39547a(i, 0, 255));
    }

    @ColorInt
    /* renamed from: c */
    public static int m39529c(@ColorInt int i, @IntRange(from = 0, m43838to = 255) int i2) {
        if (i2 >= 0 && i2 <= 255) {
            return (i & ViewCompat.f5178r) | (i2 << 24);
        }
        throw new IllegalArgumentException("alpha must be between 0 and 255.");
    }

    /* renamed from: a */
    public static void m39543a(@ColorInt int i, @NonNull double[] dArr) {
        m39545a(Color.red(i), Color.green(i), Color.blue(i), dArr);
    }

    /* renamed from: a */
    public static void m39545a(@IntRange(from = 0, m43838to = 255) int i, @IntRange(from = 0, m43838to = 255) int i2, @IntRange(from = 0, m43838to = 255) int i3, @NonNull double[] dArr) {
        m39531b(i, i2, i3, dArr);
        m39552a(dArr[0], dArr[1], dArr[2], dArr);
    }

    /* renamed from: b */
    public static void m39530b(@ColorInt int i, @NonNull double[] dArr) {
        m39531b(Color.red(i), Color.green(i), Color.blue(i), dArr);
    }

    /* renamed from: b */
    public static void m39531b(@IntRange(from = 0, m43838to = 255) int i, @IntRange(from = 0, m43838to = 255) int i2, @IntRange(from = 0, m43838to = 255) int i3, @NonNull double[] dArr) {
        if (dArr.length == 3) {
            double d = i / 255.0d;
            double pow = d < 0.04045d ? d / 12.92d : Math.pow((d + 0.055d) / 1.055d, 2.4d);
            double d2 = i2 / 255.0d;
            double pow2 = d2 < 0.04045d ? d2 / 12.92d : Math.pow((d2 + 0.055d) / 1.055d, 2.4d);
            double d3 = i3 / 255.0d;
            double pow3 = d3 < 0.04045d ? d3 / 12.92d : Math.pow((d3 + 0.055d) / 1.055d, 2.4d);
            dArr[0] = ((0.4124d * pow) + (0.3576d * pow2) + (0.1805d * pow3)) * f4735b;
            dArr[1] = ((0.2126d * pow) + (0.7152d * pow2) + (0.0722d * pow3)) * f4735b;
            dArr[2] = ((pow * 0.0193d) + (pow2 * 0.1192d) + (pow3 * 0.9505d)) * f4735b;
            return;
        }
        throw new IllegalArgumentException("outXyz must have a length of 3.");
    }

    /* renamed from: a */
    public static void m39552a(@FloatRange(from = 0.0d, m43839to = 95.047d) double d, @FloatRange(from = 0.0d, m43839to = 100.0d) double d2, @FloatRange(from = 0.0d, m43839to = 108.883d) double d3, @NonNull double[] dArr) {
        if (dArr.length == 3) {
            double a = m39554a(d / f4734a);
            double a2 = m39554a(d2 / f4735b);
            double a3 = m39554a(d3 / f4736c);
            dArr[0] = Math.max(0.0d, (116.0d * a2) - 16.0d);
            dArr[1] = (a - a2) * 500.0d;
            dArr[2] = (a2 - a3) * 200.0d;
            return;
        }
        throw new IllegalArgumentException("outLab must have a length of 3.");
    }

    /* renamed from: b */
    public static void m39535b(@FloatRange(from = 0.0d, m43839to = 100.0d) double d, @FloatRange(from = -128.0d, m43839to = 127.0d) double d2, @FloatRange(from = -128.0d, m43839to = 127.0d) double d3, @NonNull double[] dArr) {
        double d4 = (d + 16.0d) / 116.0d;
        double d5 = (d2 / 500.0d) + d4;
        double d6 = d4 - (d3 / 200.0d);
        double pow = Math.pow(d5, 3.0d);
        if (pow <= f4737d) {
            pow = ((d5 * 116.0d) - 16.0d) / f4738e;
        }
        double pow2 = d > 7.9996247999999985d ? Math.pow(d4, 3.0d) : d / f4738e;
        double pow3 = Math.pow(d6, 3.0d);
        if (pow3 <= f4737d) {
            pow3 = ((d6 * 116.0d) - 16.0d) / f4738e;
        }
        dArr[0] = pow * f4734a;
        dArr[1] = pow2 * f4735b;
        dArr[2] = pow3 * f4736c;
    }

    @ColorInt
    /* renamed from: a */
    public static int m39553a(@FloatRange(from = 0.0d, m43839to = 95.047d) double d, @FloatRange(from = 0.0d, m43839to = 100.0d) double d2, @FloatRange(from = 0.0d, m43839to = 108.883d) double d3) {
        double d4 = (((3.2406d * d) + ((-1.5372d) * d2)) + ((-0.4986d) * d3)) / f4735b;
        double d5 = ((((-0.9689d) * d) + (1.8758d * d2)) + (0.0415d * d3)) / f4735b;
        double d6 = (((0.0557d * d) + ((-0.204d) * d2)) + (1.057d * d3)) / f4735b;
        return Color.rgb(m39547a((int) Math.round((d4 > 0.0031308d ? (Math.pow(d4, 0.4166666666666667d) * 1.055d) - 0.055d : d4 * 12.92d) * 255.0d), 0, 255), m39547a((int) Math.round((d5 > 0.0031308d ? (Math.pow(d5, 0.4166666666666667d) * 1.055d) - 0.055d : d5 * 12.92d) * 255.0d), 0, 255), m39547a((int) Math.round((d6 > 0.0031308d ? (Math.pow(d6, 0.4166666666666667d) * 1.055d) - 0.055d : d6 * 12.92d) * 255.0d), 0, 255));
    }

    @ColorInt
    /* renamed from: b */
    public static int m39536b(@FloatRange(from = 0.0d, m43839to = 100.0d) double d, @FloatRange(from = -128.0d, m43839to = 127.0d) double d2, @FloatRange(from = -128.0d, m43839to = 127.0d) double d3) {
        double[] a = m39555a();
        m39535b(d, d2, d3, a);
        return m39553a(a[0], a[1], a[2]);
    }

    /* renamed from: a */
    public static double m39540a(@NonNull double[] dArr, @NonNull double[] dArr2) {
        return Math.sqrt(Math.pow(dArr[0] - dArr2[0], 2.0d) + Math.pow(dArr[1] - dArr2[1], 2.0d) + Math.pow(dArr[2] - dArr2[2], 2.0d));
    }

    /* renamed from: a */
    private static double m39554a(double d) {
        return d > f4737d ? Math.pow(d, 0.3333333333333333d) : ((d * f4738e) + 16.0d) / 116.0d;
    }

    @ColorInt
    /* renamed from: b */
    public static int m39532b(@ColorInt int i, @ColorInt int i2, @FloatRange(from = 0.0d, m43839to = 1.0d) float f) {
        float f2 = 1.0f - f;
        return Color.argb((int) ((Color.alpha(i) * f2) + (Color.alpha(i2) * f)), (int) ((Color.red(i) * f2) + (Color.red(i2) * f)), (int) ((Color.green(i) * f2) + (Color.green(i2) * f)), (int) ((Color.blue(i) * f2) + (Color.blue(i2) * f)));
    }

    /* renamed from: a */
    public static void m39537a(@NonNull float[] fArr, @NonNull float[] fArr2, @FloatRange(from = 0.0d, m43839to = 1.0d) float f, @NonNull float[] fArr3) {
        if (fArr3.length == 3) {
            float f2 = 1.0f - f;
            fArr3[0] = m39551a(fArr[0], fArr2[0], f);
            fArr3[1] = (fArr[1] * f2) + (fArr2[1] * f);
            fArr3[2] = (fArr[2] * f2) + (fArr2[2] * f);
            return;
        }
        throw new IllegalArgumentException("result must have a length of 3.");
    }

    /* renamed from: a */
    public static void m39539a(@NonNull double[] dArr, @NonNull double[] dArr2, @FloatRange(from = 0.0d, m43839to = 1.0d) double d, @NonNull double[] dArr3) {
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
    static float m39551a(float f, float f2, float f3) {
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
    private static double[] m39555a() {
        double[] dArr = f4741h.get();
        if (dArr != null) {
            return dArr;
        }
        double[] dArr2 = new double[3];
        f4741h.set(dArr2);
        return dArr2;
    }
}
