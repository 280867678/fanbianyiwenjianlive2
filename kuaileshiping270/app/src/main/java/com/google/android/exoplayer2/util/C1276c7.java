package com.google.android.exoplayer2.util;

import android.os.Handler;
import android.os.HandlerThread;
import com.didi.drouter.router.ResultAgent;

/* renamed from: com.google.android.exoplayer2.util.c7 */
/* loaded from: classes6.dex */
public class C1276c7 {
    public static Handler OooO00o;

    /* renamed from: com.google.android.exoplayer2.util.c7$OooO00o */
    /* loaded from: classes6.dex */
    public static class OooO00o implements Runnable {
        public final /* synthetic */ C1313d7 OooO0Oo;

        /* renamed from: com.google.android.exoplayer2.util.c7$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes6.dex */
        public class RunnableC3013OooO00o implements Runnable {
            public RunnableC3013OooO00o() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ResultAgent.OooO0oO(OooO00o.this.OooO0Oo, "timeout");
            }
        }

        public OooO00o(C1313d7 d7Var) {
            this.OooO0Oo = d7Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            C1350e8.OooO0Oo(new RunnableC3013OooO00o());
        }
    }

    public static void OooO00o() {
        if (OooO00o == null) {
            synchronized (C1276c7.class) {
                if (OooO00o == null) {
                    HandlerThread handlerThread = new HandlerThread("timeout-monitor-thread");
                    handlerThread.start();
                    OooO00o = new Handler(handlerThread.getLooper());
                }
            }
        }
    }

    public static void OooO0O0(C1313d7 d7Var, C1349e7 e7Var) {
        long j = d7Var.OooOO0;
        if (j > 0) {
            OooO00o();
            C1387f8.OooO0o0().OooO0O0("monitor for request \"%s\" start, count down \"%sms\"", d7Var.OooOO0(), Long.valueOf(j));
            OooO00o.postDelayed(new OooO00o(d7Var), j);
        }
    }
}
