package com.google.android.gms.common.util.p193a;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C2793aa;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

@KeepForSdk
/* renamed from: com.google.android.gms.common.util.a.c */
/* loaded from: classes.dex */
public class ThreadFactoryC2943c implements ThreadFactory {

    /* renamed from: a */
    private final String f19747a;

    /* renamed from: b */
    private final int f19748b;

    /* renamed from: c */
    private final AtomicInteger f19749c;

    /* renamed from: d */
    private final ThreadFactory f19750d;

    @KeepForSdk
    public ThreadFactoryC2943c(String str) {
        this(str, 0);
    }

    private ThreadFactoryC2943c(String str, int i) {
        this.f19749c = new AtomicInteger();
        this.f19750d = Executors.defaultThreadFactory();
        this.f19747a = (String) C2793aa.m19049a(str, (Object) "Name must not be null");
        this.f19748b = 0;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread newThread = this.f19750d.newThread(new RunnableC2944d(runnable, 0));
        String str = this.f19747a;
        int andIncrement = this.f19749c.getAndIncrement();
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 13);
        sb.append(str);
        sb.append("[");
        sb.append(andIncrement);
        sb.append("]");
        newThread.setName(sb.toString());
        return newThread;
    }
}
