package com.flurry.sdk;

import java.util.Timer;
import java.util.TimerTask;

/* renamed from: com.flurry.sdk.de */
/* loaded from: classes.dex */
public final class C1159de {

    /* renamed from: a */
    public C1161df f2640a;

    /* renamed from: b */
    public Timer f2641b;

    /* renamed from: c */
    public C1160a f2642c;

    /* renamed from: com.flurry.sdk.de$a */
    /* loaded from: classes.dex */
    public class C1160a extends TimerTask {
        public C1160a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public final void run() {
            C1150cy.m19609a(3, "HttpRequestTimeoutTimer", "HttpRequest timed out. Cancelling.");
            final C1161df dfVar = C1159de.this.f2640a;
            long currentTimeMillis = System.currentTimeMillis() - dfVar.f2655l;
            C1150cy.m19609a(3, "HttpStreamRequest", "Timeout (" + currentTimeMillis + "MS) for url: " + dfVar.f2649f);
            dfVar.f2656m = 629;
            dfVar.f2658o = true;
            dfVar.m19567b();
            C1150cy.m19609a(3, "HttpStreamRequest", "Cancelling http request: " + dfVar.f2649f);
            synchronized (dfVar.f2648e) {
                dfVar.f2654k = true;
            }
            if (!dfVar.f2653j) {
                dfVar.f2653j = true;
                if (dfVar.f2652i != null) {
                    new Thread() { // from class: com.flurry.sdk.df.1
                        @Override // java.lang.Thread, java.lang.Runnable
                        public final void run() {
                            try {
                                if (dfVar.f2652i != null) {
                                    dfVar.f2652i.disconnect();
                                }
                            } catch (Throwable unused) {
                            }
                        }
                    }.start();
                }
            }
        }

        public /* synthetic */ C1160a(C1159de deVar, byte b) {
            this();
        }
    }

    public C1159de(C1161df dfVar) {
        this.f2640a = dfVar;
    }

    /* renamed from: a */
    public final synchronized void m19570a() {
        if (this.f2641b != null) {
            this.f2641b.cancel();
            this.f2641b = null;
            C1150cy.m19609a(3, "HttpRequestTimeoutTimer", "HttpRequestTimeoutTimer stopped.");
        }
        this.f2642c = null;
    }

    /* renamed from: a */
    public final synchronized void m19569a(long j) {
        if (this.f2641b != null) {
            m19570a();
        }
        this.f2641b = new Timer("HttpRequestTimeoutTimer");
        this.f2642c = new C1160a(this, (byte) 0);
        this.f2641b.schedule(this.f2642c, j);
        C1150cy.m19609a(3, "HttpRequestTimeoutTimer", "HttpRequestTimeoutTimer started: " + j + "MS");
    }
}
