package com.tencent.smtt.sdk.p394ui.dialog;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.WindowManager;

/* renamed from: com.tencent.smtt.sdk.ui.dialog.c */
/* loaded from: classes5.dex */
public class C13243c {

    /* renamed from: a */
    private static float f46337a = -1.0f;

    /* renamed from: b */
    private static int f46338b = -1;

    /* renamed from: c */
    private static int f46339c = -1;

    /* renamed from: a */
    public static int m26765a(Context context) {
        if (f46338b == -1) {
            m26763b(context);
        }
        return f46338b;
    }

    /* renamed from: a */
    public static int m26764a(Context context, float f) {
        return m26762b(context, (f * 160.0f) / 320.0f);
    }

    /* renamed from: b */
    public static int m26762b(Context context, float f) {
        if (f46337a == -1.0f) {
            m26763b(context);
        }
        return (int) ((f * f46337a) + 0.5f);
    }

    /* renamed from: b */
    private static void m26763b(Context context) {
        if (f46337a < 0.0f) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            f46337a = displayMetrics.density;
            f46338b = displayMetrics.heightPixels;
        }
    }
}
