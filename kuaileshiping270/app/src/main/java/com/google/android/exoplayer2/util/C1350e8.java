package com.google.android.exoplayer2.util;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.RestrictTo;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* renamed from: com.google.android.exoplayer2.util.e8 */
/* loaded from: classes6.dex */
public class C1350e8 {
    public static final Handler OooO00o = new Handler(Looper.getMainLooper());
    public static final ExecutorService OooO0O0 = Executors.newCachedThreadPool();

    public static void OooO00o(int i, Runnable runnable) {
        if (i == 1) {
            OooO0O0(runnable);
        } else if (i != 2) {
            runnable.run();
        } else {
            OooO0o0(runnable);
        }
    }

    public static void OooO0O0(Runnable runnable) {
        OooO0OO(runnable, 0L);
    }

    public static void OooO0OO(Runnable runnable, long j) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread() && j == 0) {
            runnable.run();
        } else {
            OooO00o.postDelayed(runnable, j);
        }
    }

    public static void OooO0Oo(Runnable runnable) {
        OooO0O0.submit(runnable);
    }

    public static void OooO0o0(Runnable runnable) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            OooO0O0.submit(runnable);
        } else {
            runnable.run();
        }
    }
}
