package com.wasai.apk.p436j;

import android.content.Context;

/* renamed from: com.wasai.apk.j.f */
/* loaded from: classes2.dex */
public class DevicesUtil {
    /* renamed from: a */
    public static int m3873a(Context context, float f) {
        return (int) ((context.getResources().getDisplayMetrics().density * f) + 0.5f);
    }

    /* renamed from: a */
    public static int m3874a(Context context) {
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    /* renamed from: b */
    public static int m3872b(Context context) {
        return context.getResources().getDisplayMetrics().heightPixels;
    }
}
