package tencent.p612t;

import android.graphics.drawable.Drawable;

/* renamed from: tencent.t.e */
/* loaded from: classes.dex */
public class RoundRectDrawableWithShadow extends Drawable {

    /* renamed from: a */
    public static final double f20426a = Math.cos(Math.toRadians(45.0d));

    /* renamed from: a */
    public static float m3426a(float f, float f2, boolean z) {
        if (!z) {
            return f;
        }
        return (float) (((1.0d - f20426a) * f2) + f);
    }

    /* renamed from: b */
    public static float m3425b(float f, float f2, boolean z) {
        if (!z) {
            return f * 1.5f;
        }
        return (float) (((1.0d - f20426a) * f2) + (f * 1.5f));
    }
}
