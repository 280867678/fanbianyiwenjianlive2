package com.amap.api.p213a.p214a;

import android.text.TextUtils;
import java.lang.Thread;
import java.util.concurrent.ThreadFactory;

/* compiled from: AsyncExecutor.java */
/* renamed from: com.amap.api.a.a.ib */
/* loaded from: classes.dex */
final class ThreadFactoryC2132ib implements ThreadFactory {

    /* renamed from: a */
    private static String f10155a = "";

    /* renamed from: c */
    private static Thread.UncaughtExceptionHandler f10156c = new Thread.UncaughtExceptionHandler() { // from class: com.amap.api.a.a.ib.1
        @Override // java.lang.Thread.UncaughtExceptionHandler
        public final void uncaughtException(Thread thread, Throwable th) {
        }
    };

    /* renamed from: b */
    private String f10157b;

    public ThreadFactoryC2132ib(String str) {
        if (TextUtils.isEmpty(f10155a)) {
            f10155a = MD5.m14931b("DYNAMIC_SO_THREAD");
        }
        this.f10157b = "DYNAMIC_SO_THREAD_" + ((String) null);
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable);
        thread.setUncaughtExceptionHandler(f10156c);
        thread.setName(this.f10157b);
        return thread;
    }
}
