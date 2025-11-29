package com.bumptech.glide.load.p245b;

import android.support.p025v4.p033f.C0357k;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.p245b.DecodeJob;
import com.bumptech.glide.load.p245b.p248c.GlideExecutor;
import com.bumptech.glide.p237e.ResourceCallback;
import com.bumptech.glide.p241g.C2725j;
import com.bumptech.glide.p241g.Executors;
import com.bumptech.glide.p241g.p242a.FactoryPools;
import com.bumptech.glide.p241g.p242a.StateVerifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.load.b.l */
/* loaded from: classes.dex */
public class EngineJob<R> implements FactoryPools.AbstractC2718c, DecodeJob.AbstractC2782a<R> {

    /* renamed from: e */
    private static final C2803c f13990e = new C2803c();

    /* renamed from: a */
    final C2805e f13991a;

    /* renamed from: b */
    DataSource f13992b;

    /* renamed from: c */
    GlideException f13993c;

    /* renamed from: d */
    EngineResource<?> f13994d;

    /* renamed from: f */
    private final StateVerifier f13995f;

    /* renamed from: g */
    private final C0357k.AbstractC0358a<EngineJob<?>> f13996g;

    /* renamed from: h */
    private final C2803c f13997h;

    /* renamed from: i */
    private final EngineJobListener f13998i;

    /* renamed from: j */
    private final GlideExecutor f13999j;

    /* renamed from: k */
    private final GlideExecutor f14000k;

    /* renamed from: l */
    private final GlideExecutor f14001l;

    /* renamed from: m */
    private final GlideExecutor f14002m;

    /* renamed from: n */
    private final AtomicInteger f14003n;

    /* renamed from: o */
    private Key f14004o;

    /* renamed from: p */
    private boolean f14005p;

    /* renamed from: q */
    private boolean f14006q;

    /* renamed from: r */
    private boolean f14007r;

    /* renamed from: s */
    private boolean f14008s;

    /* renamed from: t */
    private Resource<?> f14009t;

    /* renamed from: u */
    private boolean f14010u;

    /* renamed from: v */
    private boolean f14011v;

    /* renamed from: w */
    private DecodeJob<R> f14012w;

    /* renamed from: x */
    private volatile boolean f14013x;

    /* JADX INFO: Access modifiers changed from: package-private */
    public EngineJob(GlideExecutor aVar, GlideExecutor aVar2, GlideExecutor aVar3, GlideExecutor aVar4, EngineJobListener mVar, C0357k.AbstractC0358a<EngineJob<?>> aVar5) {
        this(aVar, aVar2, aVar3, aVar4, mVar, aVar5, f13990e);
    }

    EngineJob(GlideExecutor aVar, GlideExecutor aVar2, GlideExecutor aVar3, GlideExecutor aVar4, EngineJobListener mVar, C0357k.AbstractC0358a<EngineJob<?>> aVar5, C2803c cVar) {
        this.f13991a = new C2805e();
        this.f13995f = StateVerifier.m11240a();
        this.f14003n = new AtomicInteger();
        this.f13999j = aVar;
        this.f14000k = aVar2;
        this.f14001l = aVar3;
        this.f14002m = aVar4;
        this.f13998i = mVar;
        this.f13996g = aVar5;
        this.f13997h = cVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized EngineJob<R> m10858a(Key gVar, boolean z, boolean z2, boolean z3, boolean z4) {
        this.f14004o = gVar;
        this.f14005p = z;
        this.f14006q = z2;
        this.f14007r = z3;
        this.f14008s = z4;
        return this;
    }

    /* renamed from: b */
    public synchronized void m10855b(DecodeJob<R> hVar) {
        GlideExecutor aVar;
        this.f14012w = hVar;
        if (hVar.m10920a()) {
            aVar = this.f13999j;
        } else {
            aVar = m10850g();
        }
        aVar.execute(hVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void m10862a(ResourceCallback iVar, Executor executor) {
        this.f13995f.mo11238b();
        this.f13991a.m10844a(iVar, executor);
        boolean z = true;
        if (this.f14010u) {
            m10864a(1);
            executor.execute(new RunnableC2802b(iVar));
        } else if (this.f14011v) {
            m10864a(1);
            executor.execute(new RunnableC2801a(iVar));
        } else {
            if (this.f14013x) {
                z = false;
            }
            C2725j.m11210a(z, "Cannot add callbacks to a cancelled EngineJob");
        }
    }

    /* renamed from: a */
    synchronized void m10863a(ResourceCallback iVar) {
        CallbackException bVar;
        try {
            iVar.mo11302a(this.f13994d, this.f13992b);
        } finally {
        }
    }

    /* renamed from: b */
    synchronized void m10856b(ResourceCallback iVar) {
        CallbackException bVar;
        try {
            iVar.mo11305a(this.f13993c);
        } finally {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public synchronized void m10853c(ResourceCallback iVar) {
        boolean z;
        this.f13995f.mo11238b();
        this.f13991a.m10845a(iVar);
        if (this.f13991a.m10846a()) {
            m10857b();
            if (!this.f14010u && !this.f14011v) {
                z = false;
                if (z && this.f14003n.get() == 0) {
                    m10848i();
                }
            }
            z = true;
            if (z) {
                m10848i();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m10865a() {
        return this.f14008s;
    }

    /* renamed from: g */
    private GlideExecutor m10850g() {
        if (this.f14006q) {
            return this.f14001l;
        }
        return this.f14007r ? this.f14002m : this.f14000k;
    }

    /* renamed from: b */
    void m10857b() {
        if (!m10849h()) {
            this.f14013x = true;
            this.f14012w.m10907b();
            this.f13998i.mo10838a(this, this.f14004o);
        }
    }

    /* renamed from: h */
    private boolean m10849h() {
        return this.f14011v || this.f14010u || this.f14013x;
    }

    /* renamed from: c */
    void m10854c() {
        synchronized (this) {
            this.f13995f.mo11238b();
            if (this.f14013x) {
                this.f14009t.mo10527f();
                m10848i();
            } else if (this.f13991a.m10846a()) {
                throw new IllegalStateException("Received a resource without any callbacks to notify");
            } else if (!this.f14010u) {
                this.f13994d = this.f13997h.m10847a(this.f14009t, this.f14005p);
                this.f14010u = true;
                C2805e d = this.f13991a.m10839d();
                m10864a(d.m10843b() + 1);
                this.f13998i.mo10837a(this, this.f14004o, this.f13994d);
                Iterator<C2804d> it2 = d.iterator();
                while (it2.hasNext()) {
                    C2804d next = it2.next();
                    next.f14019b.execute(new RunnableC2802b(next.f14018a));
                }
                m10852e();
            } else {
                throw new IllegalStateException("Already have resource");
            }
        }
    }

    /* renamed from: a */
    synchronized void m10864a(int i) {
        C2725j.m11210a(m10849h(), "Not yet complete!");
        if (this.f14003n.getAndAdd(i) == 0 && this.f13994d != null) {
            this.f13994d.m10832g();
        }
    }

    /* renamed from: e */
    synchronized void m10852e() {
        this.f13995f.mo11238b();
        C2725j.m11210a(m10849h(), "Not yet complete!");
        int decrementAndGet = this.f14003n.decrementAndGet();
        C2725j.m11210a(decrementAndGet >= 0, "Can't decrement below 0");
        if (decrementAndGet == 0) {
            if (this.f13994d != null) {
                this.f13994d.m10831h();
            }
            m10848i();
        }
    }

    /* renamed from: i */
    private synchronized void m10848i() {
        if (this.f14004o != null) {
            this.f13991a.m10841c();
            this.f14004o = null;
            this.f13994d = null;
            this.f14009t = null;
            this.f14011v = false;
            this.f14013x = false;
            this.f14010u = false;
            this.f14012w.m10908a(false);
            this.f14012w = null;
            this.f13993c = null;
            this.f13992b = null;
            this.f13996g.mo11246a(this);
        } else {
            throw new IllegalArgumentException();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bumptech.glide.load.p245b.DecodeJob.AbstractC2782a
    /* renamed from: a */
    public void mo10859a(Resource<R> vVar, DataSource aVar) {
        synchronized (this) {
            this.f14009t = vVar;
            this.f13992b = aVar;
        }
        m10854c();
    }

    @Override // com.bumptech.glide.load.p245b.DecodeJob.AbstractC2782a
    /* renamed from: a */
    public void mo10860a(GlideException qVar) {
        synchronized (this) {
            this.f13993c = qVar;
        }
        m10851f();
    }

    @Override // com.bumptech.glide.load.p245b.DecodeJob.AbstractC2782a
    /* renamed from: a */
    public void mo10861a(DecodeJob<?> hVar) {
        m10850g().execute(hVar);
    }

    /* renamed from: f */
    void m10851f() {
        synchronized (this) {
            this.f13995f.mo11238b();
            if (this.f14013x) {
                m10848i();
            } else if (this.f13991a.m10846a()) {
                throw new IllegalStateException("Received an exception without any callbacks to notify");
            } else if (!this.f14011v) {
                this.f14011v = true;
                Key gVar = this.f14004o;
                C2805e d = this.f13991a.m10839d();
                m10864a(d.m10843b() + 1);
                this.f13998i.mo10837a(this, gVar, null);
                Iterator<C2804d> it2 = d.iterator();
                while (it2.hasNext()) {
                    C2804d next = it2.next();
                    next.f14019b.execute(new RunnableC2801a(next.f14018a));
                }
                m10852e();
            } else {
                throw new IllegalStateException("Already failed once");
            }
        }
    }

    @Override // com.bumptech.glide.p241g.p242a.FactoryPools.AbstractC2718c
    /* renamed from: e_ */
    public StateVerifier mo10807e_() {
        return this.f13995f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: EngineJob.java */
    /* renamed from: com.bumptech.glide.load.b.l$a */
    /* loaded from: classes.dex */
    public class RunnableC2801a implements Runnable {

        /* renamed from: b */
        private final ResourceCallback f14015b;

        RunnableC2801a(ResourceCallback iVar) {
            this.f14015b = iVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (EngineJob.this) {
                if (EngineJob.this.f13991a.m10842b(this.f14015b)) {
                    EngineJob.this.m10856b(this.f14015b);
                }
                EngineJob.this.m10852e();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: EngineJob.java */
    /* renamed from: com.bumptech.glide.load.b.l$b */
    /* loaded from: classes.dex */
    public class RunnableC2802b implements Runnable {

        /* renamed from: b */
        private final ResourceCallback f14017b;

        RunnableC2802b(ResourceCallback iVar) {
            this.f14017b = iVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (EngineJob.this) {
                if (EngineJob.this.f13991a.m10842b(this.f14017b)) {
                    EngineJob.this.f13994d.m10832g();
                    EngineJob.this.m10863a(this.f14017b);
                    EngineJob.this.m10853c(this.f14017b);
                }
                EngineJob.this.m10852e();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EngineJob.java */
    /* renamed from: com.bumptech.glide.load.b.l$e */
    /* loaded from: classes.dex */
    public static final class C2805e implements Iterable<C2804d> {

        /* renamed from: a */
        private final List<C2804d> f14020a;

        C2805e() {
            this(new ArrayList(2));
        }

        C2805e(List<C2804d> list) {
            this.f14020a = list;
        }

        /* renamed from: a */
        void m10844a(ResourceCallback iVar, Executor executor) {
            this.f14020a.add(new C2804d(iVar, executor));
        }

        /* renamed from: a */
        void m10845a(ResourceCallback iVar) {
            this.f14020a.remove(m10840c(iVar));
        }

        /* renamed from: b */
        boolean m10842b(ResourceCallback iVar) {
            return this.f14020a.contains(m10840c(iVar));
        }

        /* renamed from: a */
        boolean m10846a() {
            return this.f14020a.isEmpty();
        }

        /* renamed from: b */
        int m10843b() {
            return this.f14020a.size();
        }

        /* renamed from: c */
        void m10841c() {
            this.f14020a.clear();
        }

        /* renamed from: d */
        C2805e m10839d() {
            return new C2805e(new ArrayList(this.f14020a));
        }

        /* renamed from: c */
        private static C2804d m10840c(ResourceCallback iVar) {
            return new C2804d(iVar, Executors.m11227b());
        }

        @Override // java.lang.Iterable
        public Iterator<C2804d> iterator() {
            return this.f14020a.iterator();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EngineJob.java */
    /* renamed from: com.bumptech.glide.load.b.l$d */
    /* loaded from: classes.dex */
    public static final class C2804d {

        /* renamed from: a */
        final ResourceCallback f14018a;

        /* renamed from: b */
        final Executor f14019b;

        C2804d(ResourceCallback iVar, Executor executor) {
            this.f14018a = iVar;
            this.f14019b = executor;
        }

        public boolean equals(Object obj) {
            if (obj instanceof C2804d) {
                return this.f14018a.equals(((C2804d) obj).f14018a);
            }
            return false;
        }

        public int hashCode() {
            return this.f14018a.hashCode();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EngineJob.java */
    /* renamed from: com.bumptech.glide.load.b.l$c */
    /* loaded from: classes.dex */
    public static class C2803c {
        C2803c() {
        }

        /* renamed from: a */
        public <R> EngineResource<R> m10847a(Resource<R> vVar, boolean z) {
            return new EngineResource<>(vVar, z, true);
        }
    }
}
