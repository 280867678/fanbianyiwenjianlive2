package com.blankj.utilcode.util;

import android.os.Build;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: com.blankj.utilcode.util.d0 */
/* loaded from: classes.dex */
public class C3452d0 {
    /* renamed from: a */
    public static boolean m15301a() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 17) {
            return TextUtils.getLayoutDirectionFromLocale(i >= 24 ? C3438a0.m15386a().getResources().getConfiguration().getLocales().get(0) : C3438a0.m15386a().getResources().getConfiguration().locale) == 1;
        }
        return false;
    }

    /* renamed from: b */
    public static View m15300b(int i) {
        return ((LayoutInflater) C3438a0.m15386a().getSystemService("layout_inflater")).inflate(i, (ViewGroup) null);
    }

    /* renamed from: c */
    public static void m15299c(Runnable runnable) {
        C3449c0.m15339G(runnable);
    }
}
