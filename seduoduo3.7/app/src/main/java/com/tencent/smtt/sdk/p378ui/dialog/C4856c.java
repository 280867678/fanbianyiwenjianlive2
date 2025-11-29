package com.tencent.smtt.sdk.p378ui.dialog;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.WindowManager;

/* renamed from: com.tencent.smtt.sdk.ui.dialog.c */
/* loaded from: classes2.dex */
public class C4856c {

    /* renamed from: a */
    public static float f33653a = -1.0f;

    /* renamed from: b */
    public static int f33654b = -1;

    /* renamed from: c */
    public static int f33655c = -1;

    /* renamed from: a */
    public static int m7770a(Context context) {
        if (f33654b == -1) {
            m7768b(context);
        }
        return f33654b;
    }

    /* renamed from: a */
    public static int m7769a(Context context, float f) {
        return m7767b(context, (f * 160.0f) / 320.0f);
    }

    /* renamed from: b */
    public static int m7767b(Context context, float f) {
        if (f33653a == -1.0f) {
            m7768b(context);
        }
        return (int) ((f * f33653a) + 0.5f);
    }

    /* renamed from: b */
    public static void m7768b(Context context) {
        if (f33653a < 0.0f) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            f33653a = displayMetrics.density;
            f33654b = displayMetrics.heightPixels;
        }
    }
}
