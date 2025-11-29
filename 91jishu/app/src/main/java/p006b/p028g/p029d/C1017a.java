package p006b.p028g.p029d;

import android.graphics.Color;

/* renamed from: b.g.d.a */
/* loaded from: classes.dex */
public final class C1017a {

    /* renamed from: a */
    private static final ThreadLocal<double[]> f5505a = new ThreadLocal<>();

    /* renamed from: a */
    public static int m22026a(int i, int i2, float f) {
        float f2 = 1.0f - f;
        return Color.argb((int) ((Color.alpha(i) * f2) + (Color.alpha(i2) * f)), (int) ((Color.red(i) * f2) + (Color.red(i2) * f)), (int) ((Color.green(i) * f2) + (Color.green(i2) * f)), (int) ((Color.blue(i) * f2) + (Color.blue(i2) * f)));
    }

    /* renamed from: b */
    private static int m22025b(int i, int i2) {
        return 255 - (((255 - i2) * (255 - i)) / 255);
    }

    /* renamed from: c */
    public static int m22024c(int i, int i2) {
        int alpha = Color.alpha(i2);
        int alpha2 = Color.alpha(i);
        int m22025b = m22025b(alpha2, alpha);
        return Color.argb(m22025b, m22023d(Color.red(i), alpha2, Color.red(i2), alpha, m22025b), m22023d(Color.green(i), alpha2, Color.green(i2), alpha, m22025b), m22023d(Color.blue(i), alpha2, Color.blue(i2), alpha, m22025b));
    }

    /* renamed from: d */
    private static int m22023d(int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            return 0;
        }
        return (((i * 255) * i2) + ((i3 * i4) * (255 - i2))) / (i5 * 255);
    }

    /* renamed from: e */
    public static int m22022e(int i, int i2) {
        if (i2 < 0 || i2 > 255) {
            throw new IllegalArgumentException("alpha must be between 0 and 255.");
        }
        return (i & 16777215) | (i2 << 24);
    }
}
