package com.tencent.smtt.sdk.p129ui.dialog;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.WindowManager;

/* renamed from: com.tencent.smtt.sdk.ui.dialog.c */
/* loaded from: classes12.dex */
public class C8599c {

    /* renamed from: a */
    private static float f3882a = -1.0f;

    /* renamed from: b */
    private static int f3883b = -1;

    /* renamed from: c */
    private static int f3884c = -1;

    /* renamed from: a */
    public static int m691a(Context context) {
        if (f3883b == -1) {
            m689b(context);
        }
        return f3883b;
    }

    /* renamed from: a */
    public static int m690a(Context context, float f) {
        return m688b(context, (f * 160.0f) / 320.0f);
    }

    /* renamed from: b */
    public static int m688b(Context context, float f) {
        if (f3882a == -1.0f) {
            m689b(context);
        }
        return (int) ((f * f3882a) + 0.5f);
    }

    /* renamed from: b */
    private static void m689b(Context context) {
        if (f3882a < 0.0f) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            f3882a = displayMetrics.density;
            f3883b = displayMetrics.heightPixels;
        }
    }
}
