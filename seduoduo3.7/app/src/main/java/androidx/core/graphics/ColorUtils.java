package androidx.core.graphics;

import android.graphics.Color;
import androidx.annotation.ColorInt;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;

/* loaded from: classes.dex */
public final class ColorUtils {

    /* renamed from: a */
    public static final ThreadLocal<double[]> f3261a = new ThreadLocal<>();

    /* renamed from: a */
    public static int m40051a(int i, int i2) {
        return 255 - (((255 - i2) * (255 - i)) / 255);
    }

    /* renamed from: b */
    public static int m40047b(@ColorInt int i, @ColorInt int i2) {
        int alpha = Color.alpha(i2);
        int alpha2 = Color.alpha(i);
        int a = m40051a(alpha2, alpha);
        return Color.argb(a, m40050a(Color.red(i), alpha2, Color.red(i2), alpha, a), m40050a(Color.green(i), alpha2, Color.green(i2), alpha, a), m40050a(Color.blue(i), alpha2, Color.blue(i2), alpha, a));
    }

    @ColorInt
    /* renamed from: c */
    public static int m40046c(@ColorInt int i, @IntRange(from = 0, to = 255) int i2) {
        if (i2 >= 0 && i2 <= 255) {
            return (i & 16777215) | (i2 << 24);
        }
        throw new IllegalArgumentException("alpha must be between 0 and 255.");
    }

    /* renamed from: a */
    public static int m40050a(int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            return 0;
        }
        return (((i * 255) * i2) + ((i3 * i4) * (255 - i2))) / (i5 * 255);
    }

    /* renamed from: a */
    public static double m40052a(@ColorInt int i) {
        double[] a = m40053a();
        m40048a(i, a);
        return a[1] / 100.0d;
    }

    /* renamed from: a */
    public static void m40048a(@ColorInt int i, @NonNull double[] dArr) {
        m40049a(Color.red(i), Color.green(i), Color.blue(i), dArr);
    }

    /* renamed from: a */
    public static void m40049a(@IntRange(from = 0, to = 255) int i, @IntRange(from = 0, to = 255) int i2, @IntRange(from = 0, to = 255) int i3, @NonNull double[] dArr) {
        if (dArr.length == 3) {
            double d = i / 255.0d;
            double pow = d < 0.04045d ? d / 12.92d : Math.pow((d + 0.055d) / 1.055d, 2.4d);
            double d2 = i2 / 255.0d;
            double pow2 = d2 < 0.04045d ? d2 / 12.92d : Math.pow((d2 + 0.055d) / 1.055d, 2.4d);
            double d3 = i3 / 255.0d;
            double pow3 = d3 < 0.04045d ? d3 / 12.92d : Math.pow((d3 + 0.055d) / 1.055d, 2.4d);
            dArr[0] = ((0.4124d * pow) + (0.3576d * pow2) + (0.1805d * pow3)) * 100.0d;
            dArr[1] = ((0.2126d * pow) + (0.7152d * pow2) + (0.0722d * pow3)) * 100.0d;
            dArr[2] = ((pow * 0.0193d) + (pow2 * 0.1192d) + (pow3 * 0.9505d)) * 100.0d;
            return;
        }
        throw new IllegalArgumentException("outXyz must have a length of 3.");
    }

    /* renamed from: a */
    public static double[] m40053a() {
        double[] dArr = f3261a.get();
        if (dArr != null) {
            return dArr;
        }
        double[] dArr2 = new double[3];
        f3261a.set(dArr2);
        return dArr2;
    }
}
