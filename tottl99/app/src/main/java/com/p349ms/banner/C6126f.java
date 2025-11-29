package com.p349ms.banner;

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.Objects;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: com.ms.banner.f */
/* loaded from: classes.dex */
public class C6126f {

    /* renamed from: a */
    private final Handler.Callback f22608a = null;

    /* renamed from: b */
    private final HandlerC6128b f22609b = new HandlerC6128b();

    /* renamed from: c */
    private Lock f22610c;

    /* renamed from: d */
    final C6127a f22611d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.ms.banner.f$a */
    /* loaded from: classes.dex */
    public static class C6127a {

        /* renamed from: a */
        C6127a f22612a;

        /* renamed from: b */
        C6127a f22613b;

        /* renamed from: c */
        final Runnable f22614c;

        /* renamed from: d */
        final RunnableC6129c f22615d;

        /* renamed from: e */
        Lock f22616e;

        public C6127a(Lock lock, Runnable runnable) {
            this.f22614c = runnable;
            this.f22616e = lock;
            this.f22615d = new RunnableC6129c(new WeakReference(runnable), new WeakReference(this));
        }

        /* renamed from: a */
        public void mo22322a(C6127a c6127a) {
            this.f22616e.lock();
            try {
                C6127a c6127a2 = this.f22612a;
                if (c6127a2 != null) {
                    c6127a2.f22613b = c6127a;
                }
                c6127a.f22612a = c6127a2;
                this.f22612a = c6127a;
                c6127a.f22613b = this;
            } finally {
                this.f22616e.unlock();
            }
        }

        /* renamed from: b */
        public RunnableC6129c mo22323b() {
            this.f22616e.lock();
            try {
                C6127a c6127a = this.f22613b;
                if (c6127a != null) {
                    c6127a.f22612a = this.f22612a;
                }
                C6127a c6127a2 = this.f22612a;
                if (c6127a2 != null) {
                    c6127a2.f22613b = c6127a;
                }
                this.f22613b = null;
                this.f22612a = null;
                this.f22616e.unlock();
                return this.f22615d;
            } catch (Throwable th) {
                this.f22616e.unlock();
                throw th;
            }
        }

        /* renamed from: c */
        public RunnableC6129c mo22324c(Runnable runnable) {
            this.f22616e.lock();
            try {
                for (C6127a c6127a = this.f22612a; c6127a != null; c6127a = c6127a.f22612a) {
                    if (c6127a.f22614c == runnable) {
                        return c6127a.mo22323b();
                    }
                }
                this.f22616e.unlock();
                return null;
            } finally {
                this.f22616e.unlock();
            }
        }
    }

    /* renamed from: com.ms.banner.f$b */
    /* loaded from: classes.dex */
    private static class HandlerC6128b extends Handler {

        /* renamed from: a */
        private final WeakReference<Handler.Callback> f22617a = null;

        HandlerC6128b() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Handler.Callback callback;
            WeakReference<Handler.Callback> weakReference = this.f22617a;
            if (weakReference == null || (callback = weakReference.get()) == null) {
                return;
            }
            callback.handleMessage(message);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.ms.banner.f$c */
    /* loaded from: classes.dex */
    public static class RunnableC6129c implements Runnable {

        /* renamed from: a */
        private final WeakReference<Runnable> f22618a;

        /* renamed from: b */
        private final WeakReference<C6127a> f22619b;

        RunnableC6129c(WeakReference<Runnable> weakReference, WeakReference<C6127a> weakReference2) {
            this.f22618a = weakReference;
            this.f22619b = weakReference2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Runnable runnable = this.f22618a.get();
            C6127a c6127a = this.f22619b.get();
            if (c6127a != null) {
                c6127a.mo22323b();
            }
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public C6126f() {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f22610c = reentrantLock;
        this.f22611d = new C6127a(reentrantLock, null);
    }

    /* renamed from: c */
    private RunnableC6129c m26787c(Runnable runnable) {
        Objects.requireNonNull(runnable, "Runnable can't be null");
        C6127a c6127a = new C6127a(this.f22610c, runnable);
        this.f22611d.mo22322a(c6127a);
        return c6127a.f22615d;
    }

    /* renamed from: a */
    public final boolean mo22320a(Runnable runnable, long j) {
        return this.f22609b.postDelayed(m26787c(runnable), j);
    }

    /* renamed from: b */
    public final void mo22321b(Runnable runnable) {
        RunnableC6129c mo22324c = this.f22611d.mo22324c(runnable);
        if (mo22324c != null) {
            this.f22609b.removeCallbacks(mo22324c);
        }
    }
}
