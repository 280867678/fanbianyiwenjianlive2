package com.blankj.utilcode.util;

import android.os.Build;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: com.blankj.utilcode.util.d0 */
/* loaded from: classes.dex */
public class C3379d0 {
    /* renamed from: a */
    public static boolean m14392a() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 17) {
            return TextUtils.getLayoutDirectionFromLocale(i >= 24 ? C3365a0.m14476a().getResources().getConfiguration().getLocales().get(0) : C3365a0.m14476a().getResources().getConfiguration().locale) == 1;
        }
        return false;
    }

    /* renamed from: b */
    public static View m14391b(int i) {
        return ((LayoutInflater) C3365a0.m14476a().getSystemService("layout_inflater")).inflate(i, (ViewGroup) null);
    }

    /* renamed from: c */
    public static void m14390c(Runnable runnable) {
        C3376c0.m14430F(runnable);
    }
}
