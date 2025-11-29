package com.tencent.smtt.sdk.ui.dialog;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.WindowManager;

/* loaded from: classes3.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private static float f911a = -1.0f;

    /* renamed from: b  reason: collision with root package name */
    private static int f912b = -1;
    private static int c = -1;

    public static int a(Context context) {
        if (f912b == -1) {
            b(context);
        }
        return f912b;
    }

    public static int a(Context context, float f) {
        return b(context, (f * 160.0f) / 320.0f);
    }

    public static int b(Context context, float f) {
        if (f911a == -1.0f) {
            b(context);
        }
        return (int) ((f * f911a) + 0.5f);
    }

    private static void b(Context context) {
        if (f911a < 0.0f) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            f911a = displayMetrics.density;
            f912b = displayMetrics.heightPixels;
        }
    }
}
