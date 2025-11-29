package com.flurry.sdk;

import android.os.Handler;
import android.os.Looper;
import com.flurry.sdk.AbstractC1320h;
import java.util.Deque;
import java.util.LinkedList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Future;

/* renamed from: com.flurry.sdk.f */
/* loaded from: classes.dex */
public class C1232f extends C1350i {

    /* renamed from: a */
    public static final ThreadLocal<C1232f> f2800a = new ThreadLocal<>();

    /* renamed from: b */
    public Thread f2801b;

    /* renamed from: com.flurry.sdk.f$a */
    /* loaded from: classes.dex */
    public class C1233a extends AbstractC1320h {

        /* renamed from: b */
        public Deque<Runnable> f2803b = new LinkedList();

        /* renamed from: d */
        public int f2804d = 1;

        public C1233a(String str, C1232f fVar) {
            super(str, fVar, true);
        }

        @Override // com.flurry.sdk.AbstractC1320h
        public final void cleanupTask(Runnable runnable) {
        }

        @Override // com.flurry.sdk.AbstractC1320h
        public final synchronized Future<Void> runAfter(Runnable runnable, long j) {
            return this.target.runAfter(new AbstractC1320h.C1322a(this, runnable) { // from class: com.flurry.sdk.f.a.2
                @Override // java.util.concurrent.FutureTask
                public final void done() {
                    this.f3013b.cleanupTask(this);
                }
            }, j);
        }

        @Override // com.flurry.sdk.AbstractC1320h
        public final synchronized Future<Void> runAsync(Runnable runnable) {
            if (this.f2804d == 0) {
                return this.target.runAsync(runnable);
            }
            AbstractC1320h.C1322a aVar = new AbstractC1320h.C1322a(this.target, runnable) { // from class: com.flurry.sdk.f.a.1
                @Override // java.util.concurrent.FutureTask
                public final void done() {
                    this.f3013b.cleanupTask(this);
                }
            };
            this.f2803b.add(aVar);
            return aVar;
        }

        @Override // com.flurry.sdk.AbstractC1320h
        public final void runSync(Runnable runnable) throws CancellationException {
            boolean z;
            synchronized (this) {
                z = this.f2804d == 0;
            }
            if (z) {
                this.target.runSync(runnable);
                return;
            }
            AbstractC1320h.C1322a aVar = new AbstractC1320h.C1322a(this.target, AbstractC1320h.f3011c);
            synchronized (this) {
                this.f2803b.add(aVar);
            }
            while (!aVar.isDone()) {
                try {
                    aVar.get();
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception unused) {
                }
            }
            if (!wrapRunnable(runnable)) {
                wrapNextRunnable(runnable);
            }
            aVar.f3013b.cleanupTask(aVar);
        }
    }

    public C1232f(String str, AbstractC1320h hVar) {
        super(str, hVar, false);
    }

    public static C1232f currentActor() {
        return f2800a.get();
    }

    public C1233a createDeferredQueue(String str) {
        return new C1233a(str, this);
    }

    @Override // com.flurry.sdk.AbstractC1320h
    public void flush(Runnable runnable) {
        if (Thread.currentThread() == this.f2801b) {
            runnable.run();
        }
    }

    public void postOnMainThread(Runnable runnable) {
        new Handler(Looper.getMainLooper()).post(runnable);
    }

    @Override // com.flurry.sdk.C1350i, com.flurry.sdk.AbstractC1320h
    public Future<Void> runAfter(Runnable runnable, long j) {
        return super.runAfter(runnable, j);
    }

    @Override // com.flurry.sdk.C1350i, com.flurry.sdk.AbstractC1320h
    public Future<Void> runAsync(Runnable runnable) {
        return super.runAsync(runnable);
    }

    @Override // com.flurry.sdk.C1350i, com.flurry.sdk.AbstractC1320h
    public void runSync(Runnable runnable) {
        synchronized (this) {
            if (this.f2801b == Thread.currentThread()) {
                if (!(runnable instanceof AbstractC1320h.C1322a)) {
                    runnable.run();
                } else if (this.target != null) {
                    this.target.runSync(runnable);
                }
                return;
            }
            super.runSync(runnable);
        }
    }

    @Override // com.flurry.sdk.C1350i, com.flurry.sdk.AbstractC1320h
    public boolean wrapRunnable(Runnable runnable) {
        C1232f fVar;
        Thread thread;
        synchronized (this) {
            fVar = f2800a.get();
            f2800a.set(this);
            thread = this.f2801b;
            this.f2801b = Thread.currentThread();
        }
        try {
            wrapNextRunnable(runnable);
            synchronized (this) {
                this.f2801b = thread;
                f2800a.set(fVar);
            }
            return true;
        } catch (Throwable th) {
            synchronized (this) {
                this.f2801b = thread;
                f2800a.set(fVar);
                throw th;
            }
        }
    }
}
