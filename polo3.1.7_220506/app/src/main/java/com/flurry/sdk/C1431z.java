package com.flurry.sdk;

import java.lang.Thread;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* renamed from: com.flurry.sdk.z */
/* loaded from: classes.dex */
public final class C1431z {

    /* renamed from: c */
    public static C1431z f3237c;

    /* renamed from: b */
    public final Map<Thread.UncaughtExceptionHandler, Void> f3239b = new WeakHashMap();

    /* renamed from: a */
    public final Thread.UncaughtExceptionHandler f3238a = Thread.getDefaultUncaughtExceptionHandler();

    /* renamed from: com.flurry.sdk.z$a */
    /* loaded from: classes.dex */
    public final class C1432a implements Thread.UncaughtExceptionHandler {
        public C1432a() {
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public final void uncaughtException(Thread thread, Throwable th) {
            for (Thread.UncaughtExceptionHandler uncaughtExceptionHandler : C1431z.this.m19275c()) {
                try {
                    uncaughtExceptionHandler.uncaughtException(thread, th);
                } catch (Throwable unused) {
                }
            }
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = C1431z.this.f3238a;
            if (uncaughtExceptionHandler2 != null) {
                try {
                    uncaughtExceptionHandler2.uncaughtException(thread, th);
                } catch (Throwable unused2) {
                }
            }
        }

        public /* synthetic */ C1432a(C1431z zVar, byte b) {
            this();
        }
    }

    public C1431z() {
        Thread.setDefaultUncaughtExceptionHandler(new C1432a(this, (byte) 0));
    }

    /* renamed from: a */
    public static synchronized C1431z m19277a() {
        C1431z zVar;
        synchronized (C1431z.class) {
            if (f3237c == null) {
                f3237c = new C1431z();
            }
            zVar = f3237c;
        }
        return zVar;
    }

    /* renamed from: b */
    public static synchronized void m19276b() {
        synchronized (C1431z.class) {
            if (f3237c != null) {
                Thread.setDefaultUncaughtExceptionHandler(f3237c.f3238a);
            }
            f3237c = null;
        }
    }

    /* renamed from: c */
    public final Set<Thread.UncaughtExceptionHandler> m19275c() {
        Set<Thread.UncaughtExceptionHandler> keySet;
        synchronized (this.f3239b) {
            keySet = this.f3239b.keySet();
        }
        return keySet;
    }
}
