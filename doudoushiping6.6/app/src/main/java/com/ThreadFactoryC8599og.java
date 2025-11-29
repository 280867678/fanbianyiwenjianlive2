package com;

import java.util.concurrent.ThreadFactory;

/* compiled from: ۖۢۢۖۖۖۢۖۢۢۖۖۖۖۢۖۢۢۢۖۖۢۖۖۖۢۢۢۖۖ */
/* renamed from: com.og */
/* loaded from: classes6.dex */
public class ThreadFactoryC8599og implements ThreadFactory {

    /* renamed from: a */
    public final /* synthetic */ String f27717a;

    /* renamed from: b */
    public final /* synthetic */ boolean f27718b;

    public ThreadFactoryC8599og(String str, boolean z) {
        this.f27717a = str;
        this.f27718b = z;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, this.f27717a);
        thread.setDaemon(this.f27718b);
        return thread;
    }
}
