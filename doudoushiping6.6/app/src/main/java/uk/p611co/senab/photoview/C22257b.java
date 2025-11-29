package uk.p611co.senab.photoview;

import android.annotation.TargetApi;
import android.os.Build;
import android.view.View;

/* renamed from: uk.co.senab.photoview.b */
/* loaded from: classes.dex */
public class C22257b {

    /* renamed from: a */
    private static final int f67744a = 16;

    @TargetApi(5)
    /* renamed from: b */
    private static int m142b(int i) {
        return (i & 65280) >> 8;
    }

    @TargetApi(11)
    /* renamed from: c */
    private static int m140c(int i) {
        return (i & 65280) >> 8;
    }

    /* renamed from: a */
    public static void m143a(View view, Runnable runnable) {
        if (Build.VERSION.SDK_INT >= 16) {
            m141b(view, runnable);
        } else {
            view.postDelayed(runnable, 16L);
        }
    }

    @TargetApi(16)
    /* renamed from: b */
    private static void m141b(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }

    /* renamed from: a */
    public static int m144a(int i) {
        if (Build.VERSION.SDK_INT >= 11) {
            return m140c(i);
        }
        return m142b(i);
    }
}
