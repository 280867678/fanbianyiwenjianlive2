package tencent.p241h0;

import android.graphics.Color;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;

/* renamed from: tencent.h0.a */
/* loaded from: classes.dex */
public final class ColorUtils {

    /* renamed from: a */
    public static final ThreadLocal<double[]> f10028a = new ThreadLocal<>();

    /* renamed from: a */
    public static int m8384a(int i, int i2) {
        int alpha = Color.alpha(i2);
        int alpha2 = Color.alpha(i);
        int i3 = 255 - (((255 - alpha2) * (255 - alpha)) / NeuQuant.maxnetpos);
        return Color.argb(i3, m8383b(Color.red(i), alpha2, Color.red(i2), alpha, i3), m8383b(Color.green(i), alpha2, Color.green(i2), alpha, i3), m8383b(Color.blue(i), alpha2, Color.blue(i2), alpha, i3));
    }

    /* renamed from: b */
    public static int m8383b(int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            return 0;
        }
        return (((255 - i2) * (i3 * i4)) + ((i * NeuQuant.maxnetpos) * i2)) / (i5 * NeuQuant.maxnetpos);
    }

    /* renamed from: c */
    public static int m8382c(int i, int i2) {
        if (i2 >= 0 && i2 <= 255) {
            return (i & 16777215) | (i2 << 24);
        }
        throw new IllegalArgumentException("alpha must be between 0 and 255.");
    }
}
