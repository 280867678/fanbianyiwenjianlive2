package com.bumptech.glide.load.engine;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.core.p029h.C0414h;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.DecodeJob;
import com.bumptech.glide.load.engine.EngineResource;
import com.bumptech.glide.load.engine.p141c.GlideExecutor;
import com.bumptech.glide.request.ResourceCallback;
import com.bumptech.glide.util.C1995k;
import com.bumptech.glide.util.Executors;
import com.bumptech.glide.util.p150a.FactoryPools;
import com.bumptech.glide.util.p150a.StateVerifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.bumptech.glide.load.engine.l */
/* loaded from: classes.dex */
class EngineJob<R> implements DecodeJob.AbstractC1888a<R>, FactoryPools.AbstractC1987c {

    /* renamed from: e */
    private static final C1909c f11987e = new C1909c();

    /* renamed from: a */
    final C1911e f11988a;

    /* renamed from: b */
    DataSource f11989b;

    /* renamed from: c */
    GlideException f11990c;

    /* renamed from: d */
    EngineResource<?> f11991d;

    /* renamed from: f */
    private final StateVerifier f11992f;

    /* renamed from: g */
    private final EngineResource.AbstractC1912a f11993g;

    /* renamed from: h */
    private final C0414h.AbstractC0415a<EngineJob<?>> f11994h;

    /* renamed from: i */
    private final C1909c f11995i;

    /* renamed from: j */
    private final EngineJobListener f11996j;

    /* renamed from: k */
    private final GlideExecutor f11997k;

    /* renamed from: l */
    private final GlideExecutor f11998l;

    /* renamed from: m */
    private final GlideExecutor f11999m;

    /* renamed from: n */
    private final GlideExecutor f12000n;

    /* renamed from: o */
    private final AtomicInteger f12001o;

    /* renamed from: p */
    private Key f12002p;

    /* renamed from: q */
    private boolean f12003q;

    /* renamed from: r */
    private boolean f12004r;

    /* renamed from: s */
    private boolean f12005s;

    /* renamed from: t */
    private boolean f12006t;

    /* renamed from: u */
    private Resource<?> f12007u;

    /* renamed from: v */
    private boolean f12008v;

    /* renamed from: w */
    private boolean f12009w;

    /* renamed from: x */
    private DecodeJob<R> f12010x;

    /* renamed from: y */
    private volatile boolean f12011y;

    /* JADX INFO: Access modifiers changed from: package-private */
    public EngineJob(GlideExecutor aVar, GlideExecutor aVar2, GlideExecutor aVar3, GlideExecutor aVar4, EngineJobListener mVar, EngineResource.AbstractC1912a aVar5, C0414h.AbstractC0415a<EngineJob<?>> aVar6) {
        this(aVar, aVar2, aVar3, aVar4, mVar, aVar5, aVar6, f11987e);
    }

    @VisibleForTesting
    EngineJob(GlideExecutor aVar, GlideExecutor aVar2, GlideExecutor aVar3, GlideExecutor aVar4, EngineJobListener mVar, EngineResource.AbstractC1912a aVar5, C0414h.AbstractC0415a<EngineJob<?>> aVar6, C1909c cVar) {
        this.f11988a = new C1911e();
        this.f11992f = StateVerifier.m24226a();
        this.f12001o = new AtomicInteger();
        this.f11997k = aVar;
        this.f11998l = aVar2;
        this.f11999m = aVar3;
        this.f12000n = aVar4;
        this.f11996j = mVar;
        this.f11993g = aVar5;
        this.f11994h = aVar6;
        this.f11995i = cVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    /* renamed from: a */
    public synchronized EngineJob<R> m24854a(Key cVar, boolean z, boolean z2, boolean z3, boolean z4) {
        this.f12002p = cVar;
        this.f12003q = z;
        this.f12004r = z2;
        this.f12005s = z3;
        this.f12006t = z4;
        return this;
    }

    /* renamed from: b */
    public synchronized void m24847b(DecodeJob<R> hVar) {
        this.f12010x = hVar;
        (hVar.m24917a() ? this.f11997k : m24840h()).execute(hVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void m24849a(ResourceCallback hVar, Executor executor) {
        this.f11992f.mo24224b();
        this.f11988a.m24834a(hVar, executor);
        boolean z = true;
        if (this.f12008v) {
            m24855a(1);
            executor.execute(new RunnableC1908b(hVar));
        } else if (this.f12009w) {
            m24855a(1);
            executor.execute(new RunnableC1907a(hVar));
        } else {
            if (this.f12011y) {
                z = false;
            }
            C1995k.m24185a(z, "Cannot add callbacks to a cancelled EngineJob");
        }
    }

    @GuardedBy("this")
    /* renamed from: a */
    void m24850a(ResourceCallback hVar) {
        try {
            hVar.mo24287a(this.f11991d, this.f11989b);
        } catch (Throwable th) {
            throw new CallbackException(th);
        }
    }

    @GuardedBy("this")
    /* renamed from: b */
    void m24846b(ResourceCallback hVar) {
        try {
            hVar.mo24289a(this.f11990c);
        } catch (Throwable th) {
            throw new CallbackException(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public synchronized void m24844c(ResourceCallback hVar) {
        boolean z;
        this.f11992f.mo24224b();
        this.f11988a.m24835a(hVar);
        if (this.f11988a.m24836a()) {
            m24848b();
            if (!this.f12008v && !this.f12009w) {
                z = false;
                if (z && this.f12001o.get() == 0) {
                    m24838j();
                }
            }
            z = true;
            if (z) {
                m24838j();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m24856a() {
        return this.f12006t;
    }

    /* renamed from: h */
    private GlideExecutor m24840h() {
        if (this.f12004r) {
            return this.f11999m;
        }
        return this.f12005s ? this.f12000n : this.f11998l;
    }

    /* renamed from: b */
    void m24848b() {
        if (!m24839i()) {
            this.f12011y = true;
            this.f12010x.m24904b();
            this.f11996j.mo24828a(this, this.f12002p);
        }
    }

    /* renamed from: c */
    synchronized boolean m24845c() {
        return this.f12011y;
    }

    /* renamed from: i */
    private boolean m24839i() {
        return this.f12009w || this.f12008v || this.f12011y;
    }

    /* renamed from: e */
    void m24843e() {
        synchronized (this) {
            this.f11992f.mo24224b();
            if (this.f12011y) {
                this.f12007u.mo24566f();
                m24838j();
            } else if (this.f11988a.m24836a()) {
                throw new IllegalStateException("Received a resource without any callbacks to notify");
            } else if (!this.f12008v) {
                this.f11991d = this.f11995i.m24837a(this.f12007u, this.f12003q, this.f12002p, this.f11993g);
                this.f12008v = true;
                C1911e d = this.f11988a.m24829d();
                m24855a(d.m24833b() + 1);
                this.f11996j.mo24827a(this, this.f12002p, this.f11991d);
                Iterator<C1910d> it = d.iterator();
                while (it.hasNext()) {
                    C1910d next = it.next();
                    next.f12017b.execute(new RunnableC1908b(next.f12016a));
                }
                m24842f();
            } else {
                throw new IllegalStateException("Already have resource");
            }
        }
    }

    /* renamed from: a */
    synchronized void m24855a(int i) {
        C1995k.m24185a(m24839i(), "Not yet complete!");
        if (this.f12001o.getAndAdd(i) == 0 && this.f11991d != null) {
            this.f11991d.m24823g();
        }
    }

    /* renamed from: f */
    void m24842f() {
        EngineResource<?> pVar;
        synchronized (this) {
            this.f11992f.mo24224b();
            C1995k.m24185a(m24839i(), "Not yet complete!");
            int decrementAndGet = this.f12001o.decrementAndGet();
            C1995k.m24185a(decrementAndGet >= 0, "Can't decrement below 0");
            if (decrementAndGet == 0) {
                pVar = this.f11991d;
                m24838j();
            } else {
                pVar = null;
            }
        }
        if (pVar != null) {
            pVar.m24822h();
        }
    }

    /* renamed from: j */
    private synchronized void m24838j() {
        if (this.f12002p != null) {
            this.f11988a.m24831c();
            this.f12002p = null;
            this.f11991d = null;
            this.f12007u = null;
            this.f12009w = false;
            this.f12011y = false;
            this.f12008v = false;
            this.f12010x.m24905a(false);
            this.f12010x = null;
            this.f11990c = null;
            this.f11989b = null;
            this.f11994h.mo24235a(this);
        } else {
            throw new IllegalArgumentException();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bumptech.glide.load.engine.DecodeJob.AbstractC1888a
    /* renamed from: a */
    public void mo24851a(Resource<R> uVar, DataSource dataSource) {
        synchronized (this) {
            this.f12007u = uVar;
            this.f11989b = dataSource;
        }
        m24843e();
    }

    @Override // com.bumptech.glide.load.engine.DecodeJob.AbstractC1888a
    /* renamed from: a */
    public void mo24853a(GlideException glideException) {
        synchronized (this) {
            this.f11990c = glideException;
        }
        m24841g();
    }

    @Override // com.bumptech.glide.load.engine.DecodeJob.AbstractC1888a
    /* renamed from: a */
    public void mo24852a(DecodeJob<?> hVar) {
        m24840h().execute(hVar);
    }

    /* renamed from: g */
    void m24841g() {
        synchronized (this) {
            this.f11992f.mo24224b();
            if (this.f12011y) {
                m24838j();
            } else if (this.f11988a.m24836a()) {
                throw new IllegalStateException("Received an exception without any callbacks to notify");
            } else if (!this.f12009w) {
                this.f12009w = true;
                Key cVar = this.f12002p;
                C1911e d = this.f11988a.m24829d();
                m24855a(d.m24833b() + 1);
                this.f11996j.mo24827a(this, cVar, null);
                Iterator<C1910d> it = d.iterator();
                while (it.hasNext()) {
                    C1910d next = it.next();
                    next.f12017b.execute(new RunnableC1907a(next.f12016a));
                }
                m24842f();
            } else {
                throw new IllegalStateException("Already failed once");
            }
        }
    }

    @Override // com.bumptech.glide.util.p150a.FactoryPools.AbstractC1987c
    @NonNull
    /* renamed from: e_ */
    public StateVerifier mo24234e_() {
        return this.f11992f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: EngineJob.java */
    /* renamed from: com.bumptech.glide.load.engine.l$a */
    /* loaded from: classes.dex */
    public class RunnableC1907a implements Runnable {

        /* renamed from: b */
        private final ResourceCallback f12013b;

        RunnableC1907a(ResourceCallback hVar) {
            this.f12013b = hVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f12013b.mo24284h()) {
                synchronized (EngineJob.this) {
                    if (EngineJob.this.f11988a.m24832b(this.f12013b)) {
                        EngineJob.this.m24846b(this.f12013b);
                    }
                    EngineJob.this.m24842f();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: EngineJob.java */
    /* renamed from: com.bumptech.glide.load.engine.l$b */
    /* loaded from: classes.dex */
    public class RunnableC1908b implements Runnable {

        /* renamed from: b */
        private final ResourceCallback f12015b;

        RunnableC1908b(ResourceCallback hVar) {
            this.f12015b = hVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f12015b.mo24284h()) {
                synchronized (EngineJob.this) {
                    if (EngineJob.this.f11988a.m24832b(this.f12015b)) {
                        EngineJob.this.f11991d.m24823g();
                        EngineJob.this.m24850a(this.f12015b);
                        EngineJob.this.m24844c(this.f12015b);
                    }
                    EngineJob.this.m24842f();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EngineJob.java */
    /* renamed from: com.bumptech.glide.load.engine.l$e */
    /* loaded from: classes.dex */
    public static final class C1911e implements Iterable<C1910d> {

        /* renamed from: a */
        private final List<C1910d> f12018a;

        C1911e() {
            this(new ArrayList(2));
        }

        C1911e(List<C1910d> list) {
            this.f12018a = list;
        }

        /* renamed from: a */
        void m24834a(ResourceCallback hVar, Executor executor) {
            this.f12018a.add(new C1910d(hVar, executor));
        }

        /* renamed from: a */
        void m24835a(ResourceCallback hVar) {
            this.f12018a.remove(m24830c(hVar));
        }

        /* renamed from: b */
        boolean m24832b(ResourceCallback hVar) {
            return this.f12018a.contains(m24830c(hVar));
        }

        /* renamed from: a */
        boolean m24836a() {
            return this.f12018a.isEmpty();
        }

        /* renamed from: b */
        int m24833b() {
            return this.f12018a.size();
        }

        /* renamed from: c */
        void m24831c() {
            this.f12018a.clear();
        }

        /* renamed from: d */
        C1911e m24829d() {
            return new C1911e(new ArrayList(this.f12018a));
        }

        /* renamed from: c */
        private static C1910d m24830c(ResourceCallback hVar) {
            return new C1910d(hVar, Executors.m24209b());
        }

        @Override // java.lang.Iterable
        @NonNull
        public Iterator<C1910d> iterator() {
            return this.f12018a.iterator();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EngineJob.java */
    /* renamed from: com.bumptech.glide.load.engine.l$d */
    /* loaded from: classes.dex */
    public static final class C1910d {

        /* renamed from: a */
        final ResourceCallback f12016a;

        /* renamed from: b */
        final Executor f12017b;

        C1910d(ResourceCallback hVar, Executor executor) {
            this.f12016a = hVar;
            this.f12017b = executor;
        }

        public boolean equals(Object obj) {
            if (obj instanceof C1910d) {
                return this.f12016a.equals(((C1910d) obj).f12016a);
            }
            return false;
        }

        public int hashCode() {
            return this.f12016a.hashCode();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EngineJob.java */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.engine.l$c */
    /* loaded from: classes.dex */
    public static class C1909c {
        C1909c() {
        }

        /* renamed from: a */
        public <R> EngineResource<R> m24837a(Resource<R> uVar, boolean z, Key cVar, EngineResource.AbstractC1912a aVar) {
            return new EngineResource<>(uVar, z, true, cVar, aVar);
        }
    }
}
