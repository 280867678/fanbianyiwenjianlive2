package uk.p611co.senab2.photoview2;

import android.annotation.TargetApi;
import android.os.Build;
import android.view.View;

/* renamed from: uk.co.senab2.photoview2.a */
/* loaded from: classes.dex */
public class C22278a {

    /* renamed from: a */
    private static final int f67805a = 16;

    @TargetApi(5)
    /* renamed from: b */
    private static int m75b(int i) {
        return (i & 65280) >> 8;
    }

    @TargetApi(11)
    /* renamed from: c */
    private static int m73c(int i) {
        return (i & 65280) >> 8;
    }

    /* renamed from: a */
    public static void m76a(View view, Runnable runnable) {
        if (Build.VERSION.SDK_INT >= 16) {
            m74b(view, runnable);
        } else {
            view.postDelayed(runnable, 16L);
        }
    }

    @TargetApi(16)
    /* renamed from: b */
    private static void m74b(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }

    /* renamed from: a */
    public static int m77a(int i) {
        if (Build.VERSION.SDK_INT >= 11) {
            return m73c(i);
        }
        return m75b(i);
    }
}
