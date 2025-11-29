package com.blankj.utilcode.util;

import android.os.Build;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: com.blankj.utilcode.util.d0 */
/* loaded from: classes.dex */
public class C3361d0 {
    /* renamed from: a */
    public static boolean m15432a() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 17) {
            return TextUtils.getLayoutDirectionFromLocale(i >= 24 ? C3347a0.m15347a().getResources().getConfiguration().getLocales().get(0) : C3347a0.m15347a().getResources().getConfiguration().locale) == 1;
        }
        return false;
    }

    /* renamed from: b */
    public static View m15433b(int i) {
        return ((LayoutInflater) C3347a0.m15347a().getSystemService("layout_inflater")).inflate(i, (ViewGroup) null);
    }

    /* renamed from: c */
    public static void m15434c(Runnable runnable) {
        C3358c0.m15394F(runnable);
    }
}
