package io.fabric.sdk.android.services.concurrency.internal;

import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: io.fabric.sdk.android.services.concurrency.internal.d */
/* loaded from: classes.dex */
public class RunnableC17666d<T> extends AbstractFuture<T> implements Runnable {

    /* renamed from: a */
    C17668f f56046a;

    /* renamed from: b */
    private final C17669g f56047b;

    /* renamed from: c */
    private final Callable<T> f56048c;

    /* renamed from: d */
    private final AtomicReference<Thread> f56049d = new AtomicReference<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC17666d(Callable<T> callable, C17668f fVar, C17669g gVar) {
        this.f56048c = callable;
        this.f56046a = fVar;
        this.f56047b = gVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!isDone()) {
            if (this.f56049d.compareAndSet(null, Thread.currentThread())) {
                try {
                    m17713a((RunnableC17666d<T>) this.f56048c.call());
                } catch (Throwable th) {
                    try {
                        if (m17705c().mo17702a(m17703e(), th)) {
                            long a = m17704d().mo17707a(m17703e());
                            this.f56046a = this.f56046a.m17697e();
                            this.f56047b.schedule(this, a, TimeUnit.MILLISECONDS);
                        } else {
                            m17711a(th);
                        }
                    } finally {
                        this.f56049d.getAndSet(null);
                    }
                }
            }
        }
    }

    /* renamed from: c */
    private AbstractC17667e m17705c() {
        return this.f56046a.m17698d();
    }

    /* renamed from: d */
    private AbstractC17663a m17704d() {
        return this.f56046a.m17699c();
    }

    /* renamed from: e */
    private int m17703e() {
        return this.f56046a.m17701a();
    }

    @Override // io.fabric.sdk.android.services.concurrency.internal.AbstractFuture
    /* renamed from: a */
    protected void mo17706a() {
        Thread andSet = this.f56049d.getAndSet(null);
        if (andSet != null) {
            andSet.interrupt();
        }
    }
}
