package com.bumptech.glide.load.p279p;

import com.bumptech.glide.C3466j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p006b.p028g.p037k.AbstractC1060e;

/* renamed from: com.bumptech.glide.load.p.p */
/* loaded from: classes.dex */
public class C3692p {

    /* renamed from: a */
    private final C3697r f14456a;

    /* renamed from: b */
    private final C3693a f14457b;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.p.p$a */
    /* loaded from: classes.dex */
    public static class C3693a {

        /* renamed from: a */
        private final Map<Class<?>, C3694a<?>> f14458a = new HashMap();

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: com.bumptech.glide.load.p.p$a$a */
        /* loaded from: classes.dex */
        public static class C3694a<Model> {

            /* renamed from: a */
            final List<AbstractC3689n<Model, ?>> f14459a;

            public C3694a(List<AbstractC3689n<Model, ?>> list) {
                this.f14459a = list;
            }
        }

        C3693a() {
        }

        /* renamed from: a */
        public void mo13311a() {
            this.f14458a.clear();
        }

        /* renamed from: b */
        public <Model> List<AbstractC3689n<Model, ?>> mo13312b(Class<Model> cls) {
            C3694a<?> c3694a = this.f14458a.get(cls);
            if (c3694a == null) {
                return null;
            }
            return (List<AbstractC3689n<Model, ?>>) c3694a.f14459a;
        }

        /* renamed from: c */
        public <Model> void mo13313c(Class<Model> cls, List<AbstractC3689n<Model, ?>> list) {
            if (this.f14458a.put(cls, new C3694a<>(list)) == null) {
                return;
            }
            throw new IllegalStateException("Already cached loaders for model: " + cls);
        }
    }

    public C3692p(AbstractC1060e<List<Throwable>> abstractC1060e) {
        this(new C3697r(abstractC1060e));
    }

    private C3692p(C3697r c3697r) {
        this.f14457b = new C3693a();
        this.f14456a = c3697r;
    }

    /* renamed from: b */
    private static <A> Class<A> m16527b(A a) {
        return (Class<A>) a.getClass();
    }

    /* renamed from: e */
    private synchronized <A> List<AbstractC3689n<A, ?>> m16528e(Class<A> cls) {
        List<AbstractC3689n<A, ?>> mo13312b;
        mo13312b = this.f14457b.mo13312b(cls);
        if (mo13312b == null) {
            mo13312b = Collections.unmodifiableList(this.f14456a.mo13317e(cls));
            this.f14457b.mo13313c(cls, mo13312b);
        }
        return mo13312b;
    }

    /* renamed from: a */
    public synchronized <Model, Data> void mo13307a(Class<Model> cls, Class<Data> cls2, AbstractC3691o<? extends Model, ? extends Data> abstractC3691o) {
        this.f14456a.mo13315b(cls, cls2, abstractC3691o);
        this.f14457b.mo13311a();
    }

    /* renamed from: c */
    public synchronized List<Class<?>> mo13308c(Class<?> cls) {
        return this.f14456a.mo13318g(cls);
    }

    /* renamed from: d */
    public <A> List<AbstractC3689n<A, ?>> mo13309d(A a) {
        List<AbstractC3689n<A, ?>> m16528e = m16528e(m16527b(a));
        if (!m16528e.isEmpty()) {
            int size = m16528e.size();
            List<AbstractC3689n<A, ?>> emptyList = Collections.emptyList();
            boolean z = true;
            for (int i = 0; i < size; i++) {
                AbstractC3689n<A, ?> abstractC3689n = m16528e.get(i);
                if (abstractC3689n.mo13255a(a)) {
                    if (z) {
                        emptyList = new ArrayList<>(size - i);
                        z = false;
                    }
                    emptyList.add(abstractC3689n);
                }
            }
            if (emptyList.isEmpty()) {
                throw new C3466j.C3469c(a, m16528e);
            }
            return emptyList;
        }
        throw new C3466j.C3469c(a);
    }

    /* renamed from: f */
    public synchronized <Model, Data> void mo13310f(Class<Model> cls, Class<Data> cls2, AbstractC3691o<? extends Model, ? extends Data> abstractC3691o) {
        this.f14456a.mo13319h(cls, cls2, abstractC3691o);
        this.f14457b.mo13311a();
    }
}
