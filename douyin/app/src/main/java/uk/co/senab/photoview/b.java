package uk.co.senab.photoview;

import android.annotation.TargetApi;
import android.os.Build;
import android.view.View;
import androidx.core.view.p;

/* compiled from: Compat.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private static final int f10736a = 16;

    public static void a(View view, Runnable runnable) {
        if (Build.VERSION.SDK_INT >= 16) {
            b(view, runnable);
        } else {
            view.postDelayed(runnable, 16L);
        }
    }

    @TargetApi(5)
    private static int b(int i) {
        return (i & p.f) >> 8;
    }

    @TargetApi(16)
    private static void b(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }

    @TargetApi(11)
    private static int c(int i) {
        return (i & p.f) >> 8;
    }

    public static int a(int i) {
        if (Build.VERSION.SDK_INT >= 11) {
            return c(i);
        }
        return b(i);
    }
}
