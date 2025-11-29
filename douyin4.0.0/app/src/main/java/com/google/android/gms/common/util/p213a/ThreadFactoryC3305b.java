package com.google.android.gms.common.util.p213a;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C3156aa;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

@KeepForSdk
/* renamed from: com.google.android.gms.common.util.a.b */
/* loaded from: classes.dex */
public class ThreadFactoryC3305b implements ThreadFactory {

    /* renamed from: a */
    private final String f21770a;

    /* renamed from: b */
    private final int f21771b;

    /* renamed from: c */
    private final ThreadFactory f21772c;

    @KeepForSdk
    public ThreadFactoryC3305b(String str) {
        this(str, 0);
    }

    private ThreadFactoryC3305b(String str, int i) {
        this.f21772c = Executors.defaultThreadFactory();
        this.f21770a = (String) C3156aa.m21634a(str, (Object) "Name must not be null");
        this.f21771b = 0;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread newThread = this.f21772c.newThread(new RunnableC3307d(runnable, 0));
        newThread.setName(this.f21770a);
        return newThread;
    }
}
