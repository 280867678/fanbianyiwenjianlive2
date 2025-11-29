package org.apache.http.impl.client;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import org.apache.http.conn.HttpClientConnectionManager;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public final class IdleConnectionEvictor {

    /* renamed from: a */
    public final HttpClientConnectionManager f43362a;

    /* renamed from: b */
    public final ThreadFactory f43363b;

    /* renamed from: c */
    public final Thread f43364c;

    /* renamed from: d */
    public final long f43365d;

    /* renamed from: e */
    public final long f43366e;

    /* renamed from: f */
    public volatile Exception f43367f;

    /* loaded from: classes3.dex */
    static class DefaultThreadFactory implements ThreadFactory {
        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, "Connection evictor");
            thread.setDaemon(true);
            return thread;
        }
    }

    public IdleConnectionEvictor(final HttpClientConnectionManager httpClientConnectionManager, ThreadFactory threadFactory, long j, TimeUnit timeUnit, long j2, TimeUnit timeUnit2) {
        Args.m475a(httpClientConnectionManager, "Connection manager");
        this.f43362a = httpClientConnectionManager;
        this.f43363b = threadFactory == null ? new DefaultThreadFactory() : threadFactory;
        this.f43365d = timeUnit != null ? timeUnit.toMillis(j) : j;
        this.f43366e = timeUnit2 != null ? timeUnit2.toMillis(j2) : j2;
        this.f43364c = this.f43363b.newThread(new Runnable() { // from class: org.apache.http.impl.client.IdleConnectionEvictor.1
            @Override // java.lang.Runnable
            public void run() {
                while (!Thread.currentThread().isInterrupted()) {
                    try {
                        Thread.sleep(IdleConnectionEvictor.this.f43365d);
                        httpClientConnectionManager.mo1009a();
                        if (IdleConnectionEvictor.this.f43366e > 0) {
                            httpClientConnectionManager.mo994b(IdleConnectionEvictor.this.f43366e, TimeUnit.MILLISECONDS);
                        }
                    } catch (Exception e) {
                        IdleConnectionEvictor.this.f43367f = e;
                        return;
                    }
                }
            }
        });
    }

    /* renamed from: b */
    public void m1447b() {
        this.f43364c.start();
    }

    /* renamed from: a */
    public void m1451a() {
        this.f43364c.interrupt();
    }

    /* renamed from: a */
    public void m1450a(long j, TimeUnit timeUnit) throws InterruptedException {
        Thread thread = this.f43364c;
        if (timeUnit == null) {
            timeUnit = TimeUnit.MILLISECONDS;
        }
        thread.join(timeUnit.toMillis(j));
    }

    public IdleConnectionEvictor(HttpClientConnectionManager httpClientConnectionManager, long j, TimeUnit timeUnit, long j2, TimeUnit timeUnit2) {
        this(httpClientConnectionManager, null, j, timeUnit, j2, timeUnit2);
    }
}
