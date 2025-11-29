package com.monter.scrollpiker.piker;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.util.TypedValue;

/* renamed from: com.monter.scrollpiker.piker.e */
/* loaded from: classes2.dex */
public class ScreenUtil {

    /* renamed from: a */
    private static DisplayMetrics f26413a = Resources.getSystem().getDisplayMetrics();

    /* renamed from: a */
    public static int m9899a() {
        return f26413a.widthPixels;
    }

    /* renamed from: b */
    public static int m9895b() {
        return f26413a.heightPixels;
    }

    /* renamed from: c */
    public static float m9893c() {
        return f26413a.density;
    }

    /* renamed from: a */
    public static int m9897a(int i) {
        return m9898a(i);
    }

    /* renamed from: a */
    public static int m9898a(float f) {
        return (int) TypedValue.applyDimension(1, f, f26413a);
    }

    /* renamed from: a */
    public static int m9896a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    /* renamed from: b */
    public static int m9894b(int i) {
        return Math.round(i / m9893c());
    }
}
