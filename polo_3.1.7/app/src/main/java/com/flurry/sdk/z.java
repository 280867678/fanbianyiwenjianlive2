package com.flurry.sdk;

import java.lang.Thread;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class z {

    /* renamed from: c  reason: collision with root package name */
    public static z f2369c;

    /* renamed from: b  reason: collision with root package name */
    public final Map<Thread.UncaughtExceptionHandler, Void> f2371b = new WeakHashMap();

    /* renamed from: a  reason: collision with root package name */
    public final Thread.UncaughtExceptionHandler f2370a = Thread.getDefaultUncaughtExceptionHandler();

    /* loaded from: classes.dex */
    public final class a implements Thread.UncaughtExceptionHandler {
        public a() {
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public final void uncaughtException(Thread thread, Throwable th) {
            for (Thread.UncaughtExceptionHandler uncaughtExceptionHandler : z.this.c()) {
                try {
                    uncaughtExceptionHandler.uncaughtException(thread, th);
                } catch (Throwable unused) {
                }
            }
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = z.this.f2370a;
            if (uncaughtExceptionHandler2 != null) {
                try {
                    uncaughtExceptionHandler2.uncaughtException(thread, th);
                } catch (Throwable unused2) {
                }
            }
        }

        public /* synthetic */ a(z zVar, byte b2) {
            this();
        }
    }

    public z() {
        Thread.setDefaultUncaughtExceptionHandler(new a(this, (byte) 0));
    }

    public static synchronized z a() {
        z zVar;
        synchronized (z.class) {
            if (f2369c == null) {
                f2369c = new z();
            }
            zVar = f2369c;
        }
        return zVar;
    }

    public static synchronized void b() {
        synchronized (z.class) {
            if (f2369c != null) {
                Thread.setDefaultUncaughtExceptionHandler(f2369c.f2370a);
            }
            f2369c = null;
        }
    }

    public final Set<Thread.UncaughtExceptionHandler> c() {
        Set<Thread.UncaughtExceptionHandler> keySet;
        synchronized (this.f2371b) {
            keySet = this.f2371b.keySet();
        }
        return keySet;
    }
}
