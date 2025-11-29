package com.mixpanel.android.util;

import android.content.Context;
import android.graphics.Color;

/* renamed from: com.mixpanel.android.util.k */
/* loaded from: classes3.dex */
public class C8440k {
    /* renamed from: a */
    public static float m42378a(float f, Context context) {
        return f * (context.getResources().getDisplayMetrics().densityDpi / 160.0f);
    }

    /* renamed from: a */
    public static int m42377a(int i, int i2) {
        return Color.rgb((Color.red(i) / 2) + (Color.red(i2) / 2), (Color.green(i) / 2) + (Color.green(i2) / 2), (Color.blue(i) / 2) + (Color.blue(i2) / 2));
    }
}
