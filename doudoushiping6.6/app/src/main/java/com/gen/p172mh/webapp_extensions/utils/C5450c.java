package com.gen.p172mh.webapp_extensions.utils;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.WindowManager;

@TargetApi(14)
/* renamed from: com.gen.mh.webapp_extensions.utils.c */
/* loaded from: classes4.dex */
public class C5450c {

    /* renamed from: a */
    public static boolean f15872a;

    /* renamed from: b */
    public static boolean f15873b;

    /* renamed from: c */
    public static boolean f15874c;

    /* renamed from: d */
    public static float f15875d;

    /* renamed from: e */
    private static Boolean f15876e;

    /* renamed from: f */
    private static Boolean f15877f;

    /* renamed from: g */
    private static Boolean f15878g;

    /* renamed from: h */
    private static Integer f15879h;

    static {
        boolean z = true;
        f15873b = Build.VERSION.SDK_INT >= 14;
        f15872a = Build.VERSION.SDK_INT >= 11;
        if (Build.VERSION.SDK_INT >= 11) {
            z = false;
        }
        f15874c = z;
    }

    /* renamed from: a */
    public static float m52105a(Context context, float f) {
        return f * (m52106a(context).densityDpi / 160.0f);
    }

    /* renamed from: a */
    public static DisplayMetrics m52106a(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics;
    }

    /* renamed from: b */
    public static float m52103b(Context context) {
        return m52106a(context).heightPixels;
    }

    /* renamed from: c */
    public static float m52102c(Context context) {
        return m52106a(context).widthPixels;
    }

    /* renamed from: a */
    public static void m52107a(Activity activity) {
        WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
        attributes.flags |= 1024;
        activity.getWindow().setAttributes(attributes);
        activity.getWindow().addFlags(512);
    }

    /* renamed from: b */
    public static void m52104b(Activity activity) {
        WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
        attributes.flags &= -1025;
        activity.getWindow().setAttributes(attributes);
        activity.getWindow().clearFlags(512);
    }
}
