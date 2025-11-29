package com.bumptech.glide.load.p274o;

import android.os.Process;
import com.bumptech.glide.load.AbstractC3537g;
import com.bumptech.glide.load.p274o.C3649p;
import com.bumptech.glide.p295t.C3956j;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* renamed from: com.bumptech.glide.load.o.a */
/* loaded from: classes.dex */
final class C3547a {

    /* renamed from: a */
    private final boolean f14095a;

    /* renamed from: b */
    private final Executor f14096b;

    /* renamed from: c */
    final Map<AbstractC3537g, C3552d> f14097c;

    /* renamed from: d */
    private final ReferenceQueue<C3649p<?>> f14098d;

    /* renamed from: e */
    private C3649p.AbstractC3650a f14099e;

    /* renamed from: f */
    private volatile boolean f14100f;

    /* renamed from: g */
    private volatile AbstractC3551c f14101g;

    /* renamed from: com.bumptech.glide.load.o.a$a */
    /* loaded from: classes.dex */
    class ThreadFactoryC3548a implements ThreadFactory {

        /* renamed from: com.bumptech.glide.load.o.a$a$a */
        /* loaded from: classes.dex */
        class RunnableC3549a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ Runnable f14102a;

            RunnableC3549a(Runnable runnable) {
                this.f14102a = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                Process.setThreadPriority(10);
                this.f14102a.run();
            }
        }

        ThreadFactoryC3548a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(new RunnableC3549a(runnable), "glide-active-resources");
        }
    }

    /* renamed from: com.bumptech.glide.load.o.a$b */
    /* loaded from: classes.dex */
    class RunnableC3550b implements Runnable {
        RunnableC3550b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3547a.this.m13921b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.o.a$c */
    /* loaded from: classes.dex */
    public interface AbstractC3551c {
        /* renamed from: a */
        void m13916a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.o.a$d */
    /* loaded from: classes.dex */
    public static final class C3552d extends WeakReference<C3649p<?>> {

        /* renamed from: a */
        final AbstractC3537g f14105a;

        /* renamed from: b */
        final boolean f14106b;

        /* renamed from: c */
        AbstractC3658v<?> f14107c;

        C3552d(AbstractC3537g abstractC3537g, C3649p<?> c3649p, ReferenceQueue<? super C3649p<?>> referenceQueue, boolean z) {
            super(c3649p, referenceQueue);
            this.f14105a = (AbstractC3537g) C3956j.m12961d(abstractC3537g);
            this.f14107c = (!c3649p.m13681d() || !z) ? null : (AbstractC3658v) C3956j.m12961d(c3649p.m13682b());
            this.f14106b = c3649p.m13681d();
        }

        /* renamed from: a */
        void m13915a() {
            this.f14107c = null;
            clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3547a(boolean z) {
        this(z, Executors.newSingleThreadExecutor(new ThreadFactoryC3548a()));
    }

    C3547a(boolean z, Executor executor) {
        this.f14097c = new HashMap();
        this.f14098d = new ReferenceQueue<>();
        this.f14095a = z;
        this.f14096b = executor;
        executor.execute(new RunnableC3550b());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void m13922a(AbstractC3537g abstractC3537g, C3649p<?> c3649p) {
        C3552d put = this.f14097c.put(abstractC3537g, new C3552d(abstractC3537g, c3649p, this.f14098d, this.f14095a));
        if (put != null) {
            put.m13915a();
        }
    }

    /* renamed from: b */
    void m13921b() {
        while (!this.f14100f) {
            try {
                m13920c((C3552d) this.f14098d.remove());
                AbstractC3551c abstractC3551c = this.f14101g;
                if (abstractC3551c != null) {
                    abstractC3551c.m13916a();
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    /* renamed from: c */
    void m13920c(C3552d c3552d) {
        AbstractC3658v<?> abstractC3658v;
        synchronized (this) {
            this.f14097c.remove(c3552d.f14105a);
            if (c3552d.f14106b && (abstractC3658v = c3552d.f14107c) != null) {
                this.f14099e.mo13679d(c3552d.f14105a, new C3649p<>(abstractC3658v, true, false, c3552d.f14105a, this.f14099e));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public synchronized void m13919d(AbstractC3537g abstractC3537g) {
        C3552d remove = this.f14097c.remove(abstractC3537g);
        if (remove != null) {
            remove.m13915a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public synchronized C3649p<?> m13918e(AbstractC3537g abstractC3537g) {
        C3552d c3552d = this.f14097c.get(abstractC3537g);
        if (c3552d == null) {
            return null;
        }
        C3649p<?> c3649p = c3552d.get();
        if (c3649p == null) {
            m13920c(c3552d);
        }
        return c3649p;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public void m13917f(C3649p.AbstractC3650a abstractC3650a) {
        synchronized (abstractC3650a) {
            synchronized (this) {
                this.f14099e = abstractC3650a;
            }
        }
    }
}
