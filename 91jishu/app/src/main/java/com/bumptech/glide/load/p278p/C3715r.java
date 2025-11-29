package com.bumptech.glide.load.p278p;

import com.bumptech.glide.C3484j;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.p278p.AbstractC3707n;
import com.bumptech.glide.p295t.C3956j;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import p006b.p028g.p037k.AbstractC1078e;

/* renamed from: com.bumptech.glide.load.p.r */
/* loaded from: classes.dex */
public class C3715r {

    /* renamed from: a */
    private static final C3718c f14475a = new C3718c();

    /* renamed from: b */
    private static final AbstractC3707n<Object, Object> f14476b = new C3716a();

    /* renamed from: c */
    private final List<C3717b<?, ?>> f14477c;

    /* renamed from: d */
    private final C3718c f14478d;

    /* renamed from: e */
    private final Set<C3717b<?, ?>> f14479e;

    /* renamed from: f */
    private final AbstractC1078e<List<Throwable>> f14480f;

    /* renamed from: com.bumptech.glide.load.p.r$a */
    /* loaded from: classes.dex */
    private static class C3716a implements AbstractC3707n<Object, Object> {
        C3716a() {
        }

        @Override // com.bumptech.glide.load.p278p.AbstractC3707n
        /* renamed from: a */
        public boolean mo7544a(Object obj) {
            return false;
        }

        @Override // com.bumptech.glide.load.p278p.AbstractC3707n
        /* renamed from: b */
        public AbstractC3707n.C3708a<Object> mo7543b(Object obj, int i, int i2, C3542j c3542j) {
            return null;
        }
    }

    /* renamed from: com.bumptech.glide.load.p.r$b */
    /* loaded from: classes.dex */
    public static class C3717b<Model, Data> {

        /* renamed from: a */
        private final Class<Model> f14481a;

        /* renamed from: b */
        final Class<Data> f14482b;

        /* renamed from: c */
        final AbstractC3709o<? extends Model, ? extends Data> f14483c;

        public C3717b(Class<Model> cls, Class<Data> cls2, AbstractC3709o<? extends Model, ? extends Data> abstractC3709o) {
            this.f14481a = cls;
            this.f14482b = cls2;
            this.f14483c = abstractC3709o;
        }

        /* renamed from: a */
        public boolean m13581a(Class<?> cls) {
            return this.f14481a.isAssignableFrom(cls);
        }

        /* renamed from: b */
        public boolean m13580b(Class<?> cls, Class<?> cls2) {
            return m13581a(cls) && this.f14482b.isAssignableFrom(cls2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.p.r$c */
    /* loaded from: classes.dex */
    public static class C3718c {
        C3718c() {
        }

        /* renamed from: a */
        public <Model, Data> C3713q<Model, Data> m13579a(List<AbstractC3707n<Model, Data>> list, AbstractC1078e<List<Throwable>> abstractC1078e) {
            return new C3713q<>(list, abstractC1078e);
        }
    }

    public C3715r(AbstractC1078e<List<Throwable>> abstractC1078e) {
        this(abstractC1078e, f14475a);
    }

    C3715r(AbstractC1078e<List<Throwable>> abstractC1078e, C3718c c3718c) {
        this.f14477c = new ArrayList();
        this.f14479e = new HashSet();
        this.f14480f = abstractC1078e;
        this.f14478d = c3718c;
    }

    /* renamed from: a */
    private <Model, Data> void m13589a(Class<Model> cls, Class<Data> cls2, AbstractC3709o<? extends Model, ? extends Data> abstractC3709o, boolean z) {
        C3717b<?, ?> c3717b = new C3717b<>(cls, cls2, abstractC3709o);
        List<C3717b<?, ?>> list = this.f14477c;
        list.add(z ? list.size() : 0, c3717b);
    }

    /* renamed from: c */
    private <Model, Data> AbstractC3707n<Model, Data> m13587c(C3717b<?, ?> c3717b) {
        return (AbstractC3707n) C3956j.m12961d(c3717b.f14483c.mo7540b(this));
    }

    /* renamed from: f */
    private static <Model, Data> AbstractC3707n<Model, Data> m13584f() {
        return (AbstractC3707n<Model, Data>) f14476b;
    }

    /* renamed from: b */
    public synchronized <Model, Data> void m13588b(Class<Model> cls, Class<Data> cls2, AbstractC3709o<? extends Model, ? extends Data> abstractC3709o) {
        m13589a(cls, cls2, abstractC3709o, true);
    }

    /* renamed from: d */
    public synchronized <Model, Data> AbstractC3707n<Model, Data> m13586d(Class<Model> cls, Class<Data> cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z = false;
            for (C3717b<?, ?> c3717b : this.f14477c) {
                if (this.f14479e.contains(c3717b)) {
                    z = true;
                } else if (c3717b.m13580b(cls, cls2)) {
                    this.f14479e.add(c3717b);
                    arrayList.add(m13587c(c3717b));
                    this.f14479e.remove(c3717b);
                }
            }
            if (arrayList.size() > 1) {
                return this.f14478d.m13579a(arrayList, this.f14480f);
            } else if (arrayList.size() == 1) {
                return (AbstractC3707n) arrayList.get(0);
            } else if (!z) {
                throw new C3484j.C3487c((Class<?>) cls, (Class<?>) cls2);
            } else {
                return m13584f();
            }
        } catch (Throwable th) {
            this.f14479e.clear();
            throw th;
        }
    }

    /* renamed from: e */
    public synchronized <Model> List<AbstractC3707n<Model, ?>> m13585e(Class<Model> cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (C3717b<?, ?> c3717b : this.f14477c) {
                if (!this.f14479e.contains(c3717b) && c3717b.m13581a(cls)) {
                    this.f14479e.add(c3717b);
                    arrayList.add(m13587c(c3717b));
                    this.f14479e.remove(c3717b);
                }
            }
        } catch (Throwable th) {
            this.f14479e.clear();
            throw th;
        }
        return arrayList;
    }

    /* renamed from: g */
    public synchronized List<Class<?>> m13583g(Class<?> cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (C3717b<?, ?> c3717b : this.f14477c) {
            if (!arrayList.contains(c3717b.f14482b) && c3717b.m13581a(cls)) {
                arrayList.add(c3717b.f14482b);
            }
        }
        return arrayList;
    }

    /* renamed from: h */
    public synchronized <Model, Data> void m13582h(Class<Model> cls, Class<Data> cls2, AbstractC3709o<? extends Model, ? extends Data> abstractC3709o) {
        m13589a(cls, cls2, abstractC3709o, false);
    }
}
