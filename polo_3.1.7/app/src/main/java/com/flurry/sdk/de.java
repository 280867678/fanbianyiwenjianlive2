package com.flurry.sdk;

import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes.dex */
public final class de {

    /* renamed from: a  reason: collision with root package name */
    public df f1857a;

    /* renamed from: b  reason: collision with root package name */
    public Timer f1858b;

    /* renamed from: c  reason: collision with root package name */
    public a f1859c;

    /* loaded from: classes.dex */
    public class a extends TimerTask {
        public a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public final void run() {
            cy.a(3, "HttpRequestTimeoutTimer", "HttpRequest timed out. Cancelling.");
            final df dfVar = de.this.f1857a;
            long currentTimeMillis = System.currentTimeMillis() - dfVar.l;
            cy.a(3, "HttpStreamRequest", "Timeout (" + currentTimeMillis + "MS) for url: " + dfVar.f1866f);
            dfVar.m = 629;
            dfVar.o = true;
            dfVar.b();
            cy.a(3, "HttpStreamRequest", "Cancelling http request: " + dfVar.f1866f);
            synchronized (dfVar.f1865e) {
                dfVar.k = true;
            }
            if (!dfVar.j) {
                dfVar.j = true;
                if (dfVar.f1869i != null) {
                    new Thread() { // from class: com.flurry.sdk.df.1
                        @Override // java.lang.Thread, java.lang.Runnable
                        public final void run() {
                            try {
                                if (dfVar.f1869i != null) {
                                    dfVar.f1869i.disconnect();
                                }
                            } catch (Throwable unused) {
                            }
                        }
                    }.start();
                }
            }
        }

        public /* synthetic */ a(de deVar, byte b2) {
            this();
        }
    }

    public de(df dfVar) {
        this.f1857a = dfVar;
    }

    public final synchronized void a() {
        if (this.f1858b != null) {
            this.f1858b.cancel();
            this.f1858b = null;
            cy.a(3, "HttpRequestTimeoutTimer", "HttpRequestTimeoutTimer stopped.");
        }
        this.f1859c = null;
    }

    public final synchronized void a(long j) {
        if (this.f1858b != null) {
            a();
        }
        this.f1858b = new Timer("HttpRequestTimeoutTimer");
        this.f1859c = new a(this, (byte) 0);
        this.f1858b.schedule(this.f1859c, j);
        cy.a(3, "HttpRequestTimeoutTimer", "HttpRequestTimeoutTimer started: " + j + "MS");
    }
}
