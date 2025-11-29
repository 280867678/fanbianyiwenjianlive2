package com.bumptech.glide.load.p283p;

import com.bumptech.glide.C3557j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p006b.p028g.p037k.AbstractC1086e;

/* renamed from: com.bumptech.glide.load.p.p */
/* loaded from: classes.dex */
public class C3783p {

    /* renamed from: a */
    private final C3788r f14635a;

    /* renamed from: b */
    private final C3784a f14636b;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.p.p$a */
    /* loaded from: classes.dex */
    public static class C3784a {

        /* renamed from: a */
        private final Map<Class<?>, C3785a<?>> f14637a = new HashMap();

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: com.bumptech.glide.load.p.p$a$a */
        /* loaded from: classes.dex */
        public static class C3785a<Model> {

            /* renamed from: a */
            final List<AbstractC3780n<Model, ?>> f14638a;

            public C3785a(List<AbstractC3780n<Model, ?>> list) {
                this.f14638a = list;
            }
        }

        C3784a() {
        }

        /* renamed from: a */
        public void m14506a() {
            this.f14637a.clear();
        }

        /* renamed from: b */
        public <Model> List<AbstractC3780n<Model, ?>> m14505b(Class<Model> cls) {
            C3785a<?> c3785a = this.f14637a.get(cls);
            if (c3785a == null) {
                return null;
            }
            return (List<AbstractC3780n<Model, ?>>) c3785a.f14638a;
        }

        /* renamed from: c */
        public <Model> void m14504c(Class<Model> cls, List<AbstractC3780n<Model, ?>> list) {
            if (this.f14637a.put(cls, new C3785a<>(list)) == null) {
                return;
            }
            throw new IllegalStateException("Already cached loaders for model: " + cls);
        }
    }

    public C3783p(AbstractC1086e<List<Throwable>> abstractC1086e) {
        this(new C3788r(abstractC1086e));
    }

    private C3783p(C3788r c3788r) {
        this.f14636b = new C3784a();
        this.f14635a = c3788r;
    }

    /* renamed from: b */
    private static <A> Class<A> m14511b(A a) {
        return (Class<A>) a.getClass();
    }

    /* renamed from: e */
    private synchronized <A> List<AbstractC3780n<A, ?>> m14508e(Class<A> cls) {
        List<AbstractC3780n<A, ?>> m14505b;
        m14505b = this.f14636b.m14505b(cls);
        if (m14505b == null) {
            m14505b = Collections.unmodifiableList(this.f14635a.m14496e(cls));
            this.f14636b.m14504c(cls, m14505b);
        }
        return m14505b;
    }

    /* renamed from: a */
    public synchronized <Model, Data> void m14512a(Class<Model> cls, Class<Data> cls2, AbstractC3782o<? extends Model, ? extends Data> abstractC3782o) {
        this.f14635a.m14499b(cls, cls2, abstractC3782o);
        this.f14636b.m14506a();
    }

    /* renamed from: c */
    public synchronized List<Class<?>> m14510c(Class<?> cls) {
        return this.f14635a.m14494g(cls);
    }

    /* renamed from: d */
    public <A> List<AbstractC3780n<A, ?>> m14509d(A a) {
        List<AbstractC3780n<A, ?>> m14508e = m14508e(m14511b(a));
        if (!m14508e.isEmpty()) {
            int size = m14508e.size();
            List<AbstractC3780n<A, ?>> emptyList = Collections.emptyList();
            boolean z = true;
            for (int i = 0; i < size; i++) {
                AbstractC3780n<A, ?> abstractC3780n = m14508e.get(i);
                if (abstractC3780n.mo8353a(a)) {
                    if (z) {
                        emptyList = new ArrayList<>(size - i);
                        z = false;
                    }
                    emptyList.add(abstractC3780n);
                }
            }
            if (emptyList.isEmpty()) {
                throw new C3557j.C3560c(a, m14508e);
            }
            return emptyList;
        }
        throw new C3557j.C3560c(a);
    }

    /* renamed from: f */
    public synchronized <Model, Data> void m14507f(Class<Model> cls, Class<Data> cls2, AbstractC3782o<? extends Model, ? extends Data> abstractC3782o) {
        this.f14635a.m14493h(cls, cls2, abstractC3782o);
        this.f14636b.m14506a();
    }
}
