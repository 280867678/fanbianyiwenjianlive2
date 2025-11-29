package cc.shinichi.library.view.photoview;

import android.annotation.TargetApi;
import android.os.Build;
import android.view.View;

/* renamed from: cc.shinichi.library.view.photoview.a */
/* loaded from: classes.dex */
class Compat {

    /* renamed from: a */
    private static final int f8897a = 16;

    Compat() {
    }

    /* renamed from: a */
    public static void m29836a(View view, Runnable runnable) {
        if (Build.VERSION.SDK_INT >= 16) {
            m29835b(view, runnable);
        } else {
            view.postDelayed(runnable, 16L);
        }
    }

    @TargetApi(16)
    /* renamed from: b */
    private static void m29835b(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }
}
