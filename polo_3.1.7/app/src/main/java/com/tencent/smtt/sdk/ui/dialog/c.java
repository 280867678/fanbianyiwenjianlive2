package com.tencent.smtt.sdk.ui.dialog;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.WindowManager;

/* loaded from: classes2.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public static float f7169a = -1.0f;

    /* renamed from: b  reason: collision with root package name */
    public static int f7170b = -1;

    /* renamed from: c  reason: collision with root package name */
    public static int f7171c = -1;

    public static int a(Context context) {
        if (f7170b == -1) {
            b(context);
        }
        return f7170b;
    }

    public static int a(Context context, float f2) {
        return b(context, (f2 * 160.0f) / 320.0f);
    }

    public static int b(Context context, float f2) {
        if (f7169a == -1.0f) {
            b(context);
        }
        return (int) ((f2 * f7169a) + 0.5f);
    }

    public static void b(Context context) {
        if (f7169a < 0.0f) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            f7169a = displayMetrics.density;
            f7170b = displayMetrics.heightPixels;
        }
    }
}
