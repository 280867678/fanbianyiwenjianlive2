package com.huawei.hms.push;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.huawei.hms.push.y */
/* loaded from: classes.dex */
public class ReceiverThreadPoolExecutor {

    /* renamed from: a */
    private static final Object f16222a = new Object();

    /* renamed from: b */
    private static ThreadPoolExecutor f16223b = new ThreadPoolExecutor(1, 50, 60, TimeUnit.SECONDS, new LinkedBlockingQueue());

    /* renamed from: a */
    public static ThreadPoolExecutor m8067a() {
        ThreadPoolExecutor threadPoolExecutor;
        synchronized (f16222a) {
            threadPoolExecutor = f16223b;
        }
        return threadPoolExecutor;
    }
}
