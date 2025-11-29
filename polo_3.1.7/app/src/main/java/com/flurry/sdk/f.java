package com.flurry.sdk;

import android.os.Handler;
import android.os.Looper;
import com.flurry.sdk.h;
import java.util.Deque;
import java.util.LinkedList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Future;

/* loaded from: classes.dex */
public class f extends i {

    /* renamed from: a  reason: collision with root package name */
    public static final ThreadLocal<f> f1998a = new ThreadLocal<>();

    /* renamed from: b  reason: collision with root package name */
    public Thread f1999b;

    /* loaded from: classes.dex */
    public class a extends h {

        /* renamed from: b  reason: collision with root package name */
        public Deque<Runnable> f2001b = new LinkedList();

        /* renamed from: d  reason: collision with root package name */
        public int f2002d = 1;

        public a(String str, f fVar) {
            super(str, fVar, true);
        }

        @Override // com.flurry.sdk.h
        public final void cleanupTask(Runnable runnable) {
        }

        @Override // com.flurry.sdk.h
        public final synchronized Future<Void> runAfter(Runnable runnable, long j) {
            return this.target.runAfter(new h.a(this, runnable) { // from class: com.flurry.sdk.f.a.2
                @Override // java.util.concurrent.FutureTask
                public final void done() {
                    this.f2193b.cleanupTask(this);
                }
            }, j);
        }

        @Override // com.flurry.sdk.h
        public final synchronized Future<Void> runAsync(Runnable runnable) {
            if (this.f2002d == 0) {
                return this.target.runAsync(runnable);
            }
            h.a aVar = new h.a(this.target, runnable) { // from class: com.flurry.sdk.f.a.1
                @Override // java.util.concurrent.FutureTask
                public final void done() {
                    this.f2193b.cleanupTask(this);
                }
            };
            this.f2001b.add(aVar);
            return aVar;
        }

        @Override // com.flurry.sdk.h
        public final void runSync(Runnable runnable) throws CancellationException {
            boolean z;
            synchronized (this) {
                z = this.f2002d == 0;
            }
            if (z) {
                this.target.runSync(runnable);
                return;
            }
            h.a aVar = new h.a(this.target, h.f2191c);
            synchronized (this) {
                this.f2001b.add(aVar);
            }
            while (!aVar.isDone()) {
                try {
                    aVar.get();
                } catch (CancellationException e2) {
                    throw e2;
                } catch (Exception unused) {
                }
            }
            if (!wrapRunnable(runnable)) {
                wrapNextRunnable(runnable);
            }
            aVar.f2193b.cleanupTask(aVar);
        }
    }

    public f(String str, h hVar) {
        super(str, hVar, false);
    }

    public static f currentActor() {
        return f1998a.get();
    }

    public a createDeferredQueue(String str) {
        return new a(str, this);
    }

    @Override // com.flurry.sdk.h
    public void flush(Runnable runnable) {
        if (Thread.currentThread() == this.f1999b) {
            runnable.run();
        }
    }

    public void postOnMainThread(Runnable runnable) {
        new Handler(Looper.getMainLooper()).post(runnable);
    }

    @Override // com.flurry.sdk.i, com.flurry.sdk.h
    public Future<Void> runAfter(Runnable runnable, long j) {
        return super.runAfter(runnable, j);
    }

    @Override // com.flurry.sdk.i, com.flurry.sdk.h
    public Future<Void> runAsync(Runnable runnable) {
        return super.runAsync(runnable);
    }

    @Override // com.flurry.sdk.i, com.flurry.sdk.h
    public void runSync(Runnable runnable) {
        synchronized (this) {
            if (this.f1999b == Thread.currentThread()) {
                if (!(runnable instanceof h.a)) {
                    runnable.run();
                } else if (this.target != null) {
                    this.target.runSync(runnable);
                }
                return;
            }
            super.runSync(runnable);
        }
    }

    @Override // com.flurry.sdk.i, com.flurry.sdk.h
    public boolean wrapRunnable(Runnable runnable) {
        f fVar;
        Thread thread;
        synchronized (this) {
            fVar = f1998a.get();
            f1998a.set(this);
            thread = this.f1999b;
            this.f1999b = Thread.currentThread();
        }
        try {
            wrapNextRunnable(runnable);
            synchronized (this) {
                this.f1999b = thread;
                f1998a.set(fVar);
            }
            return true;
        } catch (Throwable th) {
            synchronized (this) {
                this.f1999b = thread;
                f1998a.set(fVar);
                throw th;
            }
        }
    }
}
