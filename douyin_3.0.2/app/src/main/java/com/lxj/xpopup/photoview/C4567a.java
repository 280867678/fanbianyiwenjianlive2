package com.lxj.xpopup.photoview;

import android.annotation.TargetApi;
import android.os.Build;
import android.view.View;

/* compiled from: Compat.java */
/* renamed from: com.lxj.xpopup.photoview.a */
/* loaded from: classes2.dex */
class C4567a {

    /* renamed from: a */
    private static final int f25870a = 16;

    C4567a() {
    }

    /* renamed from: a */
    public static void m10527a(View view, Runnable runnable) {
        if (Build.VERSION.SDK_INT >= 16) {
            m10526b(view, runnable);
        } else {
            view.postDelayed(runnable, 16L);
        }
    }

    @TargetApi(16)
    /* renamed from: b */
    private static void m10526b(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }
}
