package com.bumptech.glide.load.p275o;

import android.util.Log;
import com.bumptech.glide.C3426e;
import com.bumptech.glide.EnumC3430h;
import com.bumptech.glide.load.AbstractC3519g;
import com.bumptech.glide.load.AbstractC3528n;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.EnumC3477a;
import com.bumptech.glide.load.p275o.C3631p;
import com.bumptech.glide.load.p275o.RunnableC3598h;
import com.bumptech.glide.load.p275o.p277b0.AbstractC3560a;
import com.bumptech.glide.load.p275o.p277b0.AbstractC3573h;
import com.bumptech.glide.load.p275o.p277b0.C3563b;
import com.bumptech.glide.load.p275o.p278c0.ExecutorServiceC3583a;
import com.bumptech.glide.p292r.AbstractC3895g;
import com.bumptech.glide.p296t.C3933f;
import com.bumptech.glide.p296t.C3938j;
import com.bumptech.glide.p296t.p297l.C3941a;
import java.util.Map;
import java.util.concurrent.Executor;
import p006b.p028g.p037k.AbstractC1060e;

/* renamed from: com.bumptech.glide.load.o.k */
/* loaded from: classes.dex */
public class C3615k implements AbstractC3628m, AbstractC3573h.AbstractC3574a, C3631p.AbstractC3632a {

    /* renamed from: a */
    private static final boolean f14285a = Log.isLoggable("Engine", 2);

    /* renamed from: b */
    private final C3636s f14286b;

    /* renamed from: c */
    private final C3630o f14287c;

    /* renamed from: d */
    private final AbstractC3573h f14288d;

    /* renamed from: e */
    private final C3618b f14289e;

    /* renamed from: f */
    private final C3643y f14290f;

    /* renamed from: g */
    private final C3620c f14291g;

    /* renamed from: h */
    private final C3616a f14292h;

    /* renamed from: i */
    private final C3529a f14293i;

    /* renamed from: com.bumptech.glide.load.o.k$a */
    /* loaded from: classes.dex */
    public static class C3616a {

        /* renamed from: a */
        final RunnableC3598h.AbstractC3603e f14294a;

        /* renamed from: b */
        final AbstractC1060e<RunnableC3598h<?>> f14295b = C3941a.m17467d(150, new C3617a());

        /* renamed from: c */
        private int f14296c;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.bumptech.glide.load.o.k$a$a */
        /* loaded from: classes.dex */
        public class C3617a implements C3941a.AbstractC3945d<RunnableC3598h<?>> {
            C3617a() {
                C3616a.this = r1;
            }

            @Override // com.bumptech.glide.p296t.p297l.C3941a.AbstractC3945d
            /* renamed from: a */
            public RunnableC3598h<?> create() {
                C3616a c3616a = C3616a.this;
                return new RunnableC3598h<>(c3616a.f14294a, c3616a.f14295b);
            }
        }

        C3616a(RunnableC3598h.AbstractC3603e abstractC3603e) {
            this.f14294a = abstractC3603e;
        }

        /* renamed from: a */
        <R> RunnableC3598h<R> mo13191a(C3426e c3426e, Object obj, C3629n c3629n, AbstractC3519g abstractC3519g, int i, int i2, Class<?> cls, Class<R> cls2, EnumC3430h enumC3430h, AbstractC3609j abstractC3609j, Map<Class<?>, AbstractC3528n<?>> map, boolean z, boolean z2, boolean z3, C3524j c3524j, RunnableC3598h.AbstractC3600b<R> abstractC3600b) {
            RunnableC3598h runnableC3598h = (RunnableC3598h) C3938j.m17439d(this.f14295b.mo5915b());
            int i3 = this.f14296c;
            this.f14296c = i3 + 1;
            return runnableC3598h.mo13162m(c3426e, obj, c3629n, abstractC3519g, i, i2, cls, cls2, enumC3430h, abstractC3609j, map, z, z2, z3, c3524j, abstractC3600b, i3);
        }
    }

    /* renamed from: com.bumptech.glide.load.o.k$b */
    /* loaded from: classes.dex */
    public static class C3618b {

        /* renamed from: a */
        final ExecutorServiceC3583a f14298a;

        /* renamed from: b */
        final ExecutorServiceC3583a f14299b;

        /* renamed from: c */
        final ExecutorServiceC3583a f14300c;

        /* renamed from: d */
        final ExecutorServiceC3583a f14301d;

        /* renamed from: e */
        final AbstractC3628m f14302e;

        /* renamed from: f */
        final C3631p.AbstractC3632a f14303f;

        /* renamed from: g */
        final AbstractC1060e<C3622l<?>> f14304g = C3941a.m17467d(150, new C3619a());

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.bumptech.glide.load.o.k$b$a */
        /* loaded from: classes.dex */
        public class C3619a implements C3941a.AbstractC3945d<C3622l<?>> {
            C3619a() {
                C3618b.this = r1;
            }

            @Override // com.bumptech.glide.p296t.p297l.C3941a.AbstractC3945d
            /* renamed from: a */
            public C3622l<?> create() {
                C3618b c3618b = C3618b.this;
                return new C3622l<>(c3618b.f14298a, c3618b.f14299b, c3618b.f14300c, c3618b.f14301d, c3618b.f14302e, c3618b.f14303f, c3618b.f14304g);
            }
        }

        C3618b(ExecutorServiceC3583a executorServiceC3583a, ExecutorServiceC3583a executorServiceC3583a2, ExecutorServiceC3583a executorServiceC3583a3, ExecutorServiceC3583a executorServiceC3583a4, AbstractC3628m abstractC3628m, C3631p.AbstractC3632a abstractC3632a) {
            this.f14298a = executorServiceC3583a;
            this.f14299b = executorServiceC3583a2;
            this.f14300c = executorServiceC3583a3;
            this.f14301d = executorServiceC3583a4;
            this.f14302e = abstractC3628m;
            this.f14303f = abstractC3632a;
        }

        /* renamed from: a */
        <R> C3622l<R> mo13193a(AbstractC3519g abstractC3519g, boolean z, boolean z2, boolean z3, boolean z4) {
            return ((C3622l) C3938j.m17439d(this.f14304g.mo5915b())).mo13202l(abstractC3519g, z, z2, z3, z4);
        }
    }

    /* renamed from: com.bumptech.glide.load.o.k$c */
    /* loaded from: classes.dex */
    public static class C3620c implements RunnableC3598h.AbstractC3603e {

        /* renamed from: a */
        private final AbstractC3560a.AbstractC3561a f14306a;

        /* renamed from: b */
        private volatile AbstractC3560a f14307b;

        C3620c(AbstractC3560a.AbstractC3561a abstractC3561a) {
            this.f14306a = abstractC3561a;
        }

        @Override // com.bumptech.glide.load.p275o.RunnableC3598h.AbstractC3603e
        /* renamed from: a */
        public AbstractC3560a mo13174a() {
            if (this.f14307b == null) {
                synchronized (this) {
                    if (this.f14307b == null) {
                        this.f14307b = this.f14306a.mo13079a();
                    }
                    if (this.f14307b == null) {
                        this.f14307b = new C3563b();
                    }
                }
            }
            return this.f14307b;
        }
    }

    /* renamed from: com.bumptech.glide.load.o.k$d */
    /* loaded from: classes.dex */
    public class C3621d {

        /* renamed from: a */
        private final C3622l<?> f14308a;

        /* renamed from: b */
        private final AbstractC3895g f14309b;

        C3621d(AbstractC3895g abstractC3895g, C3622l<?> c3622l) {
            C3615k.this = r1;
            this.f14309b = abstractC3895g;
            this.f14308a = c3622l;
        }

        /* renamed from: a */
        public void mo13195a() {
            synchronized (C3615k.this) {
                this.f14308a.mo13206r(this.f14309b);
            }
        }
    }

    C3615k(AbstractC3573h abstractC3573h, AbstractC3560a.AbstractC3561a abstractC3561a, ExecutorServiceC3583a executorServiceC3583a, ExecutorServiceC3583a executorServiceC3583a2, ExecutorServiceC3583a executorServiceC3583a3, ExecutorServiceC3583a executorServiceC3583a4, C3636s c3636s, C3630o c3630o, C3529a c3529a, C3618b c3618b, C3616a c3616a, C3643y c3643y, boolean z) {
        this.f14288d = abstractC3573h;
        C3620c c3620c = new C3620c(abstractC3561a);
        this.f14291g = c3620c;
        C3529a c3529a2 = c3529a == null ? new C3529a(z) : c3529a;
        this.f14293i = c3529a2;
        c3529a2.mo13011f(this);
        this.f14287c = c3630o == null ? new C3630o() : c3630o;
        this.f14286b = c3636s == null ? new C3636s() : c3636s;
        this.f14289e = c3618b == null ? new C3618b(executorServiceC3583a, executorServiceC3583a2, executorServiceC3583a3, executorServiceC3583a4, this, this) : c3618b;
        this.f14292h = c3616a == null ? new C3616a(c3620c) : c3616a;
        this.f14290f = c3643y == null ? new C3643y() : c3643y;
        abstractC3573h.mo13089e(this);
    }

    public C3615k(AbstractC3573h abstractC3573h, AbstractC3560a.AbstractC3561a abstractC3561a, ExecutorServiceC3583a executorServiceC3583a, ExecutorServiceC3583a executorServiceC3583a2, ExecutorServiceC3583a executorServiceC3583a3, ExecutorServiceC3583a executorServiceC3583a4, boolean z) {
        this(abstractC3573h, abstractC3561a, executorServiceC3583a, executorServiceC3583a2, executorServiceC3583a3, executorServiceC3583a4, null, null, null, null, null, null, z);
    }

    /* renamed from: f */
    private C3631p<?> m16330f(AbstractC3519g abstractC3519g) {
        AbstractC3640v<?> mo13088d = this.f14288d.mo13088d(abstractC3519g);
        if (mo13088d == null) {
            return null;
        }
        return mo13088d instanceof C3631p ? (C3631p) mo13088d : new C3631p<>(mo13088d, true, true, abstractC3519g, this);
    }

    /* renamed from: h */
    private C3631p<?> m16331h(AbstractC3519g abstractC3519g) {
        C3631p<?> mo13010e = this.f14293i.mo13010e(abstractC3519g);
        if (mo13010e != null) {
            mo13010e.mo13223a();
        }
        return mo13010e;
    }

    /* renamed from: i */
    private C3631p<?> m16332i(AbstractC3519g abstractC3519g) {
        C3631p<?> m16330f = m16330f(abstractC3519g);
        if (m16330f != null) {
            m16330f.mo13223a();
            this.f14293i.mo13006a(abstractC3519g, m16330f);
        }
        return m16330f;
    }

    /* renamed from: j */
    private C3631p<?> m16333j(C3629n c3629n, boolean z, long j) {
        if (!z) {
            return null;
        }
        C3631p<?> m16331h = m16331h(c3629n);
        if (m16331h != null) {
            if (f14285a) {
                m16334k("Loaded resource from active resources", j, c3629n);
            }
            return m16331h;
        }
        C3631p<?> m16332i = m16332i(c3629n);
        if (m16332i == null) {
            return null;
        }
        if (f14285a) {
            m16334k("Loaded resource from cache", j, c3629n);
        }
        return m16332i;
    }

    /* renamed from: k */
    private static void m16334k(String str, long j, AbstractC3519g abstractC3519g) {
        Log.v("Engine", str + " in " + C3933f.m17422a(j) + "ms, key: " + abstractC3519g);
    }

    /* renamed from: m */
    private <R> C3621d m16335m(C3426e c3426e, Object obj, AbstractC3519g abstractC3519g, int i, int i2, Class<?> cls, Class<R> cls2, EnumC3430h enumC3430h, AbstractC3609j abstractC3609j, Map<Class<?>, AbstractC3528n<?>> map, boolean z, boolean z2, C3524j c3524j, boolean z3, boolean z4, boolean z5, boolean z6, AbstractC3895g abstractC3895g, Executor executor, C3629n c3629n, long j) {
        C3622l<?> mo13242a = this.f14286b.mo13242a(c3629n, z6);
        if (mo13242a != null) {
            mo13242a.mo13196e(abstractC3895g, executor);
            if (f14285a) {
                m16334k("Added to existing load", j, c3629n);
            }
            return new C3621d(abstractC3895g, mo13242a);
        }
        C3622l<R> mo13193a = this.f14289e.mo13193a(c3629n, z3, z4, z5, z6);
        RunnableC3598h<R> mo13191a = this.f14292h.mo13191a(c3426e, obj, c3629n, abstractC3519g, i, i2, cls, cls2, enumC3430h, abstractC3609j, map, z, z2, z6, c3524j, mo13193a);
        this.f14286b.mo13243c(c3629n, mo13193a);
        mo13193a.mo13196e(abstractC3895g, executor);
        mo13193a.mo13207s(mo13191a);
        if (f14285a) {
            m16334k("Started new load", j, c3629n);
        }
        return new C3621d(abstractC3895g, mo13193a);
    }

    @Override // com.bumptech.glide.load.p275o.p277b0.AbstractC3573h.AbstractC3574a
    /* renamed from: a */
    public void mo13095a(AbstractC3640v<?> abstractC3640v) {
        this.f14290f.mo13250a(abstractC3640v, true);
    }

    @Override // com.bumptech.glide.load.p275o.AbstractC3628m
    /* renamed from: b */
    public synchronized void mo13185b(C3622l<?> c3622l, AbstractC3519g abstractC3519g, C3631p<?> c3631p) {
        if (c3631p != null) {
            if (c3631p.mo13225d()) {
                this.f14293i.mo13006a(abstractC3519g, c3631p);
            }
        }
        this.f14286b.mo13244d(abstractC3519g, c3622l);
    }

    @Override // com.bumptech.glide.load.p275o.AbstractC3628m
    /* renamed from: c */
    public synchronized void mo13186c(C3622l<?> c3622l, AbstractC3519g abstractC3519g) {
        this.f14286b.mo13244d(abstractC3519g, c3622l);
    }

    @Override // com.bumptech.glide.load.p275o.C3631p.AbstractC3632a
    /* renamed from: d */
    public void mo13187d(AbstractC3519g abstractC3519g, C3631p<?> c3631p) {
        this.f14293i.mo13009d(abstractC3519g);
        if (c3631p.mo13225d()) {
            this.f14288d.mo13087c(abstractC3519g, c3631p);
        } else {
            this.f14290f.mo13250a(c3631p, false);
        }
    }

    /* renamed from: e */
    public void mo13188e() {
        this.f14291g.mo13174a().clear();
    }

    /* renamed from: g */
    public <R> C3621d mo13189g(C3426e c3426e, Object obj, AbstractC3519g abstractC3519g, int i, int i2, Class<?> cls, Class<R> cls2, EnumC3430h enumC3430h, AbstractC3609j abstractC3609j, Map<Class<?>, AbstractC3528n<?>> map, boolean z, boolean z2, C3524j c3524j, boolean z3, boolean z4, boolean z5, boolean z6, AbstractC3895g abstractC3895g, Executor executor) {
        long m17423b = f14285a ? C3933f.m17423b() : 0L;
        C3629n mo13222a = this.f14287c.mo13222a(obj, abstractC3519g, i, i2, map, cls, cls2, c3524j);
        synchronized (this) {
            C3631p<?> m16333j = m16333j(mo13222a, z3, m17423b);
            if (m16333j == null) {
                return m16335m(c3426e, obj, abstractC3519g, i, i2, cls, cls2, enumC3430h, abstractC3609j, map, z, z2, c3524j, z3, z4, z5, z6, abstractC3895g, executor, mo13222a, m17423b);
            }
            abstractC3895g.mo13671c(m16333j, EnumC3477a.MEMORY_CACHE, false);
            return null;
        }
    }

    /* renamed from: l */
    public void mo13190l(AbstractC3640v<?> abstractC3640v) {
        if (abstractC3640v instanceof C3631p) {
            ((C3631p) abstractC3640v).mo13226e();
            return;
        }
        throw new IllegalArgumentException("Cannot release anything but an EngineResource");
    }
}
