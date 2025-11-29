package com.p348ms.banner;

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.Objects;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: com.ms.banner.f */
/* loaded from: classes.dex */
public class C6153f {

    /* renamed from: a */
    private final Handler.Callback f24760a = null;

    /* renamed from: b */
    private final HandlerC6155b f24761b = new HandlerC6155b();

    /* renamed from: c */
    private Lock f24762c;

    /* renamed from: d */
    final C6154a f24763d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.ms.banner.f$a */
    /* loaded from: classes.dex */
    public static class C6154a {

        /* renamed from: a */
        C6154a f24764a;

        /* renamed from: b */
        C6154a f24765b;

        /* renamed from: c */
        final Runnable f24766c;

        /* renamed from: d */
        final RunnableC6156c f24767d;

        /* renamed from: e */
        Lock f24768e;

        public C6154a(Lock lock, Runnable runnable) {
            this.f24766c = runnable;
            this.f24768e = lock;
            this.f24767d = new RunnableC6156c(new WeakReference(runnable), new WeakReference(this));
        }

        /* renamed from: a */
        public void m5159a(C6154a c6154a) {
            this.f24768e.lock();
            try {
                C6154a c6154a2 = this.f24764a;
                if (c6154a2 != null) {
                    c6154a2.f24765b = c6154a;
                }
                c6154a.f24764a = c6154a2;
                this.f24764a = c6154a;
                c6154a.f24765b = this;
            } finally {
                this.f24768e.unlock();
            }
        }

        /* renamed from: b */
        public RunnableC6156c m5158b() {
            this.f24768e.lock();
            try {
                C6154a c6154a = this.f24765b;
                if (c6154a != null) {
                    c6154a.f24764a = this.f24764a;
                }
                C6154a c6154a2 = this.f24764a;
                if (c6154a2 != null) {
                    c6154a2.f24765b = c6154a;
                }
                this.f24765b = null;
                this.f24764a = null;
                this.f24768e.unlock();
                return this.f24767d;
            } catch (Throwable th) {
                this.f24768e.unlock();
                throw th;
            }
        }

        /* renamed from: c */
        public RunnableC6156c m5157c(Runnable runnable) {
            this.f24768e.lock();
            try {
                for (C6154a c6154a = this.f24764a; c6154a != null; c6154a = c6154a.f24764a) {
                    if (c6154a.f24766c == runnable) {
                        return c6154a.m5158b();
                    }
                }
                this.f24768e.unlock();
                return null;
            } finally {
                this.f24768e.unlock();
            }
        }
    }

    /* renamed from: com.ms.banner.f$b */
    /* loaded from: classes.dex */
    private static class HandlerC6155b extends Handler {

        /* renamed from: a */
        private final WeakReference<Handler.Callback> f24769a = null;

        HandlerC6155b() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Handler.Callback callback;
            WeakReference<Handler.Callback> weakReference = this.f24769a;
            if (weakReference == null || (callback = weakReference.get()) == null) {
                return;
            }
            callback.handleMessage(message);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.ms.banner.f$c */
    /* loaded from: classes.dex */
    public static class RunnableC6156c implements Runnable {

        /* renamed from: a */
        private final WeakReference<Runnable> f24770a;

        /* renamed from: b */
        private final WeakReference<C6154a> f24771b;

        RunnableC6156c(WeakReference<Runnable> weakReference, WeakReference<C6154a> weakReference2) {
            this.f24770a = weakReference;
            this.f24771b = weakReference2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Runnable runnable = this.f24770a.get();
            C6154a c6154a = this.f24771b.get();
            if (c6154a != null) {
                c6154a.m5158b();
            }
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public C6153f() {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f24762c = reentrantLock;
        this.f24763d = new C6154a(reentrantLock, null);
    }

    /* renamed from: c */
    private RunnableC6156c m5160c(Runnable runnable) {
        Objects.requireNonNull(runnable, "Runnable can't be null");
        C6154a c6154a = new C6154a(this.f24762c, runnable);
        this.f24763d.m5159a(c6154a);
        return c6154a.f24767d;
    }

    /* renamed from: a */
    public final boolean m5162a(Runnable runnable, long j) {
        return this.f24761b.postDelayed(m5160c(runnable), j);
    }

    /* renamed from: b */
    public final void m5161b(Runnable runnable) {
        RunnableC6156c m5157c = this.f24763d.m5157c(runnable);
        if (m5157c != null) {
            this.f24761b.removeCallbacks(m5157c);
        }
    }
}
