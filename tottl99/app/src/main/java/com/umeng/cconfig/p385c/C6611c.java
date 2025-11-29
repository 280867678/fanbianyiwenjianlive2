package com.umeng.cconfig.p385c;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.umeng.cconfig.c.c */
/* loaded from: classes.dex */
public final class C6611c {

    /* renamed from: d */
    private static BlockingQueue<Runnable> f24791d = new ArrayBlockingQueue(64);

    /* renamed from: a */
    private static int f24788a = 8;

    /* renamed from: b */
    private static int f24789b = 64;

    /* renamed from: c */
    private static int f24790c = 5;

    /* renamed from: e */
    private static ThreadPoolExecutor f24792e = new ThreadPoolExecutor(f24788a, f24789b, f24790c, TimeUnit.SECONDS, f24791d);

    /* renamed from: a */
    public static void m28845a(Runnable runnable) {
        f24792e.execute(runnable);
    }
}
