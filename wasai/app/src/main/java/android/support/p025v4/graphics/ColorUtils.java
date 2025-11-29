package android.support.p025v4.graphics;

import android.graphics.Color;
import com.tencent.imsdk.TIMImageElem;

/* renamed from: android.support.v4.graphics.a */
/* loaded from: classes.dex */
public final class ColorUtils {

    /* renamed from: a */
    private static final ThreadLocal<double[]> f2097a = new ThreadLocal<>();

    /* renamed from: a */
    public static int m24234a(int i, int i2) {
        int alpha = Color.alpha(i2);
        int alpha2 = Color.alpha(i);
        int c = m24230c(alpha2, alpha);
        return Color.argb(c, m24232a(Color.red(i), alpha2, Color.red(i2), alpha, c), m24232a(Color.green(i), alpha2, Color.green(i2), alpha, c), m24232a(Color.blue(i), alpha2, Color.blue(i2), alpha, c));
    }

    /* renamed from: c */
    private static int m24230c(int i, int i2) {
        return 255 - (((255 - i2) * (255 - i)) / TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
    }

    /* renamed from: a */
    private static int m24232a(int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            return 0;
        }
        return (((i * TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN) * i2) + ((i3 * i4) * (255 - i2))) / (i5 * TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
    }

    /* renamed from: b */
    public static int m24231b(int i, int i2) {
        if (i2 >= 0 && i2 <= 255) {
            return (i & 16777215) | (i2 << 24);
        }
        throw new IllegalArgumentException("alpha must be between 0 and 255.");
    }

    /* renamed from: a */
    public static int m24233a(int i, int i2, float f) {
        float f2 = 1.0f - f;
        return Color.argb((int) ((Color.alpha(i) * f2) + (Color.alpha(i2) * f)), (int) ((Color.red(i) * f2) + (Color.red(i2) * f)), (int) ((Color.green(i) * f2) + (Color.green(i2) * f)), (int) ((Color.blue(i) * f2) + (Color.blue(i2) * f)));
    }
}
