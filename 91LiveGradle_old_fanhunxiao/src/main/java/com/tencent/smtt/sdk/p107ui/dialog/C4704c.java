package com.tencent.smtt.sdk.p107ui.dialog;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.WindowManager;

/* renamed from: com.tencent.smtt.sdk.ui.dialog.c */
public class C4704c {

    /* renamed from: a */
    private static float f2630a = -1.0f;

    /* renamed from: b */
    private static int f2631b = -1;

    /* renamed from: c */
    private static int f2632c = -1;

    /* renamed from: a */
    public static int m2801a(Context context) {
        if (f2631b == -1) {
            m2804b(context);
        }
        return f2631b;
    }

    /* renamed from: a */
    public static int m2802a(Context context, float f) {
        return m2803b(context, (f * 160.0f) / 320.0f);
    }

    /* renamed from: b */
    public static int m2803b(Context context, float f) {
        if (f2630a == -1.0f) {
            m2804b(context);
        }
        return (int) ((f * f2630a) + 0.5f);
    }

    /* renamed from: b */
    private static void m2804b(Context context) {
        if (f2630a < 0.0f) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            f2630a = displayMetrics.density;
            f2631b = displayMetrics.heightPixels;
        }
    }
}
