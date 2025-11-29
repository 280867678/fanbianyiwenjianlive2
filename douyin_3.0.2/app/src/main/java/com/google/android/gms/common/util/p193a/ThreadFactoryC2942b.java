package com.google.android.gms.common.util.p193a;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C2793aa;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

@KeepForSdk
/* renamed from: com.google.android.gms.common.util.a.b */
/* loaded from: classes.dex */
public class ThreadFactoryC2942b implements ThreadFactory {

    /* renamed from: a */
    private final String f19744a;

    /* renamed from: b */
    private final int f19745b;

    /* renamed from: c */
    private final ThreadFactory f19746c;

    @KeepForSdk
    public ThreadFactoryC2942b(String str) {
        this(str, 0);
    }

    private ThreadFactoryC2942b(String str, int i) {
        this.f19746c = Executors.defaultThreadFactory();
        this.f19744a = (String) C2793aa.m19049a(str, (Object) "Name must not be null");
        this.f19745b = 0;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread newThread = this.f19746c.newThread(new RunnableC2944d(runnable, 0));
        newThread.setName(this.f19744a);
        return newThread;
    }
}
