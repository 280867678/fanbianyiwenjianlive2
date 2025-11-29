package com.bumptech.glide.load.p275o;

import com.bumptech.glide.load.AbstractC3519g;
import com.bumptech.glide.load.EnumC3477a;
import com.bumptech.glide.load.p275o.C3631p;
import com.bumptech.glide.load.p275o.RunnableC3598h;
import com.bumptech.glide.load.p275o.p278c0.ExecutorServiceC3583a;
import com.bumptech.glide.p292r.AbstractC3895g;
import com.bumptech.glide.p296t.C3930e;
import com.bumptech.glide.p296t.C3938j;
import com.bumptech.glide.p296t.p297l.AbstractC3950c;
import com.bumptech.glide.p296t.p297l.C3941a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import p006b.p028g.p037k.AbstractC1060e;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.load.o.l */
/* loaded from: classes.dex */
public class C3622l<R> implements RunnableC3598h.AbstractC3600b<R>, C3941a.AbstractC3947f {

    /* renamed from: a */
    private static final C3625c f14311a = new C3625c();

    /* renamed from: b */
    final C3627e f14312b;

    /* renamed from: c */
    private final AbstractC3950c f14313c;

    /* renamed from: d */
    private final C3631p.AbstractC3632a f14314d;

    /* renamed from: e */
    private final AbstractC1060e<C3622l<?>> f14315e;

    /* renamed from: f */
    private final C3625c f14316f;

    /* renamed from: g */
    private final AbstractC3628m f14317g;

    /* renamed from: h */
    private final ExecutorServiceC3583a f14318h;

    /* renamed from: i */
    private final ExecutorServiceC3583a f14319i;

    /* renamed from: j */
    private final ExecutorServiceC3583a f14320j;

    /* renamed from: k */
    private final ExecutorServiceC3583a f14321k;

    /* renamed from: l */
    private final AtomicInteger f14322l;

    /* renamed from: m */
    private AbstractC3519g f14323m;

    /* renamed from: n */
    private boolean f14324n;

    /* renamed from: o */
    private boolean f14325o;

    /* renamed from: p */
    private boolean f14326p;

    /* renamed from: q */
    private boolean f14327q;

    /* renamed from: r */
    private AbstractC3640v<?> f14328r;

    /* renamed from: s */
    EnumC3477a f14329s;

    /* renamed from: t */
    private boolean f14330t;

    /* renamed from: u */
    C3633q f14331u;

    /* renamed from: v */
    private boolean f14332v;

    /* renamed from: w */
    C3631p<?> f14333w;

    /* renamed from: x */
    private RunnableC3598h<R> f14334x;

    /* renamed from: y */
    private volatile boolean f14335y;

    /* renamed from: z */
    private boolean f14336z;

    /* renamed from: com.bumptech.glide.load.o.l$a */
    /* loaded from: classes.dex */
    public class RunnableC3623a implements Runnable {

        /* renamed from: a */
        private final AbstractC3895g f14337a;

        RunnableC3623a(AbstractC3895g abstractC3895g) {
            C3622l.this = r1;
            this.f14337a = abstractC3895g;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f14337a.mo13672g()) {
                synchronized (C3622l.this) {
                    if (C3622l.this.f14312b.mo13214c(this.f14337a)) {
                        C3622l.this.mo13197f(this.f14337a);
                    }
                    C3622l.this.mo13200i();
                }
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.o.l$b */
    /* loaded from: classes.dex */
    public class RunnableC3624b implements Runnable {

        /* renamed from: a */
        private final AbstractC3895g f14339a;

        RunnableC3624b(AbstractC3895g abstractC3895g) {
            C3622l.this = r1;
            this.f14339a = abstractC3895g;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f14339a.mo13672g()) {
                synchronized (C3622l.this) {
                    if (C3622l.this.f14312b.mo13214c(this.f14339a)) {
                        C3622l.this.f14333w.mo13223a();
                        C3622l.this.mo13198g(this.f14339a);
                        C3622l.this.mo13206r(this.f14339a);
                    }
                    C3622l.this.mo13200i();
                }
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.o.l$c */
    /* loaded from: classes.dex */
    public static class C3625c {
        C3625c() {
        }

        /* renamed from: a */
        public <R> C3631p<R> mo13210a(AbstractC3640v<R> abstractC3640v, boolean z, AbstractC3519g abstractC3519g, C3631p.AbstractC3632a abstractC3632a) {
            return new C3631p<>(abstractC3640v, z, true, abstractC3519g, abstractC3632a);
        }
    }

    /* renamed from: com.bumptech.glide.load.o.l$d */
    /* loaded from: classes.dex */
    public static final class C3626d {

        /* renamed from: a */
        final AbstractC3895g f14341a;

        /* renamed from: b */
        final Executor f14342b;

        C3626d(AbstractC3895g abstractC3895g, Executor executor) {
            this.f14341a = abstractC3895g;
            this.f14342b = executor;
        }

        public boolean equals(Object obj) {
            if (obj instanceof C3626d) {
                return this.f14341a.equals(((C3626d) obj).f14341a);
            }
            return false;
        }

        public int hashCode() {
            return this.f14341a.hashCode();
        }
    }

    /* renamed from: com.bumptech.glide.load.o.l$e */
    /* loaded from: classes.dex */
    public static final class C3627e implements Iterable<C3626d> {

        /* renamed from: a */
        private final List<C3626d> f14343a;

        C3627e() {
            this(new ArrayList(2));
        }

        C3627e(List<C3626d> list) {
            this.f14343a = list;
        }

        /* renamed from: e */
        private static C3626d m16369e(AbstractC3895g abstractC3895g) {
            return new C3626d(abstractC3895g, C3930e.m17420a());
        }

        /* renamed from: b */
        void mo13213b(AbstractC3895g abstractC3895g, Executor executor) {
            this.f14343a.add(new C3626d(abstractC3895g, executor));
        }

        /* renamed from: c */
        boolean mo13214c(AbstractC3895g abstractC3895g) {
            return this.f14343a.contains(m16369e(abstractC3895g));
        }

        void clear() {
            this.f14343a.clear();
        }

        /* renamed from: d */
        C3627e mo13216d() {
            return new C3627e(new ArrayList(this.f14343a));
        }

        /* renamed from: f */
        void mo13217f(AbstractC3895g abstractC3895g) {
            this.f14343a.remove(m16369e(abstractC3895g));
        }

        boolean isEmpty() {
            return this.f14343a.isEmpty();
        }

        @Override // java.lang.Iterable
        public Iterator<C3626d> iterator() {
            return this.f14343a.iterator();
        }

        int size() {
            return this.f14343a.size();
        }
    }

    public C3622l(ExecutorServiceC3583a executorServiceC3583a, ExecutorServiceC3583a executorServiceC3583a2, ExecutorServiceC3583a executorServiceC3583a3, ExecutorServiceC3583a executorServiceC3583a4, AbstractC3628m abstractC3628m, C3631p.AbstractC3632a abstractC3632a, AbstractC1060e<C3622l<?>> abstractC1060e) {
        this(executorServiceC3583a, executorServiceC3583a2, executorServiceC3583a3, executorServiceC3583a4, abstractC3628m, abstractC3632a, abstractC1060e, f14311a);
    }

    C3622l(ExecutorServiceC3583a executorServiceC3583a, ExecutorServiceC3583a executorServiceC3583a2, ExecutorServiceC3583a executorServiceC3583a3, ExecutorServiceC3583a executorServiceC3583a4, AbstractC3628m abstractC3628m, C3631p.AbstractC3632a abstractC3632a, AbstractC1060e<C3622l<?>> abstractC1060e, C3625c c3625c) {
        this.f14312b = new C3627e();
        this.f14313c = AbstractC3950c.m17482a();
        this.f14322l = new AtomicInteger();
        this.f14318h = executorServiceC3583a;
        this.f14319i = executorServiceC3583a2;
        this.f14320j = executorServiceC3583a3;
        this.f14321k = executorServiceC3583a4;
        this.f14317g = abstractC3628m;
        this.f14314d = abstractC3632a;
        this.f14315e = abstractC1060e;
        this.f14316f = c3625c;
    }

    /* renamed from: j */
    private ExecutorServiceC3583a m16349j() {
        return this.f14325o ? this.f14320j : this.f14326p ? this.f14321k : this.f14319i;
    }

    /* renamed from: m */
    private boolean m16350m() {
        return this.f14332v || this.f14330t || this.f14335y;
    }

    /* renamed from: q */
    private synchronized void m16351q() {
        if (this.f14323m == null) {
            throw new IllegalArgumentException();
        }
        this.f14312b.clear();
        this.f14323m = null;
        this.f14333w = null;
        this.f14328r = null;
        this.f14332v = false;
        this.f14335y = false;
        this.f14330t = false;
        this.f14336z = false;
        this.f14334x.mo13165v(false);
        this.f14334x = null;
        this.f14331u = null;
        this.f14329s = null;
        this.f14315e.mo5914a(this);
    }

    @Override // com.bumptech.glide.load.p275o.RunnableC3598h.AbstractC3600b
    /* renamed from: a */
    public void mo13166a(C3633q c3633q) {
        synchronized (this) {
            this.f14331u = c3633q;
        }
        mo13203n();
    }

    @Override // com.bumptech.glide.p296t.p297l.C3941a.AbstractC3947f
    /* renamed from: b */
    public AbstractC3950c mo13105b() {
        return this.f14313c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bumptech.glide.load.p275o.RunnableC3598h.AbstractC3600b
    /* renamed from: c */
    public void mo13167c(AbstractC3640v<R> abstractC3640v, EnumC3477a enumC3477a, boolean z) {
        synchronized (this) {
            this.f14328r = abstractC3640v;
            this.f14329s = enumC3477a;
            this.f14336z = z;
        }
        mo13204o();
    }

    @Override // com.bumptech.glide.load.p275o.RunnableC3598h.AbstractC3600b
    /* renamed from: d */
    public void mo13168d(RunnableC3598h<?> runnableC3598h) {
        m16349j().execute(runnableC3598h);
    }

    /* renamed from: e */
    public synchronized void mo13196e(AbstractC3895g abstractC3895g, Executor executor) {
        Runnable runnableC3623a;
        this.f14313c.mo13746c();
        this.f14312b.mo13213b(abstractC3895g, executor);
        boolean z = true;
        if (this.f14330t) {
            mo13201k(1);
            runnableC3623a = new RunnableC3624b(abstractC3895g);
        } else if (this.f14332v) {
            mo13201k(1);
            runnableC3623a = new RunnableC3623a(abstractC3895g);
        } else {
            if (this.f14335y) {
                z = false;
            }
            C3938j.m17436a(z, "Cannot add callbacks to a cancelled EngineJob");
        }
        executor.execute(runnableC3623a);
    }

    /* renamed from: f */
    void mo13197f(AbstractC3895g abstractC3895g) {
        try {
            abstractC3895g.mo13670a(this.f14331u);
        } catch (Throwable th) {
            throw new C3559b(th);
        }
    }

    /* renamed from: g */
    void mo13198g(AbstractC3895g abstractC3895g) {
        try {
            abstractC3895g.mo13671c(this.f14333w, this.f14329s, this.f14336z);
        } catch (Throwable th) {
            throw new C3559b(th);
        }
    }

    /* renamed from: h */
    void mo13199h() {
        if (m16350m()) {
            return;
        }
        this.f14335y = true;
        this.f14334x.cancel();
        this.f14317g.mo13186c(this, this.f14323m);
    }

    /* renamed from: i */
    void mo13200i() {
        C3631p<?> c3631p;
        synchronized (this) {
            this.f14313c.mo13746c();
            C3938j.m17436a(m16350m(), "Not yet complete!");
            int decrementAndGet = this.f14322l.decrementAndGet();
            C3938j.m17436a(decrementAndGet >= 0, "Can't decrement below 0");
            if (decrementAndGet == 0) {
                c3631p = this.f14333w;
                m16351q();
            } else {
                c3631p = null;
            }
        }
        if (c3631p != null) {
            c3631p.mo13226e();
        }
    }

    /* renamed from: k */
    synchronized void mo13201k(int i) {
        C3631p<?> c3631p;
        C3938j.m17436a(m16350m(), "Not yet complete!");
        if (this.f14322l.getAndAdd(i) == 0 && (c3631p = this.f14333w) != null) {
            c3631p.mo13223a();
        }
    }

    /* renamed from: l */
    public synchronized C3622l<R> mo13202l(AbstractC3519g abstractC3519g, boolean z, boolean z2, boolean z3, boolean z4) {
        this.f14323m = abstractC3519g;
        this.f14324n = z;
        this.f14325o = z2;
        this.f14326p = z3;
        this.f14327q = z4;
        return this;
    }

    /* renamed from: n */
    void mo13203n() {
        synchronized (this) {
            this.f14313c.mo13746c();
            if (this.f14335y) {
                m16351q();
            } else if (this.f14312b.isEmpty()) {
                throw new IllegalStateException("Received an exception without any callbacks to notify");
            } else {
                if (this.f14332v) {
                    throw new IllegalStateException("Already failed once");
                }
                this.f14332v = true;
                AbstractC3519g abstractC3519g = this.f14323m;
                C3627e mo13216d = this.f14312b.mo13216d();
                mo13201k(mo13216d.size() + 1);
                this.f14317g.mo13185b(this, abstractC3519g, null);
                Iterator<C3626d> it = mo13216d.iterator();
                while (it.hasNext()) {
                    C3626d next = it.next();
                    next.f14342b.execute(new RunnableC3623a(next.f14341a));
                }
                mo13200i();
            }
        }
    }

    /* renamed from: o */
    void mo13204o() {
        synchronized (this) {
            this.f14313c.mo13746c();
            if (this.f14335y) {
                this.f14328r.recycle();
                m16351q();
            } else if (this.f14312b.isEmpty()) {
                throw new IllegalStateException("Received a resource without any callbacks to notify");
            } else {
                if (this.f14330t) {
                    throw new IllegalStateException("Already have resource");
                }
                this.f14333w = this.f14316f.mo13210a(this.f14328r, this.f14324n, this.f14323m, this.f14314d);
                this.f14330t = true;
                C3627e mo13216d = this.f14312b.mo13216d();
                mo13201k(mo13216d.size() + 1);
                this.f14317g.mo13185b(this, this.f14323m, this.f14333w);
                Iterator<C3626d> it = mo13216d.iterator();
                while (it.hasNext()) {
                    C3626d next = it.next();
                    next.f14342b.execute(new RunnableC3624b(next.f14341a));
                }
                mo13200i();
            }
        }
    }

    /* renamed from: p */
    public boolean mo13205p() {
        return this.f14327q;
    }

    /* renamed from: r */
    public synchronized void mo13206r(AbstractC3895g abstractC3895g) {
        boolean z;
        this.f14313c.mo13746c();
        this.f14312b.mo13217f(abstractC3895g);
        if (this.f14312b.isEmpty()) {
            mo13199h();
            if (!this.f14330t && !this.f14332v) {
                z = false;
                if (z && this.f14322l.get() == 0) {
                    m16351q();
                }
            }
            z = true;
            if (z) {
                m16351q();
            }
        }
    }

    /* renamed from: s */
    public synchronized void mo13207s(RunnableC3598h<R> runnableC3598h) {
        this.f14334x = runnableC3598h;
        (runnableC3598h.mo13158B() ? this.f14318h : m16349j()).execute(runnableC3598h);
    }
}
