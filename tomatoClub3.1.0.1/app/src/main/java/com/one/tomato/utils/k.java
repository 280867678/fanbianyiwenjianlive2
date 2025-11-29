package com.one.tomato.utils;

import android.content.Context;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.one.tomato.mvp.base.BaseApplication;
import org.slf4j.Marker;

/* compiled from: DisplayMetricsUtils.java */
/* loaded from: classes2.dex */
public class k {
    private static final Context a = BaseApplication.g();
    private static DisplayMetrics b = a.getResources().getDisplayMetrics();
    private static String c;

    public static float a(float f) {
        return (f * b.density) + 0.5f;
    }

    public static float b() {
        return b.density;
    }

    public static int c() {
        return b.densityDpi;
    }

    public static float d() {
        return b.heightPixels;
    }

    public static String e() {
        if (TextUtils.isEmpty(c)) {
            c = ((int) f()) + Marker.ANY_MARKER + ((int) d());
        }
        return c;
    }

    public static float f() {
        return b.widthPixels;
    }

    public static float a() {
        return (f() / 16.0f) * 9.0f;
    }

    public static float b(float f) {
        return (f * b.scaledDensity) + 0.5f;
    }
}
