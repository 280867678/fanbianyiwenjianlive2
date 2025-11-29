package com.tencent.smtt.sdk.ui.dialog;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.WindowManager;

/* loaded from: classes3.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private static float f1876a = -1.0f;

    /* renamed from: b  reason: collision with root package name */
    private static int f1877b = -1;
    private static int c = -1;

    public static int a(Context context) {
        if (f1877b == -1) {
            b(context);
        }
        return f1877b;
    }

    public static int a(Context context, float f) {
        return b(context, (f * 160.0f) / 320.0f);
    }

    public static int b(Context context, float f) {
        if (f1876a == -1.0f) {
            b(context);
        }
        return (int) ((f * f1876a) + 0.5f);
    }

    private static void b(Context context) {
        if (f1876a < 0.0f) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            f1876a = displayMetrics.density;
            f1877b = displayMetrics.heightPixels;
        }
    }
}
