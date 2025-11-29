package com.bumptech.glide.load.p274o;

import android.util.Log;
import com.bumptech.glide.C3444e;
import com.bumptech.glide.EnumC3448h;
import com.bumptech.glide.load.AbstractC3537g;
import com.bumptech.glide.load.AbstractC3546n;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.EnumC3495a;
import com.bumptech.glide.load.p274o.C3649p;
import com.bumptech.glide.load.p274o.RunnableC3616h;
import com.bumptech.glide.load.p274o.p276b0.AbstractC3578a;
import com.bumptech.glide.load.p274o.p276b0.AbstractC3591h;
import com.bumptech.glide.load.p274o.p276b0.C3581b;
import com.bumptech.glide.load.p274o.p277c0.ExecutorServiceC3601a;
import com.bumptech.glide.p291r.AbstractC3913g;
import com.bumptech.glide.p295t.C3951f;
import com.bumptech.glide.p295t.C3956j;
import com.bumptech.glide.p295t.p296l.C3959a;
import java.util.Map;
import java.util.concurrent.Executor;
import p006b.p028g.p037k.AbstractC1078e;

/* renamed from: com.bumptech.glide.load.o.k */
/* loaded from: classes.dex */
public class C3633k implements AbstractC3646m, AbstractC3591h.AbstractC3592a, C3649p.AbstractC3650a {

    /* renamed from: a */
    private static final boolean f14291a = Log.isLoggable("Engine", 2);

    /* renamed from: b */
    private final C3654s f14292b;

    /* renamed from: c */
    private final C3648o f14293c;

    /* renamed from: d */
    private final AbstractC3591h f14294d;

    /* renamed from: e */
    private final C3636b f14295e;

    /* renamed from: f */
    private final C3661y f14296f;

    /* renamed from: g */
    private final C3638c f14297g;

    /* renamed from: h */
    private final C3634a f14298h;

    /* renamed from: i */
    private final C3547a f14299i;

    /* renamed from: com.bumptech.glide.load.o.k$a */
    /* loaded from: classes.dex */
    public static class C3634a {

        /* renamed from: a */
        final RunnableC3616h.AbstractC3621e f14300a;

        /* renamed from: b */
        final AbstractC1078e<RunnableC3616h<?>> f14301b = C3959a.m12933d(150, new C3635a());

        /* renamed from: c */
        private int f14302c;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.bumptech.glide.load.o.k$a$a */
        /* loaded from: classes.dex */
        public class C3635a implements C3959a.AbstractC3963d<RunnableC3616h<?>> {
            C3635a() {
                C3634a.this = r1;
            }

            @Override // com.bumptech.glide.p295t.p296l.C3959a.AbstractC3963d
            /* renamed from: a */
            public RunnableC3616h<?> create() {
                C3634a c3634a = C3634a.this;
                return new RunnableC3616h<>(c3634a.f14300a, c3634a.f14301b);
            }
        }

        C3634a(RunnableC3616h.AbstractC3621e abstractC3621e) {
            this.f14300a = abstractC3621e;
        }

        /* renamed from: a */
        <R> RunnableC3616h<R> m13716a(C3444e c3444e, Object obj, C3647n c3647n, AbstractC3537g abstractC3537g, int i, int i2, Class<?> cls, Class<R> cls2, EnumC3448h enumC3448h, AbstractC3627j abstractC3627j, Map<Class<?>, AbstractC3546n<?>> map, boolean z, boolean z2, boolean z3, C3542j c3542j, RunnableC3616h.AbstractC3618b<R> abstractC3618b) {
            RunnableC3616h runnableC3616h = (RunnableC3616h) C3956j.m12961d(this.f14301b.mo12927b());
            int i3 = this.f14302c;
            this.f14302c = i3 + 1;
            return runnableC3616h.m13757m(c3444e, obj, c3647n, abstractC3537g, i, i2, cls, cls2, enumC3448h, abstractC3627j, map, z, z2, z3, c3542j, abstractC3618b, i3);
        }
    }

    /* renamed from: com.bumptech.glide.load.o.k$b */
    /* loaded from: classes.dex */
    public static class C3636b {

        /* renamed from: a */
        final ExecutorServiceC3601a f14304a;

        /* renamed from: b */
        final ExecutorServiceC3601a f14305b;

        /* renamed from: c */
        final ExecutorServiceC3601a f14306c;

        /* renamed from: d */
        final ExecutorServiceC3601a f14307d;

        /* renamed from: e */
        final AbstractC3646m f14308e;

        /* renamed from: f */
        final C3649p.AbstractC3650a f14309f;

        /* renamed from: g */
        final AbstractC1078e<C3640l<?>> f14310g = C3959a.m12933d(150, new C3637a());

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.bumptech.glide.load.o.k$b$a */
        /* loaded from: classes.dex */
        public class C3637a implements C3959a.AbstractC3963d<C3640l<?>> {
            C3637a() {
                C3636b.this = r1;
            }

            @Override // com.bumptech.glide.p295t.p296l.C3959a.AbstractC3963d
            /* renamed from: a */
            public C3640l<?> create() {
                C3636b c3636b = C3636b.this;
                return new C3640l<>(c3636b.f14304a, c3636b.f14305b, c3636b.f14306c, c3636b.f14307d, c3636b.f14308e, c3636b.f14309f, c3636b.f14310g);
            }
        }

        C3636b(ExecutorServiceC3601a executorServiceC3601a, ExecutorServiceC3601a executorServiceC3601a2, ExecutorServiceC3601a executorServiceC3601a3, ExecutorServiceC3601a executorServiceC3601a4, AbstractC3646m abstractC3646m, C3649p.AbstractC3650a abstractC3650a) {
            this.f14304a = executorServiceC3601a;
            this.f14305b = executorServiceC3601a2;
            this.f14306c = executorServiceC3601a3;
            this.f14307d = executorServiceC3601a4;
            this.f14308e = abstractC3646m;
            this.f14309f = abstractC3650a;
        }

        /* renamed from: a */
        <R> C3640l<R> m13714a(AbstractC3537g abstractC3537g, boolean z, boolean z2, boolean z3, boolean z4) {
            return ((C3640l) C3956j.m12961d(this.f14310g.mo12927b())).m13700l(abstractC3537g, z, z2, z3, z4);
        }
    }

    /* renamed from: com.bumptech.glide.load.o.k$c */
    /* loaded from: classes.dex */
    public static class C3638c implements RunnableC3616h.AbstractC3621e {

        /* renamed from: a */
        private final AbstractC3578a.AbstractC3579a f14312a;

        /* renamed from: b */
        private volatile AbstractC3578a f14313b;

        C3638c(AbstractC3578a.AbstractC3579a abstractC3579a) {
            this.f14312a = abstractC3579a;
        }

        @Override // com.bumptech.glide.load.p274o.RunnableC3616h.AbstractC3621e
        /* renamed from: a */
        public AbstractC3578a mo13712a() {
            if (this.f14313b == null) {
                synchronized (this) {
                    if (this.f14313b == null) {
                        this.f14313b = this.f14312a.mo13834a();
                    }
                    if (this.f14313b == null) {
                        this.f14313b = new C3581b();
                    }
                }
            }
            return this.f14313b;
        }
    }

    /* renamed from: com.bumptech.glide.load.o.k$d */
    /* loaded from: classes.dex */
    public class C3639d {

        /* renamed from: a */
        private final C3640l<?> f14314a;

        /* renamed from: b */
        private final AbstractC3913g f14315b;

        C3639d(AbstractC3913g abstractC3913g, C3640l<?> c3640l) {
            C3633k.this = r1;
            this.f14315b = abstractC3913g;
            this.f14314a = c3640l;
        }

        /* renamed from: a */
        public void m13711a() {
            synchronized (C3633k.this) {
                this.f14314a.m13694r(this.f14315b);
            }
        }
    }

    C3633k(AbstractC3591h abstractC3591h, AbstractC3578a.AbstractC3579a abstractC3579a, ExecutorServiceC3601a executorServiceC3601a, ExecutorServiceC3601a executorServiceC3601a2, ExecutorServiceC3601a executorServiceC3601a3, ExecutorServiceC3601a executorServiceC3601a4, C3654s c3654s, C3648o c3648o, C3547a c3547a, C3636b c3636b, C3634a c3634a, C3661y c3661y, boolean z) {
        this.f14294d = abstractC3591h;
        C3638c c3638c = new C3638c(abstractC3579a);
        this.f14297g = c3638c;
        C3547a c3547a2 = c3547a == null ? new C3547a(z) : c3547a;
        this.f14299i = c3547a2;
        c3547a2.m13917f(this);
        this.f14293c = c3648o == null ? new C3648o() : c3648o;
        this.f14292b = c3654s == null ? new C3654s() : c3654s;
        this.f14295e = c3636b == null ? new C3636b(executorServiceC3601a, executorServiceC3601a2, executorServiceC3601a3, executorServiceC3601a4, this, this) : c3636b;
        this.f14298h = c3634a == null ? new C3634a(c3638c) : c3634a;
        this.f14296f = c3661y == null ? new C3661y() : c3661y;
        abstractC3591h.mo13821e(this);
    }

    public C3633k(AbstractC3591h abstractC3591h, AbstractC3578a.AbstractC3579a abstractC3579a, ExecutorServiceC3601a executorServiceC3601a, ExecutorServiceC3601a executorServiceC3601a2, ExecutorServiceC3601a executorServiceC3601a3, ExecutorServiceC3601a executorServiceC3601a4, boolean z) {
        this(abstractC3591h, abstractC3579a, executorServiceC3601a, executorServiceC3601a2, executorServiceC3601a3, executorServiceC3601a4, null, null, null, null, null, null, z);
    }

    /* renamed from: f */
    private C3649p<?> m13724f(AbstractC3537g abstractC3537g) {
        AbstractC3658v<?> mo13822d = this.f14294d.mo13822d(abstractC3537g);
        if (mo13822d == null) {
            return null;
        }
        return mo13822d instanceof C3649p ? (C3649p) mo13822d : new C3649p<>(mo13822d, true, true, abstractC3537g, this);
    }

    /* renamed from: h */
    private C3649p<?> m13722h(AbstractC3537g abstractC3537g) {
        C3649p<?> m13918e = this.f14299i.m13918e(abstractC3537g);
        if (m13918e != null) {
            m13918e.m13683a();
        }
        return m13918e;
    }

    /* renamed from: i */
    private C3649p<?> m13721i(AbstractC3537g abstractC3537g) {
        C3649p<?> m13724f = m13724f(abstractC3537g);
        if (m13724f != null) {
            m13724f.m13683a();
            this.f14299i.m13922a(abstractC3537g, m13724f);
        }
        return m13724f;
    }

    /* renamed from: j */
    private C3649p<?> m13720j(C3647n c3647n, boolean z, long j) {
        if (!z) {
            return null;
        }
        C3649p<?> m13722h = m13722h(c3647n);
        if (m13722h != null) {
            if (f14291a) {
                m13719k("Loaded resource from active resources", j, c3647n);
            }
            return m13722h;
        }
        C3649p<?> m13721i = m13721i(c3647n);
        if (m13721i == null) {
            return null;
        }
        if (f14291a) {
            m13719k("Loaded resource from cache", j, c3647n);
        }
        return m13721i;
    }

    /* renamed from: k */
    private static void m13719k(String str, long j, AbstractC3537g abstractC3537g) {
        Log.v("Engine", str + " in " + C3951f.m12978a(j) + "ms, key: " + abstractC3537g);
    }

    /* renamed from: m */
    private <R> C3639d m13717m(C3444e c3444e, Object obj, AbstractC3537g abstractC3537g, int i, int i2, Class<?> cls, Class<R> cls2, EnumC3448h enumC3448h, AbstractC3627j abstractC3627j, Map<Class<?>, AbstractC3546n<?>> map, boolean z, boolean z2, C3542j c3542j, boolean z3, boolean z4, boolean z5, boolean z6, AbstractC3913g abstractC3913g, Executor executor, C3647n c3647n, long j) {
        C3640l<?> m13666a = this.f14292b.m13666a(c3647n, z6);
        if (m13666a != null) {
            m13666a.m13707e(abstractC3913g, executor);
            if (f14291a) {
                m13719k("Added to existing load", j, c3647n);
            }
            return new C3639d(abstractC3913g, m13666a);
        }
        C3640l<R> m13714a = this.f14295e.m13714a(c3647n, z3, z4, z5, z6);
        RunnableC3616h<R> m13716a = this.f14298h.m13716a(c3444e, obj, c3647n, abstractC3537g, i, i2, cls, cls2, enumC3448h, abstractC3627j, map, z, z2, z6, c3542j, m13714a);
        this.f14292b.m13664c(c3647n, m13714a);
        m13714a.m13707e(abstractC3913g, executor);
        m13714a.m13693s(m13716a);
        if (f14291a) {
            m13719k("Started new load", j, c3647n);
        }
        return new C3639d(abstractC3913g, m13714a);
    }

    @Override // com.bumptech.glide.load.p274o.p276b0.AbstractC3591h.AbstractC3592a
    /* renamed from: a */
    public void mo13726a(AbstractC3658v<?> abstractC3658v) {
        this.f14296f.m13653a(abstractC3658v, true);
    }

    @Override // com.bumptech.glide.load.p274o.AbstractC3646m
    /* renamed from: b */
    public synchronized void mo13686b(C3640l<?> c3640l, AbstractC3537g abstractC3537g, C3649p<?> c3649p) {
        if (c3649p != null) {
            if (c3649p.m13681d()) {
                this.f14299i.m13922a(abstractC3537g, c3649p);
            }
        }
        this.f14292b.m13663d(abstractC3537g, c3640l);
    }

    @Override // com.bumptech.glide.load.p274o.AbstractC3646m
    /* renamed from: c */
    public synchronized void mo13685c(C3640l<?> c3640l, AbstractC3537g abstractC3537g) {
        this.f14292b.m13663d(abstractC3537g, c3640l);
    }

    @Override // com.bumptech.glide.load.p274o.C3649p.AbstractC3650a
    /* renamed from: d */
    public void mo13679d(AbstractC3537g abstractC3537g, C3649p<?> c3649p) {
        this.f14299i.m13919d(abstractC3537g);
        if (c3649p.m13681d()) {
            this.f14294d.mo13823c(abstractC3537g, c3649p);
        } else {
            this.f14296f.m13653a(c3649p, false);
        }
    }

    /* renamed from: e */
    public void m13725e() {
        this.f14297g.mo13712a().clear();
    }

    /* renamed from: g */
    public <R> C3639d m13723g(C3444e c3444e, Object obj, AbstractC3537g abstractC3537g, int i, int i2, Class<?> cls, Class<R> cls2, EnumC3448h enumC3448h, AbstractC3627j abstractC3627j, Map<Class<?>, AbstractC3546n<?>> map, boolean z, boolean z2, C3542j c3542j, boolean z3, boolean z4, boolean z5, boolean z6, AbstractC3913g abstractC3913g, Executor executor) {
        long m12977b = f14291a ? C3951f.m12977b() : 0L;
        C3647n m13684a = this.f14293c.m13684a(obj, abstractC3537g, i, i2, map, cls, cls2, c3542j);
        synchronized (this) {
            C3649p<?> m13720j = m13720j(m13684a, z3, m12977b);
            if (m13720j == null) {
                return m13717m(c3444e, obj, abstractC3537g, i, i2, cls, cls2, enumC3448h, abstractC3627j, map, z, z2, c3542j, z3, z4, z5, z6, abstractC3913g, executor, m13684a, m12977b);
            }
            abstractC3913g.mo13078c(m13720j, EnumC3495a.MEMORY_CACHE, false);
            return null;
        }
    }

    /* renamed from: l */
    public void m13718l(AbstractC3658v<?> abstractC3658v) {
        if (abstractC3658v instanceof C3649p) {
            ((C3649p) abstractC3658v).m13680e();
            return;
        }
        throw new IllegalArgumentException("Cannot release anything but an EngineResource");
    }
}
