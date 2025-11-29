package cc.shinichi.library.view.photoview;

import android.annotation.TargetApi;
import android.os.Build;
import android.view.View;

/* renamed from: cc.shinichi.library.view.photoview.a */
/* loaded from: classes2.dex */
class C1087a {

    /* renamed from: a */
    private static final int f3329a = 16;

    C1087a() {
    }

    /* renamed from: a */
    public static void m69757a(View view, Runnable runnable) {
        if (Build.VERSION.SDK_INT >= 16) {
            m69756b(view, runnable);
        } else {
            view.postDelayed(runnable, 16L);
        }
    }

    @TargetApi(16)
    /* renamed from: b */
    private static void m69756b(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }
}
