package com.umeng.cconfig.p389c;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.umeng.cconfig.c.c */
/* loaded from: classes2.dex */
public final class C6980c {

    /* renamed from: d */
    private static BlockingQueue<Runnable> f28395d = new ArrayBlockingQueue(64);

    /* renamed from: a */
    private static int f28392a = 8;

    /* renamed from: b */
    private static int f28393b = 64;

    /* renamed from: c */
    private static int f28394c = 5;

    /* renamed from: e */
    private static ThreadPoolExecutor f28396e = new ThreadPoolExecutor(f28392a, f28393b, f28394c, TimeUnit.SECONDS, f28395d);

    /* renamed from: a */
    public static void m3548a(Runnable runnable) {
        f28396e.execute(runnable);
    }
}
