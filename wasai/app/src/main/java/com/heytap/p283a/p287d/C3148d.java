package com.heytap.p283a.p287d;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* renamed from: com.heytap.a.d.d */
/* loaded from: classes.dex */
public class C3148d {

    /* renamed from: a */
    private static final ExecutorService f15191a = Executors.newSingleThreadExecutor();

    /* renamed from: b */
    private static Handler f15192b = new Handler(Looper.getMainLooper());

    /* renamed from: a */
    public static void m9590a(Runnable runnable) {
        f15191a.execute(runnable);
    }

    /* renamed from: b */
    public static void m9589b(Runnable runnable) {
        f15192b.post(runnable);
    }
}
