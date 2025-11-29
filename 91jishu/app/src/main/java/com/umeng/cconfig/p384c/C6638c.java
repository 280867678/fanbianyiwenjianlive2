package com.umeng.cconfig.p384c;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.umeng.cconfig.c.c */
/* loaded from: classes.dex */
public final class C6638c {

    /* renamed from: d */
    private static BlockingQueue<Runnable> f27637d = new ArrayBlockingQueue(64);

    /* renamed from: a */
    private static int f27634a = 8;

    /* renamed from: b */
    private static int f27635b = 64;

    /* renamed from: c */
    private static int f27636c = 5;

    /* renamed from: e */
    private static ThreadPoolExecutor f27638e = new ThreadPoolExecutor(f27634a, f27635b, f27636c, TimeUnit.SECONDS, f27637d);

    /* renamed from: a */
    public static void m3419a(Runnable runnable) {
        f27638e.execute(runnable);
    }
}
