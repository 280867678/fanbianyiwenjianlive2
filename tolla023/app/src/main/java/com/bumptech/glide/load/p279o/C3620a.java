package com.bumptech.glide.load.p279o;

import android.os.Process;
import com.bumptech.glide.load.AbstractC3610g;
import com.bumptech.glide.load.p279o.C3722p;
import com.bumptech.glide.p300t.C4029j;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* renamed from: com.bumptech.glide.load.o.a */
/* loaded from: classes.dex */
final class C3620a {

    /* renamed from: a */
    private final boolean f14268a;

    /* renamed from: b */
    private final Executor f14269b;

    /* renamed from: c */
    final Map<AbstractC3610g, C3625d> f14270c;

    /* renamed from: d */
    private final ReferenceQueue<C3722p<?>> f14271d;

    /* renamed from: e */
    private C3722p.AbstractC3723a f14272e;

    /* renamed from: f */
    private volatile boolean f14273f;

    /* renamed from: g */
    private volatile AbstractC3624c f14274g;

    /* renamed from: com.bumptech.glide.load.o.a$a */
    /* loaded from: classes.dex */
    class ThreadFactoryC3621a implements ThreadFactory {

        /* renamed from: com.bumptech.glide.load.o.a$a$a */
        /* loaded from: classes.dex */
        class RunnableC3622a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ Runnable f14275a;

            RunnableC3622a(Runnable runnable) {
                this.f14275a = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                Process.setThreadPriority(10);
                this.f14275a.run();
            }
        }

        ThreadFactoryC3621a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(new RunnableC3622a(runnable), "glide-active-resources");
        }
    }

    /* renamed from: com.bumptech.glide.load.o.a$b */
    /* loaded from: classes.dex */
    class RunnableC3623b implements Runnable {
        RunnableC3623b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3620a.this.m14832b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.o.a$c */
    /* loaded from: classes.dex */
    public interface AbstractC3624c {
        /* renamed from: a */
        void m14827a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.o.a$d */
    /* loaded from: classes.dex */
    public static final class C3625d extends WeakReference<C3722p<?>> {

        /* renamed from: a */
        final AbstractC3610g f14278a;

        /* renamed from: b */
        final boolean f14279b;

        /* renamed from: c */
        AbstractC3731v<?> f14280c;

        C3625d(AbstractC3610g abstractC3610g, C3722p<?> c3722p, ReferenceQueue<? super C3722p<?>> referenceQueue, boolean z) {
            super(c3722p, referenceQueue);
            this.f14278a = (AbstractC3610g) C4029j.m13872d(abstractC3610g);
            this.f14280c = (!c3722p.m14592d() || !z) ? null : (AbstractC3731v) C4029j.m13872d(c3722p.m14593b());
            this.f14279b = c3722p.m14592d();
        }

        /* renamed from: a */
        void m14826a() {
            this.f14280c = null;
            clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3620a(boolean z) {
        this(z, Executors.newSingleThreadExecutor(new ThreadFactoryC3621a()));
    }

    C3620a(boolean z, Executor executor) {
        this.f14270c = new HashMap();
        this.f14271d = new ReferenceQueue<>();
        this.f14268a = z;
        this.f14269b = executor;
        executor.execute(new RunnableC3623b());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void m14833a(AbstractC3610g abstractC3610g, C3722p<?> c3722p) {
        C3625d put = this.f14270c.put(abstractC3610g, new C3625d(abstractC3610g, c3722p, this.f14271d, this.f14268a));
        if (put != null) {
            put.m14826a();
        }
    }

    /* renamed from: b */
    void m14832b() {
        while (!this.f14273f) {
            try {
                m14831c((C3625d) this.f14271d.remove());
                AbstractC3624c abstractC3624c = this.f14274g;
                if (abstractC3624c != null) {
                    abstractC3624c.m14827a();
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    /* renamed from: c */
    void m14831c(C3625d c3625d) {
        AbstractC3731v<?> abstractC3731v;
        synchronized (this) {
            this.f14270c.remove(c3625d.f14278a);
            if (c3625d.f14279b && (abstractC3731v = c3625d.f14280c) != null) {
                this.f14272e.mo14590d(c3625d.f14278a, new C3722p<>(abstractC3731v, true, false, c3625d.f14278a, this.f14272e));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public synchronized void m14830d(AbstractC3610g abstractC3610g) {
        C3625d remove = this.f14270c.remove(abstractC3610g);
        if (remove != null) {
            remove.m14826a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public synchronized C3722p<?> m14829e(AbstractC3610g abstractC3610g) {
        C3625d c3625d = this.f14270c.get(abstractC3610g);
        if (c3625d == null) {
            return null;
        }
        C3722p<?> c3722p = c3625d.get();
        if (c3722p == null) {
            m14831c(c3625d);
        }
        return c3722p;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public void m14828f(C3722p.AbstractC3723a abstractC3723a) {
        synchronized (abstractC3723a) {
            synchronized (this) {
                this.f14272e = abstractC3723a;
            }
        }
    }
}
