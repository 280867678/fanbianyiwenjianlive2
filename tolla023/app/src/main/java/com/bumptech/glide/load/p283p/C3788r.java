package com.bumptech.glide.load.p283p;

import com.bumptech.glide.C3557j;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.p283p.AbstractC3780n;
import com.bumptech.glide.p300t.C4029j;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import p006b.p028g.p037k.AbstractC1086e;

/* renamed from: com.bumptech.glide.load.p.r */
/* loaded from: classes.dex */
public class C3788r {

    /* renamed from: a */
    private static final C3791c f14648a = new C3791c();

    /* renamed from: b */
    private static final AbstractC3780n<Object, Object> f14649b = new C3789a();

    /* renamed from: c */
    private final List<C3790b<?, ?>> f14650c;

    /* renamed from: d */
    private final C3791c f14651d;

    /* renamed from: e */
    private final Set<C3790b<?, ?>> f14652e;

    /* renamed from: f */
    private final AbstractC1086e<List<Throwable>> f14653f;

    /* renamed from: com.bumptech.glide.load.p.r$a */
    /* loaded from: classes.dex */
    private static class C3789a implements AbstractC3780n<Object, Object> {
        C3789a() {
        }

        @Override // com.bumptech.glide.load.p283p.AbstractC3780n
        /* renamed from: a */
        public boolean mo8353a(Object obj) {
            return false;
        }

        @Override // com.bumptech.glide.load.p283p.AbstractC3780n
        /* renamed from: b */
        public AbstractC3780n.C3781a<Object> mo8352b(Object obj, int i, int i2, C3615j c3615j) {
            return null;
        }
    }

    /* renamed from: com.bumptech.glide.load.p.r$b */
    /* loaded from: classes.dex */
    public static class C3790b<Model, Data> {

        /* renamed from: a */
        private final Class<Model> f14654a;

        /* renamed from: b */
        final Class<Data> f14655b;

        /* renamed from: c */
        final AbstractC3782o<? extends Model, ? extends Data> f14656c;

        public C3790b(Class<Model> cls, Class<Data> cls2, AbstractC3782o<? extends Model, ? extends Data> abstractC3782o) {
            this.f14654a = cls;
            this.f14655b = cls2;
            this.f14656c = abstractC3782o;
        }

        /* renamed from: a */
        public boolean m14492a(Class<?> cls) {
            return this.f14654a.isAssignableFrom(cls);
        }

        /* renamed from: b */
        public boolean m14491b(Class<?> cls, Class<?> cls2) {
            return m14492a(cls) && this.f14655b.isAssignableFrom(cls2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.p.r$c */
    /* loaded from: classes.dex */
    public static class C3791c {
        C3791c() {
        }

        /* renamed from: a */
        public <Model, Data> C3786q<Model, Data> m14490a(List<AbstractC3780n<Model, Data>> list, AbstractC1086e<List<Throwable>> abstractC1086e) {
            return new C3786q<>(list, abstractC1086e);
        }
    }

    public C3788r(AbstractC1086e<List<Throwable>> abstractC1086e) {
        this(abstractC1086e, f14648a);
    }

    C3788r(AbstractC1086e<List<Throwable>> abstractC1086e, C3791c c3791c) {
        this.f14650c = new ArrayList();
        this.f14652e = new HashSet();
        this.f14653f = abstractC1086e;
        this.f14651d = c3791c;
    }

    /* renamed from: a */
    private <Model, Data> void m14500a(Class<Model> cls, Class<Data> cls2, AbstractC3782o<? extends Model, ? extends Data> abstractC3782o, boolean z) {
        C3790b<?, ?> c3790b = new C3790b<>(cls, cls2, abstractC3782o);
        List<C3790b<?, ?>> list = this.f14650c;
        list.add(z ? list.size() : 0, c3790b);
    }

    /* renamed from: c */
    private <Model, Data> AbstractC3780n<Model, Data> m14498c(C3790b<?, ?> c3790b) {
        return (AbstractC3780n) C4029j.m13872d(c3790b.f14656c.mo8349b(this));
    }

    /* renamed from: f */
    private static <Model, Data> AbstractC3780n<Model, Data> m14495f() {
        return (AbstractC3780n<Model, Data>) f14649b;
    }

    /* renamed from: b */
    public synchronized <Model, Data> void m14499b(Class<Model> cls, Class<Data> cls2, AbstractC3782o<? extends Model, ? extends Data> abstractC3782o) {
        m14500a(cls, cls2, abstractC3782o, true);
    }

    /* renamed from: d */
    public synchronized <Model, Data> AbstractC3780n<Model, Data> m14497d(Class<Model> cls, Class<Data> cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z = false;
            for (C3790b<?, ?> c3790b : this.f14650c) {
                if (this.f14652e.contains(c3790b)) {
                    z = true;
                } else if (c3790b.m14491b(cls, cls2)) {
                    this.f14652e.add(c3790b);
                    arrayList.add(m14498c(c3790b));
                    this.f14652e.remove(c3790b);
                }
            }
            if (arrayList.size() > 1) {
                return this.f14651d.m14490a(arrayList, this.f14653f);
            } else if (arrayList.size() == 1) {
                return (AbstractC3780n) arrayList.get(0);
            } else if (!z) {
                throw new C3557j.C3560c((Class<?>) cls, (Class<?>) cls2);
            } else {
                return m14495f();
            }
        } catch (Throwable th) {
            this.f14652e.clear();
            throw th;
        }
    }

    /* renamed from: e */
    public synchronized <Model> List<AbstractC3780n<Model, ?>> m14496e(Class<Model> cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (C3790b<?, ?> c3790b : this.f14650c) {
                if (!this.f14652e.contains(c3790b) && c3790b.m14492a(cls)) {
                    this.f14652e.add(c3790b);
                    arrayList.add(m14498c(c3790b));
                    this.f14652e.remove(c3790b);
                }
            }
        } catch (Throwable th) {
            this.f14652e.clear();
            throw th;
        }
        return arrayList;
    }

    /* renamed from: g */
    public synchronized List<Class<?>> m14494g(Class<?> cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (C3790b<?, ?> c3790b : this.f14650c) {
            if (!arrayList.contains(c3790b.f14655b) && c3790b.m14492a(cls)) {
                arrayList.add(c3790b.f14655b);
            }
        }
        return arrayList;
    }

    /* renamed from: h */
    public synchronized <Model, Data> void m14493h(Class<Model> cls, Class<Data> cls2, AbstractC3782o<? extends Model, ? extends Data> abstractC3782o) {
        m14500a(cls, cls2, abstractC3782o, false);
    }
}
