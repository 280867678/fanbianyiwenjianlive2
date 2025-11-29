package com.bumptech.glide.load.p279o;

import android.util.Log;
import com.bumptech.glide.C3517e;
import com.bumptech.glide.EnumC3521h;
import com.bumptech.glide.load.AbstractC3610g;
import com.bumptech.glide.load.AbstractC3619n;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.EnumC3568a;
import com.bumptech.glide.load.p279o.C3722p;
import com.bumptech.glide.load.p279o.RunnableC3689h;
import com.bumptech.glide.load.p279o.p281b0.AbstractC3651a;
import com.bumptech.glide.load.p279o.p281b0.AbstractC3664h;
import com.bumptech.glide.load.p279o.p281b0.C3654b;
import com.bumptech.glide.load.p279o.p282c0.ExecutorServiceC3674a;
import com.bumptech.glide.p296r.AbstractC3986g;
import com.bumptech.glide.p300t.C4024f;
import com.bumptech.glide.p300t.C4029j;
import com.bumptech.glide.p300t.p301l.C4032a;
import java.util.Map;
import java.util.concurrent.Executor;
import p006b.p028g.p037k.AbstractC1086e;

/* renamed from: com.bumptech.glide.load.o.k */
/* loaded from: classes.dex */
public class C3706k implements AbstractC3719m, AbstractC3664h.AbstractC3665a, C3722p.AbstractC3723a {

    /* renamed from: a */
    private static final boolean f14464a = Log.isLoggable("Engine", 2);

    /* renamed from: b */
    private final C3727s f14465b;

    /* renamed from: c */
    private final C3721o f14466c;

    /* renamed from: d */
    private final AbstractC3664h f14467d;

    /* renamed from: e */
    private final C3709b f14468e;

    /* renamed from: f */
    private final C3734y f14469f;

    /* renamed from: g */
    private final C3711c f14470g;

    /* renamed from: h */
    private final C3707a f14471h;

    /* renamed from: i */
    private final C3620a f14472i;

    /* renamed from: com.bumptech.glide.load.o.k$a */
    /* loaded from: classes.dex */
    public static class C3707a {

        /* renamed from: a */
        final RunnableC3689h.AbstractC3694e f14473a;

        /* renamed from: b */
        final AbstractC1086e<RunnableC3689h<?>> f14474b = C4032a.m13844d(150, new C3708a());

        /* renamed from: c */
        private int f14475c;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.bumptech.glide.load.o.k$a$a */
        /* loaded from: classes.dex */
        public class C3708a implements C4032a.AbstractC4036d<RunnableC3689h<?>> {
            C3708a() {
                C3707a.this = r1;
            }

            @Override // com.bumptech.glide.p300t.p301l.C4032a.AbstractC4036d
            /* renamed from: a */
            public RunnableC3689h<?> create() {
                C3707a c3707a = C3707a.this;
                return new RunnableC3689h<>(c3707a.f14473a, c3707a.f14474b);
            }
        }

        C3707a(RunnableC3689h.AbstractC3694e abstractC3694e) {
            this.f14473a = abstractC3694e;
        }

        /* renamed from: a */
        <R> RunnableC3689h<R> m14627a(C3517e c3517e, Object obj, C3720n c3720n, AbstractC3610g abstractC3610g, int i, int i2, Class<?> cls, Class<R> cls2, EnumC3521h enumC3521h, AbstractC3700j abstractC3700j, Map<Class<?>, AbstractC3619n<?>> map, boolean z, boolean z2, boolean z3, C3615j c3615j, RunnableC3689h.AbstractC3691b<R> abstractC3691b) {
            RunnableC3689h runnableC3689h = (RunnableC3689h) C4029j.m13872d(this.f14474b.mo13838b());
            int i3 = this.f14475c;
            this.f14475c = i3 + 1;
            return runnableC3689h.m14668m(c3517e, obj, c3720n, abstractC3610g, i, i2, cls, cls2, enumC3521h, abstractC3700j, map, z, z2, z3, c3615j, abstractC3691b, i3);
        }
    }

    /* renamed from: com.bumptech.glide.load.o.k$b */
    /* loaded from: classes.dex */
    public static class C3709b {

        /* renamed from: a */
        final ExecutorServiceC3674a f14477a;

        /* renamed from: b */
        final ExecutorServiceC3674a f14478b;

        /* renamed from: c */
        final ExecutorServiceC3674a f14479c;

        /* renamed from: d */
        final ExecutorServiceC3674a f14480d;

        /* renamed from: e */
        final AbstractC3719m f14481e;

        /* renamed from: f */
        final C3722p.AbstractC3723a f14482f;

        /* renamed from: g */
        final AbstractC1086e<C3713l<?>> f14483g = C4032a.m13844d(150, new C3710a());

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.bumptech.glide.load.o.k$b$a */
        /* loaded from: classes.dex */
        public class C3710a implements C4032a.AbstractC4036d<C3713l<?>> {
            C3710a() {
                C3709b.this = r1;
            }

            @Override // com.bumptech.glide.p300t.p301l.C4032a.AbstractC4036d
            /* renamed from: a */
            public C3713l<?> create() {
                C3709b c3709b = C3709b.this;
                return new C3713l<>(c3709b.f14477a, c3709b.f14478b, c3709b.f14479c, c3709b.f14480d, c3709b.f14481e, c3709b.f14482f, c3709b.f14483g);
            }
        }

        C3709b(ExecutorServiceC3674a executorServiceC3674a, ExecutorServiceC3674a executorServiceC3674a2, ExecutorServiceC3674a executorServiceC3674a3, ExecutorServiceC3674a executorServiceC3674a4, AbstractC3719m abstractC3719m, C3722p.AbstractC3723a abstractC3723a) {
            this.f14477a = executorServiceC3674a;
            this.f14478b = executorServiceC3674a2;
            this.f14479c = executorServiceC3674a3;
            this.f14480d = executorServiceC3674a4;
            this.f14481e = abstractC3719m;
            this.f14482f = abstractC3723a;
        }

        /* renamed from: a */
        <R> C3713l<R> m14625a(AbstractC3610g abstractC3610g, boolean z, boolean z2, boolean z3, boolean z4) {
            return ((C3713l) C4029j.m13872d(this.f14483g.mo13838b())).m14611l(abstractC3610g, z, z2, z3, z4);
        }
    }

    /* renamed from: com.bumptech.glide.load.o.k$c */
    /* loaded from: classes.dex */
    public static class C3711c implements RunnableC3689h.AbstractC3694e {

        /* renamed from: a */
        private final AbstractC3651a.AbstractC3652a f14485a;

        /* renamed from: b */
        private volatile AbstractC3651a f14486b;

        C3711c(AbstractC3651a.AbstractC3652a abstractC3652a) {
            this.f14485a = abstractC3652a;
        }

        @Override // com.bumptech.glide.load.p279o.RunnableC3689h.AbstractC3694e
        /* renamed from: a */
        public AbstractC3651a mo14623a() {
            if (this.f14486b == null) {
                synchronized (this) {
                    if (this.f14486b == null) {
                        this.f14486b = this.f14485a.mo14745a();
                    }
                    if (this.f14486b == null) {
                        this.f14486b = new C3654b();
                    }
                }
            }
            return this.f14486b;
        }
    }

    /* renamed from: com.bumptech.glide.load.o.k$d */
    /* loaded from: classes.dex */
    public class C3712d {

        /* renamed from: a */
        private final C3713l<?> f14487a;

        /* renamed from: b */
        private final AbstractC3986g f14488b;

        C3712d(AbstractC3986g abstractC3986g, C3713l<?> c3713l) {
            C3706k.this = r1;
            this.f14488b = abstractC3986g;
            this.f14487a = c3713l;
        }

        /* renamed from: a */
        public void m14622a() {
            synchronized (C3706k.this) {
                this.f14487a.m14605r(this.f14488b);
            }
        }
    }

    C3706k(AbstractC3664h abstractC3664h, AbstractC3651a.AbstractC3652a abstractC3652a, ExecutorServiceC3674a executorServiceC3674a, ExecutorServiceC3674a executorServiceC3674a2, ExecutorServiceC3674a executorServiceC3674a3, ExecutorServiceC3674a executorServiceC3674a4, C3727s c3727s, C3721o c3721o, C3620a c3620a, C3709b c3709b, C3707a c3707a, C3734y c3734y, boolean z) {
        this.f14467d = abstractC3664h;
        C3711c c3711c = new C3711c(abstractC3652a);
        this.f14470g = c3711c;
        C3620a c3620a2 = c3620a == null ? new C3620a(z) : c3620a;
        this.f14472i = c3620a2;
        c3620a2.m14828f(this);
        this.f14466c = c3721o == null ? new C3721o() : c3721o;
        this.f14465b = c3727s == null ? new C3727s() : c3727s;
        this.f14468e = c3709b == null ? new C3709b(executorServiceC3674a, executorServiceC3674a2, executorServiceC3674a3, executorServiceC3674a4, this, this) : c3709b;
        this.f14471h = c3707a == null ? new C3707a(c3711c) : c3707a;
        this.f14469f = c3734y == null ? new C3734y() : c3734y;
        abstractC3664h.mo14732e(this);
    }

    public C3706k(AbstractC3664h abstractC3664h, AbstractC3651a.AbstractC3652a abstractC3652a, ExecutorServiceC3674a executorServiceC3674a, ExecutorServiceC3674a executorServiceC3674a2, ExecutorServiceC3674a executorServiceC3674a3, ExecutorServiceC3674a executorServiceC3674a4, boolean z) {
        this(abstractC3664h, abstractC3652a, executorServiceC3674a, executorServiceC3674a2, executorServiceC3674a3, executorServiceC3674a4, null, null, null, null, null, null, z);
    }

    /* renamed from: f */
    private C3722p<?> m14635f(AbstractC3610g abstractC3610g) {
        AbstractC3731v<?> mo14733d = this.f14467d.mo14733d(abstractC3610g);
        if (mo14733d == null) {
            return null;
        }
        return mo14733d instanceof C3722p ? (C3722p) mo14733d : new C3722p<>(mo14733d, true, true, abstractC3610g, this);
    }

    /* renamed from: h */
    private C3722p<?> m14633h(AbstractC3610g abstractC3610g) {
        C3722p<?> m14829e = this.f14472i.m14829e(abstractC3610g);
        if (m14829e != null) {
            m14829e.m14594a();
        }
        return m14829e;
    }

    /* renamed from: i */
    private C3722p<?> m14632i(AbstractC3610g abstractC3610g) {
        C3722p<?> m14635f = m14635f(abstractC3610g);
        if (m14635f != null) {
            m14635f.m14594a();
            this.f14472i.m14833a(abstractC3610g, m14635f);
        }
        return m14635f;
    }

    /* renamed from: j */
    private C3722p<?> m14631j(C3720n c3720n, boolean z, long j) {
        if (!z) {
            return null;
        }
        C3722p<?> m14633h = m14633h(c3720n);
        if (m14633h != null) {
            if (f14464a) {
                m14630k("Loaded resource from active resources", j, c3720n);
            }
            return m14633h;
        }
        C3722p<?> m14632i = m14632i(c3720n);
        if (m14632i == null) {
            return null;
        }
        if (f14464a) {
            m14630k("Loaded resource from cache", j, c3720n);
        }
        return m14632i;
    }

    /* renamed from: k */
    private static void m14630k(String str, long j, AbstractC3610g abstractC3610g) {
        Log.v("Engine", str + " in " + C4024f.m13889a(j) + "ms, key: " + abstractC3610g);
    }

    /* renamed from: m */
    private <R> C3712d m14628m(C3517e c3517e, Object obj, AbstractC3610g abstractC3610g, int i, int i2, Class<?> cls, Class<R> cls2, EnumC3521h enumC3521h, AbstractC3700j abstractC3700j, Map<Class<?>, AbstractC3619n<?>> map, boolean z, boolean z2, C3615j c3615j, boolean z3, boolean z4, boolean z5, boolean z6, AbstractC3986g abstractC3986g, Executor executor, C3720n c3720n, long j) {
        C3713l<?> m14577a = this.f14465b.m14577a(c3720n, z6);
        if (m14577a != null) {
            m14577a.m14618e(abstractC3986g, executor);
            if (f14464a) {
                m14630k("Added to existing load", j, c3720n);
            }
            return new C3712d(abstractC3986g, m14577a);
        }
        C3713l<R> m14625a = this.f14468e.m14625a(c3720n, z3, z4, z5, z6);
        RunnableC3689h<R> m14627a = this.f14471h.m14627a(c3517e, obj, c3720n, abstractC3610g, i, i2, cls, cls2, enumC3521h, abstractC3700j, map, z, z2, z6, c3615j, m14625a);
        this.f14465b.m14575c(c3720n, m14625a);
        m14625a.m14618e(abstractC3986g, executor);
        m14625a.m14604s(m14627a);
        if (f14464a) {
            m14630k("Started new load", j, c3720n);
        }
        return new C3712d(abstractC3986g, m14625a);
    }

    @Override // com.bumptech.glide.load.p279o.p281b0.AbstractC3664h.AbstractC3665a
    /* renamed from: a */
    public void mo14637a(AbstractC3731v<?> abstractC3731v) {
        this.f14469f.m14564a(abstractC3731v, true);
    }

    @Override // com.bumptech.glide.load.p279o.AbstractC3719m
    /* renamed from: b */
    public synchronized void mo14597b(C3713l<?> c3713l, AbstractC3610g abstractC3610g, C3722p<?> c3722p) {
        if (c3722p != null) {
            if (c3722p.m14592d()) {
                this.f14472i.m14833a(abstractC3610g, c3722p);
            }
        }
        this.f14465b.m14574d(abstractC3610g, c3713l);
    }

    @Override // com.bumptech.glide.load.p279o.AbstractC3719m
    /* renamed from: c */
    public synchronized void mo14596c(C3713l<?> c3713l, AbstractC3610g abstractC3610g) {
        this.f14465b.m14574d(abstractC3610g, c3713l);
    }

    @Override // com.bumptech.glide.load.p279o.C3722p.AbstractC3723a
    /* renamed from: d */
    public void mo14590d(AbstractC3610g abstractC3610g, C3722p<?> c3722p) {
        this.f14472i.m14830d(abstractC3610g);
        if (c3722p.m14592d()) {
            this.f14467d.mo14734c(abstractC3610g, c3722p);
        } else {
            this.f14469f.m14564a(c3722p, false);
        }
    }

    /* renamed from: e */
    public void m14636e() {
        this.f14470g.mo14623a().clear();
    }

    /* renamed from: g */
    public <R> C3712d m14634g(C3517e c3517e, Object obj, AbstractC3610g abstractC3610g, int i, int i2, Class<?> cls, Class<R> cls2, EnumC3521h enumC3521h, AbstractC3700j abstractC3700j, Map<Class<?>, AbstractC3619n<?>> map, boolean z, boolean z2, C3615j c3615j, boolean z3, boolean z4, boolean z5, boolean z6, AbstractC3986g abstractC3986g, Executor executor) {
        long m13888b = f14464a ? C4024f.m13888b() : 0L;
        C3720n m14595a = this.f14466c.m14595a(obj, abstractC3610g, i, i2, map, cls, cls2, c3615j);
        synchronized (this) {
            C3722p<?> m14631j = m14631j(m14595a, z3, m13888b);
            if (m14631j == null) {
                return m14628m(c3517e, obj, abstractC3610g, i, i2, cls, cls2, enumC3521h, abstractC3700j, map, z, z2, c3615j, z3, z4, z5, z6, abstractC3986g, executor, m14595a, m13888b);
            }
            abstractC3986g.mo13989c(m14631j, EnumC3568a.MEMORY_CACHE, false);
            return null;
        }
    }

    /* renamed from: l */
    public void m14629l(AbstractC3731v<?> abstractC3731v) {
        if (abstractC3731v instanceof C3722p) {
            ((C3722p) abstractC3731v).m14591e();
            return;
        }
        throw new IllegalArgumentException("Cannot release anything but an EngineResource");
    }
}
