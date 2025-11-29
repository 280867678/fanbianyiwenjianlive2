package org.xutils.common.util;

import org.xutils.C21620x;

/* loaded from: classes.dex */
public final class DensityUtil {

    /* renamed from: a */
    private static float f66847a = -1.0f;

    /* renamed from: b */
    private static int f66848b = -1;

    /* renamed from: c */
    private static int f66849c = -1;

    private DensityUtil() {
    }

    public static float getDensity() {
        if (f66847a <= 0.0f) {
            f66847a = C21620x.app().getResources().getDisplayMetrics().density;
        }
        return f66847a;
    }

    public static int dip2px(float f) {
        return (int) ((f * getDensity()) + 0.5f);
    }

    public static int px2dip(float f) {
        return (int) ((f / getDensity()) + 0.5f);
    }

    public static int sp2px(float f) {
        return (int) ((f * getDensity()) + 0.5f);
    }

    public static int getScreenWidth() {
        if (f66848b <= 0) {
            f66848b = C21620x.app().getResources().getDisplayMetrics().widthPixels;
        }
        return f66848b;
    }

    public static int getScreenHeight() {
        if (f66849c <= 0) {
            f66849c = C21620x.app().getResources().getDisplayMetrics().heightPixels;
        }
        return f66849c;
    }
}
