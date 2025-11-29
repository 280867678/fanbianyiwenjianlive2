package com.uuzuche.lib_zxing.activity;

import android.content.Context;
import android.util.DisplayMetrics;
import com.uuzuche.lib_zxing.C16571b;

/* renamed from: com.uuzuche.lib_zxing.activity.b */
/* loaded from: classes3.dex */
public class C16570b {
    /* renamed from: a */
    public static void m22333a(Context context) {
        if (context != null) {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            C16571b.f52056c = displayMetrics.density;
            C16571b.f52057d = displayMetrics.densityDpi;
            C16571b.f52054a = displayMetrics.widthPixels;
            C16571b.f52055b = displayMetrics.heightPixels;
            C16571b.f52058e = C16571b.m22331b(context, displayMetrics.widthPixels);
            C16571b.f52059f = C16571b.m22331b(context, displayMetrics.heightPixels);
        }
    }
}
