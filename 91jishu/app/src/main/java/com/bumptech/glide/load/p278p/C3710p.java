package com.bumptech.glide.load.p278p;

import com.bumptech.glide.C3484j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p006b.p028g.p037k.AbstractC1078e;

/* renamed from: com.bumptech.glide.load.p.p */
/* loaded from: classes.dex */
public class C3710p {

    /* renamed from: a */
    private final C3715r f14462a;

    /* renamed from: b */
    private final C3711a f14463b;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.p.p$a */
    /* loaded from: classes.dex */
    public static class C3711a {

        /* renamed from: a */
        private final Map<Class<?>, C3712a<?>> f14464a = new HashMap();

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: com.bumptech.glide.load.p.p$a$a */
        /* loaded from: classes.dex */
        public static class C3712a<Model> {

            /* renamed from: a */
            final List<AbstractC3707n<Model, ?>> f14465a;

            public C3712a(List<AbstractC3707n<Model, ?>> list) {
                this.f14465a = list;
            }
        }

        C3711a() {
        }

        /* renamed from: a */
        public void m13595a() {
            this.f14464a.clear();
        }

        /* renamed from: b */
        public <Model> List<AbstractC3707n<Model, ?>> m13594b(Class<Model> cls) {
            C3712a<?> c3712a = this.f14464a.get(cls);
            if (c3712a == null) {
                return null;
            }
            return (List<AbstractC3707n<Model, ?>>) c3712a.f14465a;
        }

        /* renamed from: c */
        public <Model> void m13593c(Class<Model> cls, List<AbstractC3707n<Model, ?>> list) {
            if (this.f14464a.put(cls, new C3712a<>(list)) == null) {
                return;
            }
            throw new IllegalStateException("Already cached loaders for model: " + cls);
        }
    }

    public C3710p(AbstractC1078e<List<Throwable>> abstractC1078e) {
        this(new C3715r(abstractC1078e));
    }

    private C3710p(C3715r c3715r) {
        this.f14463b = new C3711a();
        this.f14462a = c3715r;
    }

    /* renamed from: b */
    private static <A> Class<A> m13600b(A a) {
        return (Class<A>) a.getClass();
    }

    /* renamed from: e */
    private synchronized <A> List<AbstractC3707n<A, ?>> m13597e(Class<A> cls) {
        List<AbstractC3707n<A, ?>> m13594b;
        m13594b = this.f14463b.m13594b(cls);
        if (m13594b == null) {
            m13594b = Collections.unmodifiableList(this.f14462a.m13585e(cls));
            this.f14463b.m13593c(cls, m13594b);
        }
        return m13594b;
    }

    /* renamed from: a */
    public synchronized <Model, Data> void m13601a(Class<Model> cls, Class<Data> cls2, AbstractC3709o<? extends Model, ? extends Data> abstractC3709o) {
        this.f14462a.m13588b(cls, cls2, abstractC3709o);
        this.f14463b.m13595a();
    }

    /* renamed from: c */
    public synchronized List<Class<?>> m13599c(Class<?> cls) {
        return this.f14462a.m13583g(cls);
    }

    /* renamed from: d */
    public <A> List<AbstractC3707n<A, ?>> m13598d(A a) {
        List<AbstractC3707n<A, ?>> m13597e = m13597e(m13600b(a));
        if (!m13597e.isEmpty()) {
            int size = m13597e.size();
            List<AbstractC3707n<A, ?>> emptyList = Collections.emptyList();
            boolean z = true;
            for (int i = 0; i < size; i++) {
                AbstractC3707n<A, ?> abstractC3707n = m13597e.get(i);
                if (abstractC3707n.mo7544a(a)) {
                    if (z) {
                        emptyList = new ArrayList<>(size - i);
                        z = false;
                    }
                    emptyList.add(abstractC3707n);
                }
            }
            if (emptyList.isEmpty()) {
                throw new C3484j.C3487c(a, m13597e);
            }
            return emptyList;
        }
        throw new C3484j.C3487c(a);
    }

    /* renamed from: f */
    public synchronized <Model, Data> void m13596f(Class<Model> cls, Class<Data> cls2, AbstractC3709o<? extends Model, ? extends Data> abstractC3709o) {
        this.f14462a.m13582h(cls, cls2, abstractC3709o);
        this.f14463b.m13595a();
    }
}
