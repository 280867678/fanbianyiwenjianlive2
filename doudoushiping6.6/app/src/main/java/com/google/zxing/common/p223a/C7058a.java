package com.google.zxing.common.p223a;

/* renamed from: com.google.zxing.common.a.a */
/* loaded from: classes4.dex */
public final class C7058a {
    /* renamed from: a */
    public static int m46805a(float f) {
        return (int) (f + (f < 0.0f ? -0.5f : 0.5f));
    }

    private C7058a() {
    }

    /* renamed from: a */
    public static float m46804a(float f, float f2, float f3, float f4) {
        double d = f - f3;
        double d2 = f2 - f4;
        Double.isNaN(d);
        Double.isNaN(d);
        Double.isNaN(d2);
        Double.isNaN(d2);
        return (float) Math.sqrt((d * d) + (d2 * d2));
    }

    /* renamed from: a */
    public static float m46803a(int i, int i2, int i3, int i4) {
        double d = i - i3;
        double d2 = i2 - i4;
        Double.isNaN(d);
        Double.isNaN(d);
        Double.isNaN(d2);
        Double.isNaN(d2);
        return (float) Math.sqrt((d * d) + (d2 * d2));
    }

    /* renamed from: a */
    public static int m46802a(int[] iArr) {
        int i = 0;
        for (int i2 : iArr) {
            i += i2;
        }
        return i;
    }
}
