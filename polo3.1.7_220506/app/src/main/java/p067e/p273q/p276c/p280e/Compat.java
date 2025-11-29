package p067e.p273q.p276c.p280e;

import android.annotation.TargetApi;
import android.os.Build;
import android.view.View;

/* renamed from: e.q.c.e.a */
/* loaded from: classes.dex */
public class Compat {
    /* renamed from: a */
    public static void m4866a(View view, Runnable runnable) {
        if (Build.VERSION.SDK_INT >= 16) {
            m4865b(view, runnable);
        } else {
            view.postDelayed(runnable, 16L);
        }
    }

    @TargetApi(16)
    /* renamed from: b */
    public static void m4865b(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }
}
