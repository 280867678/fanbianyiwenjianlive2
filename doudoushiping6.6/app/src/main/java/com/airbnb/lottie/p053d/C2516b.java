package com.airbnb.lottie.p053d;

/* renamed from: com.airbnb.lottie.d.b */
/* loaded from: classes2.dex */
public class C2516b {
    /* renamed from: a */
    private static float m67572a(float f) {
        return f <= 0.0031308f ? f * 12.92f : (float) ((Math.pow(f, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    /* renamed from: b */
    private static float m67570b(float f) {
        return f <= 0.04045f ? f / 12.92f : (float) Math.pow((f + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    /* renamed from: a */
    public static int m67571a(float f, int i, int i2) {
        float f2 = ((i >> 24) & 255) / 255.0f;
        float b = m67570b(((i >> 16) & 255) / 255.0f);
        float b2 = m67570b(((i >> 8) & 255) / 255.0f);
        float b3 = m67570b((i & 255) / 255.0f);
        float b4 = m67570b(((i2 >> 16) & 255) / 255.0f);
        float b5 = m67570b(((i2 >> 8) & 255) / 255.0f);
        float b6 = b3 + (f * (m67570b((i2 & 255) / 255.0f) - b3));
        return (Math.round(m67572a(b + ((b4 - b) * f)) * 255.0f) << 16) | (Math.round((f2 + (((((i2 >> 24) & 255) / 255.0f) - f2) * f)) * 255.0f) << 24) | (Math.round(m67572a(b2 + ((b5 - b2) * f)) * 255.0f) << 8) | Math.round(m67572a(b6) * 255.0f);
    }
}
