package com.lxj.xpopup.photoview;

import android.annotation.TargetApi;
import android.os.Build;
import android.view.View;

/* compiled from: Compat.java */
/* renamed from: com.lxj.xpopup.photoview.a */
/* loaded from: classes2.dex */
class C4956a {

    /* renamed from: a */
    private static final int f28054a = 16;

    C4956a() {
    }

    /* renamed from: a */
    public static void m12940a(View view, Runnable runnable) {
        if (Build.VERSION.SDK_INT >= 16) {
            m12939b(view, runnable);
        } else {
            view.postDelayed(runnable, 16L);
        }
    }

    @TargetApi(16)
    /* renamed from: b */
    private static void m12939b(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }
}
