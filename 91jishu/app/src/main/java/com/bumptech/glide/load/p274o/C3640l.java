package com.bumptech.glide.load.p274o;

import com.bumptech.glide.load.AbstractC3537g;
import com.bumptech.glide.load.EnumC3495a;
import com.bumptech.glide.load.p274o.C3649p;
import com.bumptech.glide.load.p274o.RunnableC3616h;
import com.bumptech.glide.load.p274o.p277c0.ExecutorServiceC3601a;
import com.bumptech.glide.p291r.AbstractC3913g;
import com.bumptech.glide.p295t.C3948e;
import com.bumptech.glide.p295t.C3956j;
import com.bumptech.glide.p295t.p296l.AbstractC3968c;
import com.bumptech.glide.p295t.p296l.C3959a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import p006b.p028g.p037k.AbstractC1078e;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.load.o.l */
/* loaded from: classes.dex */
public class C3640l<R> implements RunnableC3616h.AbstractC3618b<R>, C3959a.AbstractC3965f {

    /* renamed from: a */
    private static final C3643c f14317a = new C3643c();

    /* renamed from: b */
    final C3645e f14318b;

    /* renamed from: c */
    private final AbstractC3968c f14319c;

    /* renamed from: d */
    private final C3649p.AbstractC3650a f14320d;

    /* renamed from: e */
    private final AbstractC1078e<C3640l<?>> f14321e;

    /* renamed from: f */
    private final C3643c f14322f;

    /* renamed from: g */
    private final AbstractC3646m f14323g;

    /* renamed from: h */
    private final ExecutorServiceC3601a f14324h;

    /* renamed from: i */
    private final ExecutorServiceC3601a f14325i;

    /* renamed from: j */
    private final ExecutorServiceC3601a f14326j;

    /* renamed from: k */
    private final ExecutorServiceC3601a f14327k;

    /* renamed from: l */
    private final AtomicInteger f14328l;

    /* renamed from: m */
    private AbstractC3537g f14329m;

    /* renamed from: n */
    private boolean f14330n;

    /* renamed from: o */
    private boolean f14331o;

    /* renamed from: p */
    private boolean f14332p;

    /* renamed from: q */
    private boolean f14333q;

    /* renamed from: r */
    private AbstractC3658v<?> f14334r;

    /* renamed from: s */
    EnumC3495a f14335s;

    /* renamed from: t */
    private boolean f14336t;

    /* renamed from: u */
    C3651q f14337u;

    /* renamed from: v */
    private boolean f14338v;

    /* renamed from: w */
    C3649p<?> f14339w;

    /* renamed from: x */
    private RunnableC3616h<R> f14340x;

    /* renamed from: y */
    private volatile boolean f14341y;

    /* renamed from: z */
    private boolean f14342z;

    /* renamed from: com.bumptech.glide.load.o.l$a */
    /* loaded from: classes.dex */
    public class RunnableC3641a implements Runnable {

        /* renamed from: a */
        private final AbstractC3913g f14343a;

        RunnableC3641a(AbstractC3913g abstractC3913g) {
            C3640l.this = r1;
            this.f14343a = abstractC3913g;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f14343a.mo13077g()) {
                synchronized (C3640l.this) {
                    if (C3640l.this.f14318b.m13690c(this.f14343a)) {
                        C3640l.this.m13706f(this.f14343a);
                    }
                    C3640l.this.m13703i();
                }
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.o.l$b */
    /* loaded from: classes.dex */
    public class RunnableC3642b implements Runnable {

        /* renamed from: a */
        private final AbstractC3913g f14345a;

        RunnableC3642b(AbstractC3913g abstractC3913g) {
            C3640l.this = r1;
            this.f14345a = abstractC3913g;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f14345a.mo13077g()) {
                synchronized (C3640l.this) {
                    if (C3640l.this.f14318b.m13690c(this.f14345a)) {
                        C3640l.this.f14339w.m13683a();
                        C3640l.this.m13705g(this.f14345a);
                        C3640l.this.m13694r(this.f14345a);
                    }
                    C3640l.this.m13703i();
                }
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.o.l$c */
    /* loaded from: classes.dex */
    public static class C3643c {
        C3643c() {
        }

        /* renamed from: a */
        public <R> C3649p<R> m13692a(AbstractC3658v<R> abstractC3658v, boolean z, AbstractC3537g abstractC3537g, C3649p.AbstractC3650a abstractC3650a) {
            return new C3649p<>(abstractC3658v, z, true, abstractC3537g, abstractC3650a);
        }
    }

    /* renamed from: com.bumptech.glide.load.o.l$d */
    /* loaded from: classes.dex */
    public static final class C3644d {

        /* renamed from: a */
        final AbstractC3913g f14347a;

        /* renamed from: b */
        final Executor f14348b;

        C3644d(AbstractC3913g abstractC3913g, Executor executor) {
            this.f14347a = abstractC3913g;
            this.f14348b = executor;
        }

        public boolean equals(Object obj) {
            if (obj instanceof C3644d) {
                return this.f14347a.equals(((C3644d) obj).f14347a);
            }
            return false;
        }

        public int hashCode() {
            return this.f14347a.hashCode();
        }
    }

    /* renamed from: com.bumptech.glide.load.o.l$e */
    /* loaded from: classes.dex */
    public static final class C3645e implements Iterable<C3644d> {

        /* renamed from: a */
        private final List<C3644d> f14349a;

        C3645e() {
            this(new ArrayList(2));
        }

        C3645e(List<C3644d> list) {
            this.f14349a = list;
        }

        /* renamed from: e */
        private static C3644d m13688e(AbstractC3913g abstractC3913g) {
            return new C3644d(abstractC3913g, C3948e.m12980a());
        }

        /* renamed from: b */
        void m13691b(AbstractC3913g abstractC3913g, Executor executor) {
            this.f14349a.add(new C3644d(abstractC3913g, executor));
        }

        /* renamed from: c */
        boolean m13690c(AbstractC3913g abstractC3913g) {
            return this.f14349a.contains(m13688e(abstractC3913g));
        }

        void clear() {
            this.f14349a.clear();
        }

        /* renamed from: d */
        C3645e m13689d() {
            return new C3645e(new ArrayList(this.f14349a));
        }

        /* renamed from: f */
        void m13687f(AbstractC3913g abstractC3913g) {
            this.f14349a.remove(m13688e(abstractC3913g));
        }

        boolean isEmpty() {
            return this.f14349a.isEmpty();
        }

        @Override // java.lang.Iterable
        public Iterator<C3644d> iterator() {
            return this.f14349a.iterator();
        }

        int size() {
            return this.f14349a.size();
        }
    }

    public C3640l(ExecutorServiceC3601a executorServiceC3601a, ExecutorServiceC3601a executorServiceC3601a2, ExecutorServiceC3601a executorServiceC3601a3, ExecutorServiceC3601a executorServiceC3601a4, AbstractC3646m abstractC3646m, C3649p.AbstractC3650a abstractC3650a, AbstractC1078e<C3640l<?>> abstractC1078e) {
        this(executorServiceC3601a, executorServiceC3601a2, executorServiceC3601a3, executorServiceC3601a4, abstractC3646m, abstractC3650a, abstractC1078e, f14317a);
    }

    C3640l(ExecutorServiceC3601a executorServiceC3601a, ExecutorServiceC3601a executorServiceC3601a2, ExecutorServiceC3601a executorServiceC3601a3, ExecutorServiceC3601a executorServiceC3601a4, AbstractC3646m abstractC3646m, C3649p.AbstractC3650a abstractC3650a, AbstractC1078e<C3640l<?>> abstractC1078e, C3643c c3643c) {
        this.f14318b = new C3645e();
        this.f14319c = AbstractC3968c.m12920a();
        this.f14328l = new AtomicInteger();
        this.f14324h = executorServiceC3601a;
        this.f14325i = executorServiceC3601a2;
        this.f14326j = executorServiceC3601a3;
        this.f14327k = executorServiceC3601a4;
        this.f14323g = abstractC3646m;
        this.f14320d = abstractC3650a;
        this.f14321e = abstractC1078e;
        this.f14322f = c3643c;
    }

    /* renamed from: j */
    private ExecutorServiceC3601a m13702j() {
        return this.f14331o ? this.f14326j : this.f14332p ? this.f14327k : this.f14325i;
    }

    /* renamed from: m */
    private boolean m13699m() {
        return this.f14338v || this.f14336t || this.f14341y;
    }

    /* renamed from: q */
    private synchronized void m13695q() {
        if (this.f14329m == null) {
            throw new IllegalArgumentException();
        }
        this.f14318b.clear();
        this.f14329m = null;
        this.f14339w = null;
        this.f14334r = null;
        this.f14338v = false;
        this.f14341y = false;
        this.f14336t = false;
        this.f14342z = false;
        this.f14340x.m13748v(false);
        this.f14340x = null;
        this.f14337u = null;
        this.f14335s = null;
        this.f14321e.mo12928a(this);
    }

    @Override // com.bumptech.glide.load.p274o.RunnableC3616h.AbstractC3618b
    /* renamed from: a */
    public void mo13710a(C3651q c3651q) {
        synchronized (this) {
            this.f14337u = c3651q;
        }
        m13698n();
    }

    @Override // com.bumptech.glide.p295t.p296l.C3959a.AbstractC3965f
    /* renamed from: b */
    public AbstractC3968c mo12926b() {
        return this.f14319c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bumptech.glide.load.p274o.RunnableC3616h.AbstractC3618b
    /* renamed from: c */
    public void mo13709c(AbstractC3658v<R> abstractC3658v, EnumC3495a enumC3495a, boolean z) {
        synchronized (this) {
            this.f14334r = abstractC3658v;
            this.f14335s = enumC3495a;
            this.f14342z = z;
        }
        m13697o();
    }

    @Override // com.bumptech.glide.load.p274o.RunnableC3616h.AbstractC3618b
    /* renamed from: d */
    public void mo13708d(RunnableC3616h<?> runnableC3616h) {
        m13702j().execute(runnableC3616h);
    }

    /* renamed from: e */
    public synchronized void m13707e(AbstractC3913g abstractC3913g, Executor executor) {
        Runnable runnableC3641a;
        this.f14319c.mo12918c();
        this.f14318b.m13691b(abstractC3913g, executor);
        boolean z = true;
        if (this.f14336t) {
            m13701k(1);
            runnableC3641a = new RunnableC3642b(abstractC3913g);
        } else if (this.f14338v) {
            m13701k(1);
            runnableC3641a = new RunnableC3641a(abstractC3913g);
        } else {
            if (this.f14341y) {
                z = false;
            }
            C3956j.m12964a(z, "Cannot add callbacks to a cancelled EngineJob");
        }
        executor.execute(runnableC3641a);
    }

    /* renamed from: f */
    void m13706f(AbstractC3913g abstractC3913g) {
        try {
            abstractC3913g.mo13079a(this.f14337u);
        } catch (Throwable th) {
            throw new C3577b(th);
        }
    }

    /* renamed from: g */
    void m13705g(AbstractC3913g abstractC3913g) {
        try {
            abstractC3913g.mo13078c(this.f14339w, this.f14335s, this.f14342z);
        } catch (Throwable th) {
            throw new C3577b(th);
        }
    }

    /* renamed from: h */
    void m13704h() {
        if (m13699m()) {
            return;
        }
        this.f14341y = true;
        this.f14340x.cancel();
        this.f14323g.mo13685c(this, this.f14329m);
    }

    /* renamed from: i */
    void m13703i() {
        C3649p<?> c3649p;
        synchronized (this) {
            this.f14319c.mo12918c();
            C3956j.m12964a(m13699m(), "Not yet complete!");
            int decrementAndGet = this.f14328l.decrementAndGet();
            C3956j.m12964a(decrementAndGet >= 0, "Can't decrement below 0");
            if (decrementAndGet == 0) {
                c3649p = this.f14339w;
                m13695q();
            } else {
                c3649p = null;
            }
        }
        if (c3649p != null) {
            c3649p.m13680e();
        }
    }

    /* renamed from: k */
    synchronized void m13701k(int i) {
        C3649p<?> c3649p;
        C3956j.m12964a(m13699m(), "Not yet complete!");
        if (this.f14328l.getAndAdd(i) == 0 && (c3649p = this.f14339w) != null) {
            c3649p.m13683a();
        }
    }

    /* renamed from: l */
    public synchronized C3640l<R> m13700l(AbstractC3537g abstractC3537g, boolean z, boolean z2, boolean z3, boolean z4) {
        this.f14329m = abstractC3537g;
        this.f14330n = z;
        this.f14331o = z2;
        this.f14332p = z3;
        this.f14333q = z4;
        return this;
    }

    /* renamed from: n */
    void m13698n() {
        synchronized (this) {
            this.f14319c.mo12918c();
            if (this.f14341y) {
                m13695q();
            } else if (this.f14318b.isEmpty()) {
                throw new IllegalStateException("Received an exception without any callbacks to notify");
            } else {
                if (this.f14338v) {
                    throw new IllegalStateException("Already failed once");
                }
                this.f14338v = true;
                AbstractC3537g abstractC3537g = this.f14329m;
                C3645e m13689d = this.f14318b.m13689d();
                m13701k(m13689d.size() + 1);
                this.f14323g.mo13686b(this, abstractC3537g, null);
                Iterator<C3644d> it = m13689d.iterator();
                while (it.hasNext()) {
                    C3644d next = it.next();
                    next.f14348b.execute(new RunnableC3641a(next.f14347a));
                }
                m13703i();
            }
        }
    }

    /* renamed from: o */
    void m13697o() {
        synchronized (this) {
            this.f14319c.mo12918c();
            if (this.f14341y) {
                this.f14334r.recycle();
                m13695q();
            } else if (this.f14318b.isEmpty()) {
                throw new IllegalStateException("Received a resource without any callbacks to notify");
            } else {
                if (this.f14336t) {
                    throw new IllegalStateException("Already have resource");
                }
                this.f14339w = this.f14322f.m13692a(this.f14334r, this.f14330n, this.f14329m, this.f14320d);
                this.f14336t = true;
                C3645e m13689d = this.f14318b.m13689d();
                m13701k(m13689d.size() + 1);
                this.f14323g.mo13686b(this, this.f14329m, this.f14339w);
                Iterator<C3644d> it = m13689d.iterator();
                while (it.hasNext()) {
                    C3644d next = it.next();
                    next.f14348b.execute(new RunnableC3642b(next.f14347a));
                }
                m13703i();
            }
        }
    }

    /* renamed from: p */
    public boolean m13696p() {
        return this.f14333q;
    }

    /* renamed from: r */
    public synchronized void m13694r(AbstractC3913g abstractC3913g) {
        boolean z;
        this.f14319c.mo12918c();
        this.f14318b.m13687f(abstractC3913g);
        if (this.f14318b.isEmpty()) {
            m13704h();
            if (!this.f14336t && !this.f14338v) {
                z = false;
                if (z && this.f14328l.get() == 0) {
                    m13695q();
                }
            }
            z = true;
            if (z) {
                m13695q();
            }
        }
    }

    /* renamed from: s */
    public synchronized void m13693s(RunnableC3616h<R> runnableC3616h) {
        this.f14340x = runnableC3616h;
        (runnableC3616h.m13766B() ? this.f14324h : m13702j()).execute(runnableC3616h);
    }
}
