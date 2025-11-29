package tencent.p305j2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p118d3.Executors;
import tencent.p150e3.FactoryPools;
import tencent.p150e3.StateVerifier;
import tencent.p212g2.DataSource;
import tencent.p212g2.Key;
import tencent.p305j2.DecodeJob;
import tencent.p305j2.EngineResource;
import tencent.p398m2.GlideExecutor;
import tencent.p427n0.Pools;
import tencent.p676v1.C5708a;
import tencent.p801z2.ResourceCallback;
import tencent.p801z2.SingleRequest;

/* renamed from: tencent.j2.m */
/* loaded from: classes.dex */
public class EngineJob<R> implements DecodeJob.AbstractC2539a<R>, FactoryPools.AbstractC1691d {

    /* renamed from: z */
    public static final C2559c f11282z = new C2559c();

    /* renamed from: c */
    public final EngineResource.AbstractC2562a f11285c;

    /* renamed from: d */
    public final Pools<EngineJob<?>> f11286d;

    /* renamed from: e */
    public final C2559c f11287e;

    /* renamed from: f */
    public final EngineJobListener f11288f;

    /* renamed from: g */
    public final GlideExecutor f11289g;

    /* renamed from: h */
    public final GlideExecutor f11290h;

    /* renamed from: i */
    public final GlideExecutor f11291i;

    /* renamed from: j */
    public final GlideExecutor f11292j;

    /* renamed from: l */
    public Key f11294l;

    /* renamed from: m */
    public boolean f11295m;

    /* renamed from: n */
    public boolean f11296n;

    /* renamed from: o */
    public boolean f11297o;

    /* renamed from: p */
    public boolean f11298p;

    /* renamed from: q */
    public Resource<?> f11299q;

    /* renamed from: r */
    public DataSource f11300r;

    /* renamed from: s */
    public boolean f11301s;

    /* renamed from: t */
    public GlideException f11302t;

    /* renamed from: u */
    public boolean f11303u;

    /* renamed from: v */
    public EngineResource<?> f11304v;

    /* renamed from: w */
    public DecodeJob<R> f11305w;

    /* renamed from: x */
    public volatile boolean f11306x;

    /* renamed from: y */
    public boolean f11307y;

    /* renamed from: a */
    public final C2561e f11283a = new C2561e();

    /* renamed from: b */
    public final StateVerifier f11284b = new StateVerifier.C1696b();

    /* renamed from: k */
    public final AtomicInteger f11293k = new AtomicInteger();

    /* compiled from: EngineJob.java */
    /* renamed from: tencent.j2.m$a */
    /* loaded from: classes.dex */
    public class RunnableC2557a implements Runnable {

        /* renamed from: a */
        public final ResourceCallback f11308a;

        public RunnableC2557a(ResourceCallback gVar) {
            this.f11308a = gVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            SingleRequest hVar = (SingleRequest) this.f11308a;
            hVar.f26886b.mo8950a();
            synchronized (hVar.f26887c) {
                synchronized (EngineJob.this) {
                    if (EngineJob.this.f11283a.f11312a.contains(new C2560d(this.f11308a, Executors.f7200b))) {
                        EngineJob mVar = EngineJob.this;
                        ResourceCallback gVar = this.f11308a;
                        Objects.requireNonNull(mVar);
                        ((SingleRequest) gVar).m398n(mVar.f11302t, 5);
                    }
                    EngineJob.this.m7912c();
                }
            }
        }
    }

    /* compiled from: EngineJob.java */
    /* renamed from: tencent.j2.m$b */
    /* loaded from: classes.dex */
    public class RunnableC2558b implements Runnable {

        /* renamed from: a */
        public final ResourceCallback f11309a;

        public RunnableC2558b(ResourceCallback gVar) {
            this.f11309a = gVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            SingleRequest hVar = (SingleRequest) this.f11309a;
            hVar.f26886b.mo8950a();
            synchronized (hVar.f26887c) {
                synchronized (EngineJob.this) {
                    if (EngineJob.this.f11283a.f11312a.contains(new C2560d(this.f11309a, Executors.f7200b))) {
                        EngineJob.this.f11304v.m7906a();
                        EngineJob mVar = EngineJob.this;
                        ResourceCallback gVar = this.f11309a;
                        Objects.requireNonNull(mVar);
                        ((SingleRequest) gVar).m397o(mVar.f11304v, mVar.f11300r, mVar.f11307y);
                        EngineJob.this.m7908h(this.f11309a);
                    }
                    EngineJob.this.m7912c();
                }
            }
        }
    }

    /* compiled from: EngineJob.java */
    /* renamed from: tencent.j2.m$c */
    /* loaded from: classes.dex */
    public static class C2559c {
    }

    /* compiled from: EngineJob.java */
    /* renamed from: tencent.j2.m$d */
    /* loaded from: classes.dex */
    public static final class C2560d {

        /* renamed from: a */
        public final ResourceCallback f11310a;

        /* renamed from: b */
        public final Executor f11311b;

        public C2560d(ResourceCallback gVar, Executor executor) {
            this.f11310a = gVar;
            this.f11311b = executor;
        }

        public boolean equals(Object obj) {
            if (obj instanceof C2560d) {
                return this.f11310a.equals(((C2560d) obj).f11310a);
            }
            return false;
        }

        public int hashCode() {
            return this.f11310a.hashCode();
        }
    }

    /* compiled from: EngineJob.java */
    /* renamed from: tencent.j2.m$e */
    /* loaded from: classes.dex */
    public static final class C2561e implements Iterable<C2560d> {

        /* renamed from: a */
        public final List<C2560d> f11312a = new ArrayList(2);

        public boolean isEmpty() {
            return this.f11312a.isEmpty();
        }

        @Override // java.lang.Iterable
        public Iterator<C2560d> iterator() {
            return this.f11312a.iterator();
        }
    }

    public EngineJob(GlideExecutor aVar, GlideExecutor aVar2, GlideExecutor aVar3, GlideExecutor aVar4, EngineJobListener nVar, EngineResource.AbstractC2562a aVar5, Pools<EngineJob<?>> cVar) {
        C2559c cVar2 = f11282z;
        this.f11289g = aVar;
        this.f11290h = aVar2;
        this.f11291i = aVar3;
        this.f11292j = aVar4;
        this.f11288f = nVar;
        this.f11285c = aVar5;
        this.f11286d = cVar;
        this.f11287e = cVar2;
    }

    /* renamed from: a */
    public synchronized void m7914a(ResourceCallback gVar, Executor executor) {
        this.f11284b.mo8950a();
        this.f11283a.f11312a.add(new C2560d(gVar, executor));
        boolean z = true;
        if (this.f11301s) {
            m7911d(1);
            executor.execute(new RunnableC2558b(gVar));
        } else if (this.f11303u) {
            m7911d(1);
            executor.execute(new RunnableC2557a(gVar));
        } else {
            if (this.f11306x) {
                z = false;
            }
            C5708a.m2927G(z, "Cannot add callbacks to a cancelled EngineJob");
        }
    }

    /* renamed from: b */
    public void m7913b() {
        if (!m7910e()) {
            this.f11306x = true;
            DecodeJob<R> iVar = this.f11305w;
            iVar.f11204O = true;
            DataFetcherGenerator gVar = iVar.f11202C;
            if (gVar != null) {
                gVar.cancel();
            }
            EngineJobListener nVar = this.f11288f;
            Key mVar = this.f11294l;
            Engine lVar = (Engine) nVar;
            synchronized (lVar) {
                Jobs tVar = lVar.f11260a;
                Objects.requireNonNull(tVar);
                Map<Key, EngineJob<?>> a = tVar.m7894a(this.f11298p);
                if (equals(a.get(mVar))) {
                    a.remove(mVar);
                }
            }
        }
    }

    /* renamed from: c */
    public void m7912c() {
        EngineResource<?> qVar;
        synchronized (this) {
            this.f11284b.mo8950a();
            C5708a.m2927G(m7910e(), "Not yet complete!");
            int decrementAndGet = this.f11293k.decrementAndGet();
            C5708a.m2927G(decrementAndGet >= 0, "Can't decrement below 0");
            if (decrementAndGet == 0) {
                qVar = this.f11304v;
                m7909f();
            } else {
                qVar = null;
            }
        }
        if (qVar != null) {
            qVar.m7905d();
        }
    }

    /* renamed from: d */
    public synchronized void m7911d(int i) {
        EngineResource<?> qVar;
        C5708a.m2927G(m7910e(), "Not yet complete!");
        if (this.f11293k.getAndAdd(i) == 0 && (qVar = this.f11304v) != null) {
            qVar.m7906a();
        }
    }

    /* renamed from: e */
    public final boolean m7910e() {
        return this.f11303u || this.f11301s || this.f11306x;
    }

    /* renamed from: f */
    public final synchronized void m7909f() {
        boolean a;
        if (this.f11294l != null) {
            this.f11283a.f11312a.clear();
            this.f11294l = null;
            this.f11304v = null;
            this.f11299q = null;
            this.f11303u = false;
            this.f11306x = false;
            this.f11301s = false;
            this.f11307y = false;
            DecodeJob<R> iVar = this.f11305w;
            DecodeJob.C2543e eVar = iVar.f11212g;
            synchronized (eVar) {
                eVar.f11236a = true;
                a = eVar.m7928a(false);
            }
            if (a) {
                iVar.m7932o();
            }
            this.f11305w = null;
            this.f11302t = null;
            this.f11300r = null;
            this.f11286d.mo6911a(this);
        } else {
            throw new IllegalArgumentException();
        }
    }

    @Override // tencent.p150e3.FactoryPools.AbstractC1691d
    /* renamed from: g */
    public StateVerifier mo7248g() {
        return this.f11284b;
    }

    /* renamed from: h */
    public synchronized void m7908h(ResourceCallback gVar) {
        boolean z;
        this.f11284b.mo8950a();
        this.f11283a.f11312a.remove(new C2560d(gVar, Executors.f7200b));
        if (this.f11283a.isEmpty()) {
            m7913b();
            if (!this.f11301s && !this.f11303u) {
                z = false;
                if (z && this.f11293k.get() == 0) {
                    m7909f();
                }
            }
            z = true;
            if (z) {
                m7909f();
            }
        }
    }

    /* renamed from: i */
    public void m7907i(DecodeJob<?> iVar) {
        GlideExecutor aVar;
        if (this.f11296n) {
            aVar = this.f11291i;
        } else {
            aVar = this.f11297o ? this.f11292j : this.f11290h;
        }
        aVar.f13641a.execute(iVar);
    }
}
