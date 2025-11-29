package com.tencent.smtt.sdk.p129ui.dialog;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.WindowManager;

/* renamed from: com.tencent.smtt.sdk.ui.dialog.c */
/* loaded from: classes9.dex */
public class C8605c {

    /* renamed from: a */
    private static float f3880a = -1.0f;

    /* renamed from: b */
    private static int f3881b = -1;

    /* renamed from: c */
    private static int f3882c = -1;

    /* renamed from: a */
    public static int m564a(Context context) {
        if (f3881b == -1) {
            m562b(context);
        }
        return f3881b;
    }

    /* renamed from: a */
    public static int m563a(Context context, float f) {
        return m561b(context, (f * 160.0f) / 320.0f);
    }

    /* renamed from: b */
    public static int m561b(Context context, float f) {
        if (f3880a == -1.0f) {
            m562b(context);
        }
        return (int) ((f * f3880a) + 0.5f);
    }

    /* renamed from: b */
    private static void m562b(Context context) {
        if (f3880a < 0.0f) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            f3880a = displayMetrics.density;
            f3881b = displayMetrics.heightPixels;
        }
    }
}
