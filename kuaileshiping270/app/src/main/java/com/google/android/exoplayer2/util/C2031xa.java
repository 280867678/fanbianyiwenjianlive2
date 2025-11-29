package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.C2068ya;
import java.util.Timer;
import java.util.TimerTask;

/* renamed from: com.google.android.exoplayer2.util.xa */
/* loaded from: classes6.dex */
public final class C2031xa {
    public Timer OooO00o;
    public OooO00o OooO0O0;
    public C2068ya OooO0OO;

    /* renamed from: com.google.android.exoplayer2.util.xa$OooO00o */
    /* loaded from: classes6.dex */
    public class OooO00o extends TimerTask {
        public OooO00o() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public final void run() {
            C1779qa.OooO0OO(3, "HttpRequestTimeoutTimer", "HttpRequest timed out. Cancelling.");
            C2068ya yaVar = C2031xa.this.OooO0OO;
            long currentTimeMillis = System.currentTimeMillis() - yaVar.OooOo00;
            C1779qa.OooO0OO(3, "HttpStreamRequest", "Timeout (" + currentTimeMillis + "MS) for url: " + yaVar.OooOO0);
            yaVar.OooOo0 = 629;
            yaVar.OooOoO = true;
            yaVar.OooO0OO();
            C1779qa.OooO0OO(3, "HttpStreamRequest", "Cancelling http request: " + yaVar.OooOO0);
            synchronized (yaVar.OooO) {
                yaVar.OooOOo = true;
            }
            if (!yaVar.OooOOo0) {
                yaVar.OooOOo0 = true;
                if (yaVar.OooOOOo != null) {
                    new C2068ya.OooO00o().start();
                }
            }
        }

        public /* synthetic */ OooO00o(C2031xa xaVar, byte b) {
            this();
        }
    }

    public C2031xa(C2068ya yaVar) {
        this.OooO0OO = yaVar;
    }

    public final synchronized void OooO00o() {
        if (this.OooO00o != null) {
            this.OooO00o.cancel();
            this.OooO00o = null;
            C1779qa.OooO0OO(3, "HttpRequestTimeoutTimer", "HttpRequestTimeoutTimer stopped.");
        }
        this.OooO0O0 = null;
    }

    public final synchronized void OooO0O0(long j) {
        if (this.OooO00o != null) {
            OooO00o();
        }
        this.OooO00o = new Timer("HttpRequestTimeoutTimer");
        OooO00o oooO00o = new OooO00o(this, (byte) 0);
        this.OooO0O0 = oooO00o;
        this.OooO00o.schedule(oooO00o, j);
        C1779qa.OooO0OO(3, "HttpRequestTimeoutTimer", "HttpRequestTimeoutTimer started: " + j + "MS");
    }
}
