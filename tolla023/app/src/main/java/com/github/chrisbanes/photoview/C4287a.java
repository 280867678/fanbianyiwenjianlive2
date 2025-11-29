package com.github.chrisbanes.photoview;

import android.annotation.TargetApi;
import android.os.Build;
import android.view.View;

/* renamed from: com.github.chrisbanes.photoview.a */
/* loaded from: classes.dex */
class C4287a {
    /* renamed from: a */
    public static void m13301a(View view, Runnable runnable) {
        if (Build.VERSION.SDK_INT >= 16) {
            m13300b(view, runnable);
        } else {
            view.postDelayed(runnable, 16L);
        }
    }

    @TargetApi(16)
    /* renamed from: b */
    private static void m13300b(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }
}
