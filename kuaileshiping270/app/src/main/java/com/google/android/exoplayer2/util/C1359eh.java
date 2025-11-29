package com.google.android.exoplayer2.util;

import java.lang.Thread;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* renamed from: com.google.android.exoplayer2.util.eh */
/* loaded from: classes6.dex */
public final class C1359eh {
    public static C1359eh OooO0OO;
    public final Map<Thread.UncaughtExceptionHandler, Void> OooO0O0 = new WeakHashMap();
    public final Thread.UncaughtExceptionHandler OooO00o = Thread.getDefaultUncaughtExceptionHandler();

    /* renamed from: com.google.android.exoplayer2.util.eh$OooO00o */
    /* loaded from: classes6.dex */
    public final class OooO00o implements Thread.UncaughtExceptionHandler {
        public OooO00o() {
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public final void uncaughtException(Thread thread, Throwable th) {
            for (Thread.UncaughtExceptionHandler uncaughtExceptionHandler : C1359eh.this.OooO0O0()) {
                try {
                    uncaughtExceptionHandler.uncaughtException(thread, th);
                } catch (Throwable unused) {
                }
            }
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = C1359eh.this.OooO00o;
            if (uncaughtExceptionHandler2 != null) {
                try {
                    uncaughtExceptionHandler2.uncaughtException(thread, th);
                } catch (Throwable unused2) {
                }
            }
        }

        public /* synthetic */ OooO00o(C1359eh ehVar, byte b) {
            this();
        }
    }

    public C1359eh() {
        Thread.setDefaultUncaughtExceptionHandler(new OooO00o(this, (byte) 0));
    }

    public static synchronized C1359eh OooO00o() {
        C1359eh ehVar;
        synchronized (C1359eh.class) {
            if (OooO0OO == null) {
                OooO0OO = new C1359eh();
            }
            ehVar = OooO0OO;
        }
        return ehVar;
    }

    public final Set<Thread.UncaughtExceptionHandler> OooO0O0() {
        Set<Thread.UncaughtExceptionHandler> keySet;
        synchronized (this.OooO0O0) {
            keySet = this.OooO0O0.keySet();
        }
        return keySet;
    }
}
