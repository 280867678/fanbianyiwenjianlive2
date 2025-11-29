package com.flurry.sdk;

import java.util.TimerTask;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;

/* renamed from: com.flurry.sdk.h */
/* loaded from: classes.dex */
public abstract class AbstractC1320h {

    /* renamed from: c */
    public static Runnable f3011c = new Runnable() { // from class: com.flurry.sdk.h.1
        @Override // java.lang.Runnable
        public final void run() {
        }
    };
    public final boolean concurrent;
    public final String description;
    public final boolean syncFlush;
    public final AbstractC1320h target;

    /* renamed from: com.flurry.sdk.h$a */
    /* loaded from: classes.dex */
    public class C1322a extends FutureTask<Void> {

        /* renamed from: a */
        public TimerTask f3012a;

        /* renamed from: b */
        public final AbstractC1320h f3013b;

        /* renamed from: d */
        public final int f3015d = 0;

        /* renamed from: e */
        public final int f3016e = 1;

        /* renamed from: f */
        public final int f3017f = 2;

        /* renamed from: g */
        public int f3018g;

        public C1322a(AbstractC1320h hVar, Runnable runnable) {
            super(runnable, null);
            this.f3013b = hVar;
            if (runnable == AbstractC1320h.f3011c) {
                this.f3018g = 0;
            } else {
                this.f3018g = 1;
            }
        }

        /* renamed from: a */
        public final synchronized boolean m19355a() {
            return this.f3018g == 0;
        }

        @Override // java.util.concurrent.FutureTask, java.util.concurrent.Future
        public synchronized boolean cancel(boolean z) {
            super.cancel(z);
            if (this.f3012a != null) {
                this.f3012a.cancel();
            }
            return true;
        }

        @Override // java.util.concurrent.FutureTask, java.util.concurrent.RunnableFuture, java.lang.Runnable
        public synchronized void run() {
            if (this.f3018g == 1) {
                this.f3018g = 2;
                if (!this.f3013b.wrapRunnable(this)) {
                    this.f3013b.wrapNextRunnable(this);
                }
                this.f3018g = 1;
                return;
            }
            super.run();
        }

        /* renamed from: a */
        public final synchronized void m19354a(TimerTask timerTask) {
            if (!isDone()) {
                this.f3012a = timerTask;
            } else {
                this.f3012a.cancel();
            }
        }
    }

    public AbstractC1320h(String str, AbstractC1320h hVar, boolean z) {
        this(str, hVar, z, hVar == null ? false : hVar.syncFlush);
    }

    public abstract void cleanupTask(Runnable runnable);

    public void flush(Runnable runnable) {
    }

    public abstract Future<Void> runAfter(Runnable runnable, long j);

    public abstract Future<Void> runAsync(Runnable runnable);

    public abstract void runSync(Runnable runnable) throws CancellationException;

    public final boolean wrapNextRunnable(Runnable runnable) {
        for (AbstractC1320h hVar = this.target; hVar != null; hVar = hVar.target) {
            if (hVar.wrapRunnable(runnable)) {
                return true;
            }
        }
        runnable.run();
        return true;
    }

    public boolean wrapRunnable(Runnable runnable) {
        return false;
    }

    public AbstractC1320h(String str, AbstractC1320h hVar, boolean z, boolean z2) {
        this.description = str;
        this.target = hVar;
        this.concurrent = z;
        this.syncFlush = z2;
    }
}
