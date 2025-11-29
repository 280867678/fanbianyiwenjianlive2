package com.tencent.smtt.sdk.p059ui.dialog;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.WindowManager;

/* renamed from: com.tencent.smtt.sdk.ui.dialog.c */
/* loaded from: classes2.dex */
public class C3767c {

    /* renamed from: a */
    public static float f11285a = -1.0f;

    /* renamed from: b */
    public static int f11286b = -1;

    /* renamed from: c */
    public static int f11287c = -1;

    /* renamed from: a */
    public static int m11504a(Context context) {
        if (f11286b == -1) {
            m11502b(context);
        }
        return f11286b;
    }

    /* renamed from: a */
    public static int m11503a(Context context, float f) {
        return m11501b(context, (f * 160.0f) / 320.0f);
    }

    /* renamed from: b */
    public static int m11501b(Context context, float f) {
        if (f11285a == -1.0f) {
            m11502b(context);
        }
        return (int) ((f * f11285a) + 0.5f);
    }

    /* renamed from: b */
    public static void m11502b(Context context) {
        if (f11285a < 0.0f) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            f11285a = displayMetrics.density;
            f11286b = displayMetrics.heightPixels;
        }
    }
}
