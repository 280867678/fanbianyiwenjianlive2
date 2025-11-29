package com.github.chrisbanes.photoview;

import android.annotation.TargetApi;
import android.os.Build;
import android.view.View;

/* renamed from: com.github.chrisbanes.photoview.a */
/* loaded from: classes.dex */
class C4192a {
    /* renamed from: a */
    public static void m18059a(View view, Runnable runnable) {
        if (Build.VERSION.SDK_INT >= 16) {
            m18060b(view, runnable);
        } else {
            view.postDelayed(runnable, 16L);
        }
    }

    @TargetApi(16)
    /* renamed from: b */
    private static void m18060b(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }
}
