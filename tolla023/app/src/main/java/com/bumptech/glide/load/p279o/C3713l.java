package com.bumptech.glide.load.p279o;

import com.bumptech.glide.load.AbstractC3610g;
import com.bumptech.glide.load.EnumC3568a;
import com.bumptech.glide.load.p279o.C3722p;
import com.bumptech.glide.load.p279o.RunnableC3689h;
import com.bumptech.glide.load.p279o.p282c0.ExecutorServiceC3674a;
import com.bumptech.glide.p296r.AbstractC3986g;
import com.bumptech.glide.p300t.C4021e;
import com.bumptech.glide.p300t.C4029j;
import com.bumptech.glide.p300t.p301l.AbstractC4041c;
import com.bumptech.glide.p300t.p301l.C4032a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import p006b.p028g.p037k.AbstractC1086e;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.load.o.l */
/* loaded from: classes.dex */
public class C3713l<R> implements RunnableC3689h.AbstractC3691b<R>, C4032a.AbstractC4038f {

    /* renamed from: a */
    private static final C3716c f14490a = new C3716c();

    /* renamed from: b */
    final C3718e f14491b;

    /* renamed from: c */
    private final AbstractC4041c f14492c;

    /* renamed from: d */
    private final C3722p.AbstractC3723a f14493d;

    /* renamed from: e */
    private final AbstractC1086e<C3713l<?>> f14494e;

    /* renamed from: f */
    private final C3716c f14495f;

    /* renamed from: g */
    private final AbstractC3719m f14496g;

    /* renamed from: h */
    private final ExecutorServiceC3674a f14497h;

    /* renamed from: i */
    private final ExecutorServiceC3674a f14498i;

    /* renamed from: j */
    private final ExecutorServiceC3674a f14499j;

    /* renamed from: k */
    private final ExecutorServiceC3674a f14500k;

    /* renamed from: l */
    private final AtomicInteger f14501l;

    /* renamed from: m */
    private AbstractC3610g f14502m;

    /* renamed from: n */
    private boolean f14503n;

    /* renamed from: o */
    private boolean f14504o;

    /* renamed from: p */
    private boolean f14505p;

    /* renamed from: q */
    private boolean f14506q;

    /* renamed from: r */
    private AbstractC3731v<?> f14507r;

    /* renamed from: s */
    EnumC3568a f14508s;

    /* renamed from: t */
    private boolean f14509t;

    /* renamed from: u */
    C3724q f14510u;

    /* renamed from: v */
    private boolean f14511v;

    /* renamed from: w */
    C3722p<?> f14512w;

    /* renamed from: x */
    private RunnableC3689h<R> f14513x;

    /* renamed from: y */
    private volatile boolean f14514y;

    /* renamed from: z */
    private boolean f14515z;

    /* renamed from: com.bumptech.glide.load.o.l$a */
    /* loaded from: classes.dex */
    public class RunnableC3714a implements Runnable {

        /* renamed from: a */
        private final AbstractC3986g f14516a;

        RunnableC3714a(AbstractC3986g abstractC3986g) {
            C3713l.this = r1;
            this.f14516a = abstractC3986g;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f14516a.mo13988g()) {
                synchronized (C3713l.this) {
                    if (C3713l.this.f14491b.m14601c(this.f14516a)) {
                        C3713l.this.m14617f(this.f14516a);
                    }
                    C3713l.this.m14614i();
                }
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.o.l$b */
    /* loaded from: classes.dex */
    public class RunnableC3715b implements Runnable {

        /* renamed from: a */
        private final AbstractC3986g f14518a;

        RunnableC3715b(AbstractC3986g abstractC3986g) {
            C3713l.this = r1;
            this.f14518a = abstractC3986g;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f14518a.mo13988g()) {
                synchronized (C3713l.this) {
                    if (C3713l.this.f14491b.m14601c(this.f14518a)) {
                        C3713l.this.f14512w.m14594a();
                        C3713l.this.m14616g(this.f14518a);
                        C3713l.this.m14605r(this.f14518a);
                    }
                    C3713l.this.m14614i();
                }
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.o.l$c */
    /* loaded from: classes.dex */
    public static class C3716c {
        C3716c() {
        }

        /* renamed from: a */
        public <R> C3722p<R> m14603a(AbstractC3731v<R> abstractC3731v, boolean z, AbstractC3610g abstractC3610g, C3722p.AbstractC3723a abstractC3723a) {
            return new C3722p<>(abstractC3731v, z, true, abstractC3610g, abstractC3723a);
        }
    }

    /* renamed from: com.bumptech.glide.load.o.l$d */
    /* loaded from: classes.dex */
    public static final class C3717d {

        /* renamed from: a */
        final AbstractC3986g f14520a;

        /* renamed from: b */
        final Executor f14521b;

        C3717d(AbstractC3986g abstractC3986g, Executor executor) {
            this.f14520a = abstractC3986g;
            this.f14521b = executor;
        }

        public boolean equals(Object obj) {
            if (obj instanceof C3717d) {
                return this.f14520a.equals(((C3717d) obj).f14520a);
            }
            return false;
        }

        public int hashCode() {
            return this.f14520a.hashCode();
        }
    }

    /* renamed from: com.bumptech.glide.load.o.l$e */
    /* loaded from: classes.dex */
    public static final class C3718e implements Iterable<C3717d> {

        /* renamed from: a */
        private final List<C3717d> f14522a;

        C3718e() {
            this(new ArrayList(2));
        }

        C3718e(List<C3717d> list) {
            this.f14522a = list;
        }

        /* renamed from: e */
        private static C3717d m14599e(AbstractC3986g abstractC3986g) {
            return new C3717d(abstractC3986g, C4021e.m13891a());
        }

        /* renamed from: b */
        void m14602b(AbstractC3986g abstractC3986g, Executor executor) {
            this.f14522a.add(new C3717d(abstractC3986g, executor));
        }

        /* renamed from: c */
        boolean m14601c(AbstractC3986g abstractC3986g) {
            return this.f14522a.contains(m14599e(abstractC3986g));
        }

        void clear() {
            this.f14522a.clear();
        }

        /* renamed from: d */
        C3718e m14600d() {
            return new C3718e(new ArrayList(this.f14522a));
        }

        /* renamed from: f */
        void m14598f(AbstractC3986g abstractC3986g) {
            this.f14522a.remove(m14599e(abstractC3986g));
        }

        boolean isEmpty() {
            return this.f14522a.isEmpty();
        }

        @Override // java.lang.Iterable
        public Iterator<C3717d> iterator() {
            return this.f14522a.iterator();
        }

        int size() {
            return this.f14522a.size();
        }
    }

    public C3713l(ExecutorServiceC3674a executorServiceC3674a, ExecutorServiceC3674a executorServiceC3674a2, ExecutorServiceC3674a executorServiceC3674a3, ExecutorServiceC3674a executorServiceC3674a4, AbstractC3719m abstractC3719m, C3722p.AbstractC3723a abstractC3723a, AbstractC1086e<C3713l<?>> abstractC1086e) {
        this(executorServiceC3674a, executorServiceC3674a2, executorServiceC3674a3, executorServiceC3674a4, abstractC3719m, abstractC3723a, abstractC1086e, f14490a);
    }

    C3713l(ExecutorServiceC3674a executorServiceC3674a, ExecutorServiceC3674a executorServiceC3674a2, ExecutorServiceC3674a executorServiceC3674a3, ExecutorServiceC3674a executorServiceC3674a4, AbstractC3719m abstractC3719m, C3722p.AbstractC3723a abstractC3723a, AbstractC1086e<C3713l<?>> abstractC1086e, C3716c c3716c) {
        this.f14491b = new C3718e();
        this.f14492c = AbstractC4041c.m13831a();
        this.f14501l = new AtomicInteger();
        this.f14497h = executorServiceC3674a;
        this.f14498i = executorServiceC3674a2;
        this.f14499j = executorServiceC3674a3;
        this.f14500k = executorServiceC3674a4;
        this.f14496g = abstractC3719m;
        this.f14493d = abstractC3723a;
        this.f14494e = abstractC1086e;
        this.f14495f = c3716c;
    }

    /* renamed from: j */
    private ExecutorServiceC3674a m14613j() {
        return this.f14504o ? this.f14499j : this.f14505p ? this.f14500k : this.f14498i;
    }

    /* renamed from: m */
    private boolean m14610m() {
        return this.f14511v || this.f14509t || this.f14514y;
    }

    /* renamed from: q */
    private synchronized void m14606q() {
        if (this.f14502m == null) {
            throw new IllegalArgumentException();
        }
        this.f14491b.clear();
        this.f14502m = null;
        this.f14512w = null;
        this.f14507r = null;
        this.f14511v = false;
        this.f14514y = false;
        this.f14509t = false;
        this.f14515z = false;
        this.f14513x.m14659v(false);
        this.f14513x = null;
        this.f14510u = null;
        this.f14508s = null;
        this.f14494e.mo13839a(this);
    }

    @Override // com.bumptech.glide.load.p279o.RunnableC3689h.AbstractC3691b
    /* renamed from: a */
    public void mo14621a(C3724q c3724q) {
        synchronized (this) {
            this.f14510u = c3724q;
        }
        m14609n();
    }

    @Override // com.bumptech.glide.p300t.p301l.C4032a.AbstractC4038f
    /* renamed from: b */
    public AbstractC4041c mo13837b() {
        return this.f14492c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bumptech.glide.load.p279o.RunnableC3689h.AbstractC3691b
    /* renamed from: c */
    public void mo14620c(AbstractC3731v<R> abstractC3731v, EnumC3568a enumC3568a, boolean z) {
        synchronized (this) {
            this.f14507r = abstractC3731v;
            this.f14508s = enumC3568a;
            this.f14515z = z;
        }
        m14608o();
    }

    @Override // com.bumptech.glide.load.p279o.RunnableC3689h.AbstractC3691b
    /* renamed from: d */
    public void mo14619d(RunnableC3689h<?> runnableC3689h) {
        m14613j().execute(runnableC3689h);
    }

    /* renamed from: e */
    public synchronized void m14618e(AbstractC3986g abstractC3986g, Executor executor) {
        Runnable runnableC3714a;
        this.f14492c.mo13829c();
        this.f14491b.m14602b(abstractC3986g, executor);
        boolean z = true;
        if (this.f14509t) {
            m14612k(1);
            runnableC3714a = new RunnableC3715b(abstractC3986g);
        } else if (this.f14511v) {
            m14612k(1);
            runnableC3714a = new RunnableC3714a(abstractC3986g);
        } else {
            if (this.f14514y) {
                z = false;
            }
            C4029j.m13875a(z, "Cannot add callbacks to a cancelled EngineJob");
        }
        executor.execute(runnableC3714a);
    }

    /* renamed from: f */
    void m14617f(AbstractC3986g abstractC3986g) {
        try {
            abstractC3986g.mo13990a(this.f14510u);
        } catch (Throwable th) {
            throw new C3650b(th);
        }
    }

    /* renamed from: g */
    void m14616g(AbstractC3986g abstractC3986g) {
        try {
            abstractC3986g.mo13989c(this.f14512w, this.f14508s, this.f14515z);
        } catch (Throwable th) {
            throw new C3650b(th);
        }
    }

    /* renamed from: h */
    void m14615h() {
        if (m14610m()) {
            return;
        }
        this.f14514y = true;
        this.f14513x.cancel();
        this.f14496g.mo14596c(this, this.f14502m);
    }

    /* renamed from: i */
    void m14614i() {
        C3722p<?> c3722p;
        synchronized (this) {
            this.f14492c.mo13829c();
            C4029j.m13875a(m14610m(), "Not yet complete!");
            int decrementAndGet = this.f14501l.decrementAndGet();
            C4029j.m13875a(decrementAndGet >= 0, "Can't decrement below 0");
            if (decrementAndGet == 0) {
                c3722p = this.f14512w;
                m14606q();
            } else {
                c3722p = null;
            }
        }
        if (c3722p != null) {
            c3722p.m14591e();
        }
    }

    /* renamed from: k */
    synchronized void m14612k(int i) {
        C3722p<?> c3722p;
        C4029j.m13875a(m14610m(), "Not yet complete!");
        if (this.f14501l.getAndAdd(i) == 0 && (c3722p = this.f14512w) != null) {
            c3722p.m14594a();
        }
    }

    /* renamed from: l */
    public synchronized C3713l<R> m14611l(AbstractC3610g abstractC3610g, boolean z, boolean z2, boolean z3, boolean z4) {
        this.f14502m = abstractC3610g;
        this.f14503n = z;
        this.f14504o = z2;
        this.f14505p = z3;
        this.f14506q = z4;
        return this;
    }

    /* renamed from: n */
    void m14609n() {
        synchronized (this) {
            this.f14492c.mo13829c();
            if (this.f14514y) {
                m14606q();
            } else if (this.f14491b.isEmpty()) {
                throw new IllegalStateException("Received an exception without any callbacks to notify");
            } else {
                if (this.f14511v) {
                    throw new IllegalStateException("Already failed once");
                }
                this.f14511v = true;
                AbstractC3610g abstractC3610g = this.f14502m;
                C3718e m14600d = this.f14491b.m14600d();
                m14612k(m14600d.size() + 1);
                this.f14496g.mo14597b(this, abstractC3610g, null);
                Iterator<C3717d> it = m14600d.iterator();
                while (it.hasNext()) {
                    C3717d next = it.next();
                    next.f14521b.execute(new RunnableC3714a(next.f14520a));
                }
                m14614i();
            }
        }
    }

    /* renamed from: o */
    void m14608o() {
        synchronized (this) {
            this.f14492c.mo13829c();
            if (this.f14514y) {
                this.f14507r.recycle();
                m14606q();
            } else if (this.f14491b.isEmpty()) {
                throw new IllegalStateException("Received a resource without any callbacks to notify");
            } else {
                if (this.f14509t) {
                    throw new IllegalStateException("Already have resource");
                }
                this.f14512w = this.f14495f.m14603a(this.f14507r, this.f14503n, this.f14502m, this.f14493d);
                this.f14509t = true;
                C3718e m14600d = this.f14491b.m14600d();
                m14612k(m14600d.size() + 1);
                this.f14496g.mo14597b(this, this.f14502m, this.f14512w);
                Iterator<C3717d> it = m14600d.iterator();
                while (it.hasNext()) {
                    C3717d next = it.next();
                    next.f14521b.execute(new RunnableC3715b(next.f14520a));
                }
                m14614i();
            }
        }
    }

    /* renamed from: p */
    public boolean m14607p() {
        return this.f14506q;
    }

    /* renamed from: r */
    public synchronized void m14605r(AbstractC3986g abstractC3986g) {
        boolean z;
        this.f14492c.mo13829c();
        this.f14491b.m14598f(abstractC3986g);
        if (this.f14491b.isEmpty()) {
            m14615h();
            if (!this.f14509t && !this.f14511v) {
                z = false;
                if (z && this.f14501l.get() == 0) {
                    m14606q();
                }
            }
            z = true;
            if (z) {
                m14606q();
            }
        }
    }

    /* renamed from: s */
    public synchronized void m14604s(RunnableC3689h<R> runnableC3689h) {
        this.f14513x = runnableC3689h;
        (runnableC3689h.m14677B() ? this.f14497h : m14613j()).execute(runnableC3689h);
    }
}
