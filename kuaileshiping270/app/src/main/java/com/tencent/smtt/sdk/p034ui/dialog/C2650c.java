package com.tencent.smtt.sdk.p034ui.dialog;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.WindowManager;

/* renamed from: com.tencent.smtt.sdk.ui.dialog.c */
/* loaded from: classes4.dex */
public class C2650c {

    /* renamed from: a */
    public static float f1851a = -1.0f;

    /* renamed from: b */
    public static int f1852b = -1;

    /* renamed from: c */
    public static int f1853c = -1;

    /* renamed from: a */
    public static int m399a(Context context) {
        if (f1852b == -1) {
            m397b(context);
        }
        return f1852b;
    }

    /* renamed from: a */
    public static int m398a(Context context, float f) {
        return m396b(context, (f * 160.0f) / 320.0f);
    }

    /* renamed from: b */
    public static int m396b(Context context, float f) {
        if (f1851a == -1.0f) {
            m397b(context);
        }
        return (int) ((f * f1851a) + 0.5f);
    }

    /* renamed from: b */
    public static void m397b(Context context) {
        if (f1851a < 0.0f) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            f1851a = displayMetrics.density;
            f1852b = displayMetrics.heightPixels;
        }
    }
}
