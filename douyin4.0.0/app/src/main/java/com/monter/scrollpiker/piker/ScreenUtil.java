package com.monter.scrollpiker.piker;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.util.TypedValue;

/* renamed from: com.monter.scrollpiker.piker.e */
/* loaded from: classes2.dex */
public class ScreenUtil {

    /* renamed from: a */
    private static DisplayMetrics f28609a = Resources.getSystem().getDisplayMetrics();

    /* renamed from: a */
    public static int m12313a() {
        return f28609a.widthPixels;
    }

    /* renamed from: b */
    public static int m12309b() {
        return f28609a.heightPixels;
    }

    /* renamed from: c */
    public static float m12307c() {
        return f28609a.density;
    }

    /* renamed from: a */
    public static int m12311a(int i) {
        return m12312a(i);
    }

    /* renamed from: a */
    public static int m12312a(float f) {
        return (int) TypedValue.applyDimension(1, f, f28609a);
    }

    /* renamed from: a */
    public static int m12310a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    /* renamed from: b */
    public static int m12308b(int i) {
        return Math.round(i / m12307c());
    }
}
