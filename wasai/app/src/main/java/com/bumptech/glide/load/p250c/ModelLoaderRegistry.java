package com.bumptech.glide.load.p250c;

import android.support.p025v4.p033f.C0357k;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.bumptech.glide.load.c.p */
/* loaded from: classes.dex */
public class ModelLoaderRegistry {

    /* renamed from: a */
    private final MultiModelLoaderFactory f14152a;

    /* renamed from: b */
    private final C2846a f14153b;

    public ModelLoaderRegistry(C0357k.AbstractC0358a<List<Throwable>> aVar) {
        this(new MultiModelLoaderFactory(aVar));
    }

    private ModelLoaderRegistry(MultiModelLoaderFactory rVar) {
        this.f14153b = new C2846a();
        this.f14152a = rVar;
    }

    /* renamed from: a */
    public synchronized <Model, Data> void m10734a(Class<Model> cls, Class<Data> cls2, ModelLoaderFactory<? extends Model, ? extends Data> oVar) {
        this.f14152a.m10720a(cls, cls2, oVar);
        this.f14153b.m10730a();
    }

    /* renamed from: a */
    public <A> List<ModelLoader<A, ?>> m10733a(A a) {
        List<ModelLoader<A, ?>> b = m10732b((Class) m10731b(a));
        int size = b.size();
        List<ModelLoader<A, ?>> emptyList = Collections.emptyList();
        boolean z = true;
        for (int i = 0; i < size; i++) {
            ModelLoader<A, ?> nVar = b.get(i);
            if (nVar.mo10694a(a)) {
                if (z) {
                    emptyList = new ArrayList<>(size - i);
                    z = false;
                }
                emptyList.add(nVar);
            }
        }
        return emptyList;
    }

    /* renamed from: a */
    public synchronized List<Class<?>> m10735a(Class<?> cls) {
        return this.f14152a.m10718b(cls);
    }

    /* renamed from: b */
    private synchronized <A> List<ModelLoader<A, ?>> m10732b(Class<A> cls) {
        List<ModelLoader<A, ?>> a;
        a = this.f14153b.m10729a(cls);
        if (a == null) {
            a = Collections.unmodifiableList(this.f14152a.m10722a(cls));
            this.f14153b.m10728a(cls, a);
        }
        return a;
    }

    /* renamed from: b */
    private static <A> Class<A> m10731b(A a) {
        return (Class<A>) a.getClass();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ModelLoaderRegistry.java */
    /* renamed from: com.bumptech.glide.load.c.p$a */
    /* loaded from: classes.dex */
    public static class C2846a {

        /* renamed from: a */
        private final Map<Class<?>, C2847a<?>> f14154a = new HashMap();

        C2846a() {
        }

        /* renamed from: a */
        public void m10730a() {
            this.f14154a.clear();
        }

        /* renamed from: a */
        public <Model> void m10728a(Class<Model> cls, List<ModelLoader<Model, ?>> list) {
            if (this.f14154a.put(cls, new C2847a<>(list)) != null) {
                throw new IllegalStateException("Already cached loaders for model: " + cls);
            }
        }

        /* renamed from: a */
        public <Model> List<ModelLoader<Model, ?>> m10729a(Class<Model> cls) {
            C2847a<?> aVar = this.f14154a.get(cls);
            if (aVar == null) {
                return null;
            }
            return (List<ModelLoader<Model, ?>>) aVar.f14155a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: ModelLoaderRegistry.java */
        /* renamed from: com.bumptech.glide.load.c.p$a$a */
        /* loaded from: classes.dex */
        public static class C2847a<Model> {

            /* renamed from: a */
            final List<ModelLoader<Model, ?>> f14155a;

            public C2847a(List<ModelLoader<Model, ?>> list) {
                this.f14155a = list;
            }
        }
    }
}
