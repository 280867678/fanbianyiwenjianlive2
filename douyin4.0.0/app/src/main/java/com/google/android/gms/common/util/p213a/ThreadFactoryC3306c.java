package com.google.android.gms.common.util.p213a;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C3156aa;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

@KeepForSdk
/* renamed from: com.google.android.gms.common.util.a.c */
/* loaded from: classes.dex */
public class ThreadFactoryC3306c implements ThreadFactory {

    /* renamed from: a */
    private final String f21773a;

    /* renamed from: b */
    private final int f21774b;

    /* renamed from: c */
    private final AtomicInteger f21775c;

    /* renamed from: d */
    private final ThreadFactory f21776d;

    @KeepForSdk
    public ThreadFactoryC3306c(String str) {
        this(str, 0);
    }

    private ThreadFactoryC3306c(String str, int i) {
        this.f21775c = new AtomicInteger();
        this.f21776d = Executors.defaultThreadFactory();
        this.f21773a = (String) C3156aa.m21634a(str, (Object) "Name must not be null");
        this.f21774b = 0;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread newThread = this.f21776d.newThread(new RunnableC3307d(runnable, 0));
        String str = this.f21773a;
        int andIncrement = this.f21775c.getAndIncrement();
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 13);
        sb.append(str);
        sb.append("[");
        sb.append(andIncrement);
        sb.append("]");
        newThread.setName(sb.toString());
        return newThread;
    }
}
