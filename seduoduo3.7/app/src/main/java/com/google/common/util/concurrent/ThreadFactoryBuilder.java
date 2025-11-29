package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import java.lang.Thread;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

@GwtIncompatible
/* loaded from: classes2.dex */
public final class ThreadFactoryBuilder {

    /* renamed from: a */
    public String f26681a = null;

    /* renamed from: b */
    public Boolean f26682b = null;

    /* renamed from: c */
    public Integer f26683c = null;

    /* renamed from: d */
    public Thread.UncaughtExceptionHandler f26684d = null;

    /* renamed from: e */
    public ThreadFactory f26685e = null;

    /* renamed from: b */
    public static String m16717b(String str, Object... objArr) {
        return String.format(Locale.ROOT, str, objArr);
    }

    /* renamed from: a */
    public ThreadFactoryBuilder m16720a(String str) {
        m16717b(str, 0);
        this.f26681a = str;
        return this;
    }

    /* renamed from: a */
    public ThreadFactoryBuilder m16718a(boolean z) {
        this.f26682b = Boolean.valueOf(z);
        return this;
    }

    /* renamed from: a */
    public ThreadFactory m16722a() {
        return m16721a(this);
    }

    /* renamed from: a */
    public static ThreadFactory m16721a(ThreadFactoryBuilder threadFactoryBuilder) {
        final String str = threadFactoryBuilder.f26681a;
        final Boolean bool = threadFactoryBuilder.f26682b;
        final Integer num = threadFactoryBuilder.f26683c;
        final Thread.UncaughtExceptionHandler uncaughtExceptionHandler = threadFactoryBuilder.f26684d;
        ThreadFactory threadFactory = threadFactoryBuilder.f26685e;
        if (threadFactory == null) {
            threadFactory = Executors.defaultThreadFactory();
        }
        final ThreadFactory threadFactory2 = threadFactory;
        final AtomicLong atomicLong = str != null ? new AtomicLong(0L) : null;
        return new ThreadFactory() { // from class: com.google.common.util.concurrent.ThreadFactoryBuilder.1
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                Thread newThread = threadFactory2.newThread(runnable);
                String str2 = str;
                if (str2 != null) {
                    newThread.setName(ThreadFactoryBuilder.m16717b(str2, Long.valueOf(atomicLong.getAndIncrement())));
                }
                Boolean bool2 = bool;
                if (bool2 != null) {
                    newThread.setDaemon(bool2.booleanValue());
                }
                Integer num2 = num;
                if (num2 != null) {
                    newThread.setPriority(num2.intValue());
                }
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = uncaughtExceptionHandler;
                if (uncaughtExceptionHandler2 != null) {
                    newThread.setUncaughtExceptionHandler(uncaughtExceptionHandler2);
                }
                return newThread;
            }
        };
    }
}
