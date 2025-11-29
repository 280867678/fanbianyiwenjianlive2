package com.bumptech.glide.load.engine;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.core.p032h.C0534h;
import com.bumptech.glide.load.AbstractC2119c;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.DecodeJob;
import com.bumptech.glide.load.engine.EngineResource;
import com.bumptech.glide.load.engine.p148c.GlideExecutor;
import com.bumptech.glide.request.ResourceCallback;
import com.bumptech.glide.util.C2280k;
import com.bumptech.glide.util.Executors;
import com.bumptech.glide.util.p157a.FactoryPools;
import com.bumptech.glide.util.p157a.StateVerifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.bumptech.glide.load.engine.l */
/* loaded from: classes.dex */
class EngineJob<R> implements DecodeJob.AbstractC2173a<R>, FactoryPools.AbstractC2272c {

    /* renamed from: e */
    private static final C2194c f13731e = new C2194c();

    /* renamed from: a */
    final C2196e f13732a;

    /* renamed from: b */
    DataSource f13733b;

    /* renamed from: c */
    GlideException f13734c;

    /* renamed from: d */
    EngineResource<?> f13735d;

    /* renamed from: f */
    private final StateVerifier f13736f;

    /* renamed from: g */
    private final EngineResource.AbstractC2197a f13737g;

    /* renamed from: h */
    private final C0534h.AbstractC0535a<EngineJob<?>> f13738h;

    /* renamed from: i */
    private final C2194c f13739i;

    /* renamed from: j */
    private final EngineJobListener f13740j;

    /* renamed from: k */
    private final GlideExecutor f13741k;

    /* renamed from: l */
    private final GlideExecutor f13742l;

    /* renamed from: m */
    private final GlideExecutor f13743m;

    /* renamed from: n */
    private final GlideExecutor f13744n;

    /* renamed from: o */
    private final AtomicInteger f13745o;

    /* renamed from: p */
    private AbstractC2119c f13746p;

    /* renamed from: q */
    private boolean f13747q;

    /* renamed from: r */
    private boolean f13748r;

    /* renamed from: s */
    private boolean f13749s;

    /* renamed from: t */
    private boolean f13750t;

    /* renamed from: u */
    private Resource<?> f13751u;

    /* renamed from: v */
    private boolean f13752v;

    /* renamed from: w */
    private boolean f13753w;

    /* renamed from: x */
    private DecodeJob<R> f13754x;

    /* renamed from: y */
    private volatile boolean f13755y;

    /* JADX INFO: Access modifiers changed from: package-private */
    public EngineJob(GlideExecutor aVar, GlideExecutor aVar2, GlideExecutor aVar3, GlideExecutor aVar4, EngineJobListener mVar, EngineResource.AbstractC2197a aVar5, C0534h.AbstractC0535a<EngineJob<?>> aVar6) {
        this(aVar, aVar2, aVar3, aVar4, mVar, aVar5, aVar6, f13731e);
    }

    @VisibleForTesting
    EngineJob(GlideExecutor aVar, GlideExecutor aVar2, GlideExecutor aVar3, GlideExecutor aVar4, EngineJobListener mVar, EngineResource.AbstractC2197a aVar5, C0534h.AbstractC0535a<EngineJob<?>> aVar6, C2194c cVar) {
        this.f13732a = new C2196e();
        this.f13736f = StateVerifier.m27359a();
        this.f13745o = new AtomicInteger();
        this.f13741k = aVar;
        this.f13742l = aVar2;
        this.f13743m = aVar3;
        this.f13744n = aVar4;
        this.f13740j = mVar;
        this.f13737g = aVar5;
        this.f13738h = aVar6;
        this.f13739i = cVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    /* renamed from: a */
    public synchronized EngineJob<R> m27987a(AbstractC2119c cVar, boolean z, boolean z2, boolean z3, boolean z4) {
        this.f13746p = cVar;
        this.f13747q = z;
        this.f13748r = z2;
        this.f13749s = z3;
        this.f13750t = z4;
        return this;
    }

    /* renamed from: b */
    public synchronized void m27980b(DecodeJob<R> hVar) {
        this.f13754x = hVar;
        (hVar.m28050a() ? this.f13741k : m27973h()).execute(hVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void m27982a(ResourceCallback hVar, Executor executor) {
        this.f13736f.mo27357b();
        this.f13732a.m27967a(hVar, executor);
        boolean z = true;
        if (this.f13752v) {
            m27988a(1);
            executor.execute(new RunnableC2193b(hVar));
        } else if (this.f13753w) {
            m27988a(1);
            executor.execute(new RunnableC2192a(hVar));
        } else {
            if (this.f13755y) {
                z = false;
            }
            C2280k.m27318a(z, "Cannot add callbacks to a cancelled EngineJob");
        }
    }

    @GuardedBy("this")
    /* renamed from: a */
    void m27983a(ResourceCallback hVar) {
        try {
            hVar.mo27420a(this.f13735d, this.f13733b);
        } catch (Throwable th) {
            throw new CallbackException(th);
        }
    }

    @GuardedBy("this")
    /* renamed from: b */
    void m27979b(ResourceCallback hVar) {
        try {
            hVar.mo27422a(this.f13734c);
        } catch (Throwable th) {
            throw new CallbackException(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public synchronized void m27977c(ResourceCallback hVar) {
        boolean z;
        this.f13736f.mo27357b();
        this.f13732a.m27968a(hVar);
        if (this.f13732a.m27969a()) {
            m27981b();
            if (!this.f13752v && !this.f13753w) {
                z = false;
                if (z && this.f13745o.get() == 0) {
                    m27971j();
                }
            }
            z = true;
            if (z) {
                m27971j();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m27989a() {
        return this.f13750t;
    }

    /* renamed from: h */
    private GlideExecutor m27973h() {
        if (this.f13748r) {
            return this.f13743m;
        }
        return this.f13749s ? this.f13744n : this.f13742l;
    }

    /* renamed from: b */
    void m27981b() {
        if (!m27972i()) {
            this.f13755y = true;
            this.f13754x.m28037b();
            this.f13740j.mo27961a(this, this.f13746p);
        }
    }

    /* renamed from: c */
    synchronized boolean m27978c() {
        return this.f13755y;
    }

    /* renamed from: i */
    private boolean m27972i() {
        return this.f13753w || this.f13752v || this.f13755y;
    }

    /* renamed from: e */
    void m27976e() {
        synchronized (this) {
            this.f13736f.mo27357b();
            if (this.f13755y) {
                this.f13751u.mo27699f();
                m27971j();
            } else if (this.f13732a.m27969a()) {
                throw new IllegalStateException("Received a resource without any callbacks to notify");
            } else if (!this.f13752v) {
                this.f13735d = this.f13739i.m27970a(this.f13751u, this.f13747q, this.f13746p, this.f13737g);
                this.f13752v = true;
                C2196e d = this.f13732a.m27962d();
                m27988a(d.m27966b() + 1);
                this.f13740j.mo27960a(this, this.f13746p, this.f13735d);
                Iterator<C2195d> it = d.iterator();
                while (it.hasNext()) {
                    C2195d next = it.next();
                    next.f13761b.execute(new RunnableC2193b(next.f13760a));
                }
                m27975f();
            } else {
                throw new IllegalStateException("Already have resource");
            }
        }
    }

    /* renamed from: a */
    synchronized void m27988a(int i) {
        C2280k.m27318a(m27972i(), "Not yet complete!");
        if (this.f13745o.getAndAdd(i) == 0 && this.f13735d != null) {
            this.f13735d.m27956g();
        }
    }

    /* renamed from: f */
    void m27975f() {
        EngineResource<?> pVar;
        synchronized (this) {
            this.f13736f.mo27357b();
            C2280k.m27318a(m27972i(), "Not yet complete!");
            int decrementAndGet = this.f13745o.decrementAndGet();
            C2280k.m27318a(decrementAndGet >= 0, "Can't decrement below 0");
            if (decrementAndGet == 0) {
                pVar = this.f13735d;
                m27971j();
            } else {
                pVar = null;
            }
        }
        if (pVar != null) {
            pVar.m27955h();
        }
    }

    /* renamed from: j */
    private synchronized void m27971j() {
        if (this.f13746p != null) {
            this.f13732a.m27964c();
            this.f13746p = null;
            this.f13735d = null;
            this.f13751u = null;
            this.f13753w = false;
            this.f13755y = false;
            this.f13752v = false;
            this.f13754x.m28038a(false);
            this.f13754x = null;
            this.f13734c = null;
            this.f13733b = null;
            this.f13738h.mo27368a(this);
        } else {
            throw new IllegalArgumentException();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bumptech.glide.load.engine.DecodeJob.AbstractC2173a
    /* renamed from: a */
    public void mo27984a(Resource<R> uVar, DataSource dataSource) {
        synchronized (this) {
            this.f13751u = uVar;
            this.f13733b = dataSource;
        }
        m27976e();
    }

    @Override // com.bumptech.glide.load.engine.DecodeJob.AbstractC2173a
    /* renamed from: a */
    public void mo27986a(GlideException glideException) {
        synchronized (this) {
            this.f13734c = glideException;
        }
        m27974g();
    }

    @Override // com.bumptech.glide.load.engine.DecodeJob.AbstractC2173a
    /* renamed from: a */
    public void mo27985a(DecodeJob<?> hVar) {
        m27973h().execute(hVar);
    }

    /* renamed from: g */
    void m27974g() {
        synchronized (this) {
            this.f13736f.mo27357b();
            if (this.f13755y) {
                m27971j();
            } else if (this.f13732a.m27969a()) {
                throw new IllegalStateException("Received an exception without any callbacks to notify");
            } else if (!this.f13753w) {
                this.f13753w = true;
                AbstractC2119c cVar = this.f13746p;
                C2196e d = this.f13732a.m27962d();
                m27988a(d.m27966b() + 1);
                this.f13740j.mo27960a(this, cVar, null);
                Iterator<C2195d> it = d.iterator();
                while (it.hasNext()) {
                    C2195d next = it.next();
                    next.f13761b.execute(new RunnableC2192a(next.f13760a));
                }
                m27975f();
            } else {
                throw new IllegalStateException("Already failed once");
            }
        }
    }

    @Override // com.bumptech.glide.util.p157a.FactoryPools.AbstractC2272c
    @NonNull
    /* renamed from: d_ */
    public StateVerifier mo27367d_() {
        return this.f13736f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: EngineJob.java */
    /* renamed from: com.bumptech.glide.load.engine.l$a */
    /* loaded from: classes.dex */
    public class RunnableC2192a implements Runnable {

        /* renamed from: b */
        private final ResourceCallback f13757b;

        RunnableC2192a(ResourceCallback hVar) {
            this.f13757b = hVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f13757b.mo27417h()) {
                synchronized (EngineJob.this) {
                    if (EngineJob.this.f13732a.m27965b(this.f13757b)) {
                        EngineJob.this.m27979b(this.f13757b);
                    }
                    EngineJob.this.m27975f();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: EngineJob.java */
    /* renamed from: com.bumptech.glide.load.engine.l$b */
    /* loaded from: classes.dex */
    public class RunnableC2193b implements Runnable {

        /* renamed from: b */
        private final ResourceCallback f13759b;

        RunnableC2193b(ResourceCallback hVar) {
            this.f13759b = hVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f13759b.mo27417h()) {
                synchronized (EngineJob.this) {
                    if (EngineJob.this.f13732a.m27965b(this.f13759b)) {
                        EngineJob.this.f13735d.m27956g();
                        EngineJob.this.m27983a(this.f13759b);
                        EngineJob.this.m27977c(this.f13759b);
                    }
                    EngineJob.this.m27975f();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EngineJob.java */
    /* renamed from: com.bumptech.glide.load.engine.l$e */
    /* loaded from: classes.dex */
    public static final class C2196e implements Iterable<C2195d> {

        /* renamed from: a */
        private final List<C2195d> f13762a;

        C2196e() {
            this(new ArrayList(2));
        }

        C2196e(List<C2195d> list) {
            this.f13762a = list;
        }

        /* renamed from: a */
        void m27967a(ResourceCallback hVar, Executor executor) {
            this.f13762a.add(new C2195d(hVar, executor));
        }

        /* renamed from: a */
        void m27968a(ResourceCallback hVar) {
            this.f13762a.remove(m27963c(hVar));
        }

        /* renamed from: b */
        boolean m27965b(ResourceCallback hVar) {
            return this.f13762a.contains(m27963c(hVar));
        }

        /* renamed from: a */
        boolean m27969a() {
            return this.f13762a.isEmpty();
        }

        /* renamed from: b */
        int m27966b() {
            return this.f13762a.size();
        }

        /* renamed from: c */
        void m27964c() {
            this.f13762a.clear();
        }

        /* renamed from: d */
        C2196e m27962d() {
            return new C2196e(new ArrayList(this.f13762a));
        }

        /* renamed from: c */
        private static C2195d m27963c(ResourceCallback hVar) {
            return new C2195d(hVar, Executors.m27342b());
        }

        @Override // java.lang.Iterable
        @NonNull
        public Iterator<C2195d> iterator() {
            return this.f13762a.iterator();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EngineJob.java */
    /* renamed from: com.bumptech.glide.load.engine.l$d */
    /* loaded from: classes.dex */
    public static final class C2195d {

        /* renamed from: a */
        final ResourceCallback f13760a;

        /* renamed from: b */
        final Executor f13761b;

        C2195d(ResourceCallback hVar, Executor executor) {
            this.f13760a = hVar;
            this.f13761b = executor;
        }

        public boolean equals(Object obj) {
            if (obj instanceof C2195d) {
                return this.f13760a.equals(((C2195d) obj).f13760a);
            }
            return false;
        }

        public int hashCode() {
            return this.f13760a.hashCode();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EngineJob.java */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.engine.l$c */
    /* loaded from: classes.dex */
    public static class C2194c {
        C2194c() {
        }

        /* renamed from: a */
        public <R> EngineResource<R> m27970a(Resource<R> uVar, boolean z, AbstractC2119c cVar, EngineResource.AbstractC2197a aVar) {
            return new EngineResource<>(uVar, z, true, cVar, aVar);
        }
    }
}
