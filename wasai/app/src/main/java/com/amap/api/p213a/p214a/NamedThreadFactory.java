package com.amap.api.p213a.p214a;

import android.text.TextUtils;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.amap.api.a.a.ea */
/* loaded from: classes.dex */
public class NamedThreadFactory implements ThreadFactory {

    /* renamed from: a */
    private static final AtomicInteger f9417a = new AtomicInteger(1);

    /* renamed from: b */
    private final AtomicInteger f9418b;

    /* renamed from: c */
    private final String f9419c;

    /* renamed from: d */
    private final boolean f9420d;

    /* renamed from: e */
    private final ThreadGroup f9421e;

    public NamedThreadFactory() {
        this("amap-threadpool-" + f9417a.getAndIncrement(), false);
    }

    public NamedThreadFactory(String str) {
        this(str, false);
    }

    public NamedThreadFactory(String str, boolean z) {
        String str2;
        this.f9418b = new AtomicInteger(1);
        if (TextUtils.isEmpty(str)) {
            str2 = "";
        } else {
            str2 = str + "-thread-";
        }
        this.f9419c = str2;
        this.f9420d = z;
        SecurityManager securityManager = System.getSecurityManager();
        this.f9421e = securityManager == null ? Thread.currentThread().getThreadGroup() : securityManager.getThreadGroup();
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(this.f9421e, runnable, this.f9419c + this.f9418b.getAndIncrement(), 0L);
        thread.setDaemon(this.f9420d);
        return thread;
    }
}
