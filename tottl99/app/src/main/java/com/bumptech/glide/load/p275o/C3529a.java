package com.bumptech.glide.load.p275o;

import android.os.Process;
import com.bumptech.glide.load.AbstractC3519g;
import com.bumptech.glide.load.p275o.C3631p;
import com.bumptech.glide.p296t.C3938j;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* renamed from: com.bumptech.glide.load.o.a */
/* loaded from: classes.dex */
final class C3529a {

    /* renamed from: a */
    private final boolean f14089a;

    /* renamed from: b */
    private final Executor f14090b;

    /* renamed from: c */
    final Map<AbstractC3519g, C3534d> f14091c;

    /* renamed from: d */
    private final ReferenceQueue<C3631p<?>> f14092d;

    /* renamed from: e */
    private C3631p.AbstractC3632a f14093e;

    /* renamed from: f */
    private volatile boolean f14094f;

    /* renamed from: g */
    private volatile AbstractC3533c f14095g;

    /* renamed from: com.bumptech.glide.load.o.a$a */
    /* loaded from: classes.dex */
    class ThreadFactoryC3530a implements ThreadFactory {

        /* renamed from: com.bumptech.glide.load.o.a$a$a */
        /* loaded from: classes.dex */
        class RunnableC3531a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ Runnable f14096a;

            RunnableC3531a(Runnable runnable) {
                this.f14096a = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                Process.setThreadPriority(10);
                this.f14096a.run();
            }
        }

        ThreadFactoryC3530a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(new RunnableC3531a(runnable), "glide-active-resources");
        }
    }

    /* renamed from: com.bumptech.glide.load.o.a$b */
    /* loaded from: classes.dex */
    class RunnableC3532b implements Runnable {
        RunnableC3532b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3529a.this.mo13007b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.o.a$c */
    /* loaded from: classes.dex */
    public interface AbstractC3533c {
        /* renamed from: a */
        void mo13015a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.o.a$d */
    /* loaded from: classes.dex */
    public static final class C3534d extends WeakReference<C3631p<?>> {

        /* renamed from: a */
        final AbstractC3519g f14099a;

        /* renamed from: b */
        final boolean f14100b;

        /* renamed from: c */
        AbstractC3640v<?> f14101c;

        C3534d(AbstractC3519g abstractC3519g, C3631p<?> c3631p, ReferenceQueue<? super C3631p<?>> referenceQueue, boolean z) {
            super(c3631p, referenceQueue);
            this.f14099a = (AbstractC3519g) C3938j.m17439d(abstractC3519g);
            this.f14101c = (!c3631p.mo13225d() || !z) ? null : (AbstractC3640v) C3938j.m17439d(c3631p.mo13224b());
            this.f14100b = c3631p.mo13225d();
        }

        /* renamed from: a */
        void mo13016a() {
            this.f14101c = null;
            clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3529a(boolean z) {
        this(z, Executors.newSingleThreadExecutor(new ThreadFactoryC3530a()));
    }

    C3529a(boolean z, Executor executor) {
        this.f14091c = new HashMap();
        this.f14092d = new ReferenceQueue<>();
        this.f14089a = z;
        this.f14090b = executor;
        executor.execute(new RunnableC3532b());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void mo13006a(AbstractC3519g abstractC3519g, C3631p<?> c3631p) {
        C3534d put = this.f14091c.put(abstractC3519g, new C3534d(abstractC3519g, c3631p, this.f14092d, this.f14089a));
        if (put != null) {
            put.mo13016a();
        }
    }

    /* renamed from: b */
    void mo13007b() {
        while (!this.f14094f) {
            try {
                mo13008c((C3534d) this.f14092d.remove());
                AbstractC3533c abstractC3533c = this.f14095g;
                if (abstractC3533c != null) {
                    abstractC3533c.mo13015a();
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    /* renamed from: c */
    void mo13008c(C3534d c3534d) {
        AbstractC3640v<?> abstractC3640v;
        synchronized (this) {
            this.f14091c.remove(c3534d.f14099a);
            if (c3534d.f14100b && (abstractC3640v = c3534d.f14101c) != null) {
                this.f14093e.mo13187d(c3534d.f14099a, new C3631p<>(abstractC3640v, true, false, c3534d.f14099a, this.f14093e));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public synchronized void mo13009d(AbstractC3519g abstractC3519g) {
        C3534d remove = this.f14091c.remove(abstractC3519g);
        if (remove != null) {
            remove.mo13016a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public synchronized C3631p<?> mo13010e(AbstractC3519g abstractC3519g) {
        C3534d c3534d = this.f14091c.get(abstractC3519g);
        if (c3534d == null) {
            return null;
        }
        C3631p<?> c3631p = c3534d.get();
        if (c3631p == null) {
            mo13008c(c3534d);
        }
        return c3631p;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public void mo13011f(C3631p.AbstractC3632a abstractC3632a) {
        synchronized (abstractC3632a) {
            synchronized (this) {
                this.f14093e = abstractC3632a;
            }
        }
    }
}
