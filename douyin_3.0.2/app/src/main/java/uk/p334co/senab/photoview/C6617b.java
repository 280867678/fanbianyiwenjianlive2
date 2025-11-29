package uk.p334co.senab.photoview;

import android.annotation.TargetApi;
import android.os.Build;
import android.view.View;
import androidx.core.view.MotionEventCompat;

/* compiled from: Compat.java */
/* renamed from: uk.co.senab.photoview.b */
/* loaded from: classes2.dex */
public class C6617b {

    /* renamed from: a */
    private static final int f34570a = 16;

    @TargetApi(5)
    /* renamed from: b */
    private static int m87b(int i) {
        return (i & MotionEventCompat.f4142f) >> 8;
    }

    @TargetApi(11)
    /* renamed from: c */
    private static int m85c(int i) {
        return (i & MotionEventCompat.f4142f) >> 8;
    }

    /* renamed from: a */
    public static void m88a(View view, Runnable runnable) {
        if (Build.VERSION.SDK_INT >= 16) {
            m86b(view, runnable);
        } else {
            view.postDelayed(runnable, 16L);
        }
    }

    @TargetApi(16)
    /* renamed from: b */
    private static void m86b(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }

    /* renamed from: a */
    public static int m89a(int i) {
        if (Build.VERSION.SDK_INT >= 11) {
            return m85c(i);
        }
        return m87b(i);
    }
}
