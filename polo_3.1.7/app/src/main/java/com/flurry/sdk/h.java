package com.flurry.sdk;

import java.util.TimerTask;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;

/* loaded from: classes.dex */
public abstract class h {

    /* renamed from: c  reason: collision with root package name */
    public static Runnable f2191c = new Runnable() { // from class: com.flurry.sdk.h.1
        @Override // java.lang.Runnable
        public final void run() {
        }
    };
    public final boolean concurrent;
    public final String description;
    public final boolean syncFlush;
    public final h target;

    /* loaded from: classes.dex */
    public class a extends FutureTask<Void> {

        /* renamed from: a  reason: collision with root package name */
        public TimerTask f2192a;

        /* renamed from: b  reason: collision with root package name */
        public final h f2193b;

        /* renamed from: d  reason: collision with root package name */
        public final int f2195d = 0;

        /* renamed from: e  reason: collision with root package name */
        public final int f2196e = 1;

        /* renamed from: f  reason: collision with root package name */
        public final int f2197f = 2;

        /* renamed from: g  reason: collision with root package name */
        public int f2198g;

        public a(h hVar, Runnable runnable) {
            super(runnable, null);
            this.f2193b = hVar;
            if (runnable == h.f2191c) {
                this.f2198g = 0;
            } else {
                this.f2198g = 1;
            }
        }

        public final synchronized boolean a() {
            return this.f2198g == 0;
        }

        @Override // java.util.concurrent.FutureTask, java.util.concurrent.Future
        public synchronized boolean cancel(boolean z) {
            super.cancel(z);
            if (this.f2192a != null) {
                this.f2192a.cancel();
            }
            return true;
        }

        @Override // java.util.concurrent.FutureTask, java.util.concurrent.RunnableFuture, java.lang.Runnable
        public synchronized void run() {
            if (this.f2198g == 1) {
                this.f2198g = 2;
                if (!this.f2193b.wrapRunnable(this)) {
                    this.f2193b.wrapNextRunnable(this);
                }
                this.f2198g = 1;
                return;
            }
            super.run();
        }

        public final synchronized void a(TimerTask timerTask) {
            if (!isDone()) {
                this.f2192a = timerTask;
            } else {
                this.f2192a.cancel();
            }
        }
    }

    public h(String str, h hVar, boolean z) {
        this(str, hVar, z, hVar == null ? false : hVar.syncFlush);
    }

    public abstract void cleanupTask(Runnable runnable);

    public void flush(Runnable runnable) {
    }

    public abstract Future<Void> runAfter(Runnable runnable, long j);

    public abstract Future<Void> runAsync(Runnable runnable);

    public abstract void runSync(Runnable runnable) throws CancellationException;

    public final boolean wrapNextRunnable(Runnable runnable) {
        for (h hVar = this.target; hVar != null; hVar = hVar.target) {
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

    public h(String str, h hVar, boolean z, boolean z2) {
        this.description = str;
        this.target = hVar;
        this.concurrent = z;
        this.syncFlush = z2;
    }
}
