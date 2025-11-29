package com.p353ms.banner;

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.Objects;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: com.ms.banner.f */
/* loaded from: classes.dex */
public class C6495f {

    /* renamed from: a */
    private final Handler.Callback f25518a = null;

    /* renamed from: b */
    private final HandlerC6497b f25519b = new HandlerC6497b();

    /* renamed from: c */
    private Lock f25520c;

    /* renamed from: d */
    final C6496a f25521d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.ms.banner.f$a */
    /* loaded from: classes.dex */
    public static class C6496a {

        /* renamed from: a */
        C6496a f25522a;

        /* renamed from: b */
        C6496a f25523b;

        /* renamed from: c */
        final Runnable f25524c;

        /* renamed from: d */
        final RunnableC6498c f25525d;

        /* renamed from: e */
        Lock f25526e;

        public C6496a(Lock lock, Runnable runnable) {
            this.f25524c = runnable;
            this.f25526e = lock;
            this.f25525d = new RunnableC6498c(new WeakReference(runnable), new WeakReference(this));
        }

        /* renamed from: a */
        public void m5286a(C6496a c6496a) {
            this.f25526e.lock();
            try {
                C6496a c6496a2 = this.f25522a;
                if (c6496a2 != null) {
                    c6496a2.f25523b = c6496a;
                }
                c6496a.f25522a = c6496a2;
                this.f25522a = c6496a;
                c6496a.f25523b = this;
            } finally {
                this.f25526e.unlock();
            }
        }

        /* renamed from: b */
        public RunnableC6498c m5285b() {
            this.f25526e.lock();
            try {
                C6496a c6496a = this.f25523b;
                if (c6496a != null) {
                    c6496a.f25522a = this.f25522a;
                }
                C6496a c6496a2 = this.f25522a;
                if (c6496a2 != null) {
                    c6496a2.f25523b = c6496a;
                }
                this.f25523b = null;
                this.f25522a = null;
                this.f25526e.unlock();
                return this.f25525d;
            } catch (Throwable th) {
                this.f25526e.unlock();
                throw th;
            }
        }

        /* renamed from: c */
        public RunnableC6498c m5284c(Runnable runnable) {
            this.f25526e.lock();
            try {
                for (C6496a c6496a = this.f25522a; c6496a != null; c6496a = c6496a.f25522a) {
                    if (c6496a.f25524c == runnable) {
                        return c6496a.m5285b();
                    }
                }
                this.f25526e.unlock();
                return null;
            } finally {
                this.f25526e.unlock();
            }
        }
    }

    /* renamed from: com.ms.banner.f$b */
    /* loaded from: classes.dex */
    private static class HandlerC6497b extends Handler {

        /* renamed from: a */
        private final WeakReference<Handler.Callback> f25527a = null;

        HandlerC6497b() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Handler.Callback callback;
            WeakReference<Handler.Callback> weakReference = this.f25527a;
            if (weakReference == null || (callback = weakReference.get()) == null) {
                return;
            }
            callback.handleMessage(message);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.ms.banner.f$c */
    /* loaded from: classes.dex */
    public static class RunnableC6498c implements Runnable {

        /* renamed from: a */
        private final WeakReference<Runnable> f25528a;

        /* renamed from: b */
        private final WeakReference<C6496a> f25529b;

        RunnableC6498c(WeakReference<Runnable> weakReference, WeakReference<C6496a> weakReference2) {
            this.f25528a = weakReference;
            this.f25529b = weakReference2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Runnable runnable = this.f25528a.get();
            C6496a c6496a = this.f25529b.get();
            if (c6496a != null) {
                c6496a.m5285b();
            }
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public C6495f() {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f25520c = reentrantLock;
        this.f25521d = new C6496a(reentrantLock, null);
    }

    /* renamed from: c */
    private RunnableC6498c m5287c(Runnable runnable) {
        Objects.requireNonNull(runnable, "Runnable can't be null");
        C6496a c6496a = new C6496a(this.f25520c, runnable);
        this.f25521d.m5286a(c6496a);
        return c6496a.f25525d;
    }

    /* renamed from: a */
    public final boolean m5289a(Runnable runnable, long j) {
        return this.f25519b.postDelayed(m5287c(runnable), j);
    }

    /* renamed from: b */
    public final void m5288b(Runnable runnable) {
        RunnableC6498c m5284c = this.f25521d.m5284c(runnable);
        if (m5284c != null) {
            this.f25519b.removeCallbacks(m5284c);
        }
    }
}
