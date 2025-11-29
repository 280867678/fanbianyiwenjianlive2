package com.google.android.ads.z__;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.util.DisplayMetrics;
import android.view.View;

/* renamed from: com.google.android.ads.z__.h */
/* loaded from: classes8.dex */
public final class C1061h {

    /* renamed from: a */
    private static final char[] f1168a = "0123456789abcdef".toCharArray();

    /* renamed from: a */
    public static long m1011a(double d, int i, DisplayMetrics displayMetrics) {
        return Math.round((i * d) / displayMetrics.density);
    }

    /* renamed from: a */
    public static long m1010a(double d, DisplayMetrics displayMetrics) {
        return m1011a(d, 1, displayMetrics);
    }

    /* renamed from: a */
    public static Activity m1008a(View view) {
        View rootView = view.getRootView();
        if (rootView != null) {
            view = rootView;
        }
        Context context = view.getContext();
        for (int i = 0; (context instanceof ContextWrapper) && i < 10; i++) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    /* renamed from: a */
    public static String m1006a(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i = 0; i < bArr.length; i++) {
            int i2 = bArr[i] & 255;
            cArr[i * 2] = f1168a[i2 >>> 4];
            cArr[(i * 2) + 1] = f1168a[i2 & 15];
        }
        return new String(cArr);
    }

    /* renamed from: a */
    public static boolean m1009a(DisplayMetrics displayMetrics) {
        return (displayMetrics == null || displayMetrics.density == 0.0f) ? false : true;
    }

    /* renamed from: a */
    public static boolean m1007a(String str) {
        return str == null || str.isEmpty();
    }
}
