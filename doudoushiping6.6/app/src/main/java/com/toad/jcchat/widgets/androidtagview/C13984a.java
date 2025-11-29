package com.toad.jcchat.widgets.androidtagview;

import android.content.Context;
import android.graphics.Color;

/* renamed from: com.toad.jcchat.widgets.androidtagview.a */
/* loaded from: classes5.dex */
public class C13984a {
    /* renamed from: a */
    public static float m25471a(Context context, float f) {
        return (f * context.getResources().getDisplayMetrics().density) + 0.5f;
    }

    /* renamed from: a */
    public static int m25472a(int i, float f) {
        int alpha = Color.alpha(i);
        int red = Color.red(i);
        int green = Color.green(i);
        int blue = Color.blue(i);
        if (red > 127) {
            red = 255 - Math.round((255 - red) * f);
        }
        if (green > 127) {
            green = 255 - Math.round((255 - green) * f);
        }
        if (blue > 127) {
            blue = 255 - Math.round((255 - blue) * f);
        }
        return Color.argb(alpha, Math.min(red, 255), Math.min(green, 255), Math.min(blue, 255));
    }

    /* renamed from: b */
    public static float m25470b(Context context, float f) {
        return f * context.getResources().getDisplayMetrics().scaledDensity;
    }
}
