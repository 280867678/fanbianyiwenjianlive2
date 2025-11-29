package com.bumptech.glide.load.p144b;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.p032h.C0534h;
import com.bumptech.glide.Registry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.bumptech.glide.load.b.p */
/* loaded from: classes.dex */
public class ModelLoaderRegistry {

    /* renamed from: a */
    private final MultiModelLoaderFactory f13358a;

    /* renamed from: b */
    private final C2099a f13359b;

    public ModelLoaderRegistry(@NonNull C0534h.AbstractC0535a<List<Throwable>> aVar) {
        this(new MultiModelLoaderFactory(aVar));
    }

    private ModelLoaderRegistry(@NonNull MultiModelLoaderFactory rVar) {
        this.f13359b = new C2099a();
        this.f13358a = rVar;
    }

    /* renamed from: a */
    public synchronized <Model, Data> void m28319a(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull ModelLoaderFactory<? extends Model, ? extends Data> oVar) {
        this.f13358a.m28303a(cls, cls2, oVar);
        this.f13359b.m28311a();
    }

    /* renamed from: b */
    public synchronized <Model, Data> void m28314b(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull ModelLoaderFactory<? extends Model, ? extends Data> oVar) {
        this.f13358a.m28298b(cls, cls2, oVar);
        this.f13359b.m28311a();
    }

    /* renamed from: a */
    public synchronized <Model, Data> void m28320a(@NonNull Class<Model> cls, @NonNull Class<Data> cls2) {
        m28317a((List) this.f13358a.m28304a(cls, cls2));
        this.f13359b.m28311a();
    }

    /* renamed from: c */
    public synchronized <Model, Data> void m28312c(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull ModelLoaderFactory<? extends Model, ? extends Data> oVar) {
        m28317a((List) this.f13358a.m28297c(cls, cls2, oVar));
        this.f13359b.m28311a();
    }

    /* renamed from: a */
    private <Model, Data> void m28317a(@NonNull List<ModelLoaderFactory<? extends Model, ? extends Data>> list) {
        for (ModelLoaderFactory<? extends Model, ? extends Data> oVar : list) {
            oVar.mo11768a();
        }
    }

    @NonNull
    /* renamed from: a */
    public <A> List<ModelLoader<A, ?>> m28318a(@NonNull A a) {
        List<ModelLoader<A, ?>> b = m28316b((Class) m28313b(a));
        if (!b.isEmpty()) {
            int size = b.size();
            List<ModelLoader<A, ?>> emptyList = Collections.emptyList();
            boolean z = true;
            for (int i = 0; i < size; i++) {
                ModelLoader<A, ?> nVar = b.get(i);
                if (nVar.mo11770a(a)) {
                    if (z) {
                        emptyList = new ArrayList<>(size - i);
                        z = false;
                    }
                    emptyList.add(nVar);
                }
            }
            if (!emptyList.isEmpty()) {
                return emptyList;
            }
            throw new Registry.NoModelLoaderAvailableException(a, b);
        }
        throw new Registry.NoModelLoaderAvailableException(a);
    }

    /* renamed from: b */
    public synchronized <Model, Data> ModelLoader<Model, Data> m28315b(@NonNull Class<Model> cls, @NonNull Class<Data> cls2) {
        return this.f13358a.m28299b(cls, cls2);
    }

    @NonNull
    /* renamed from: a */
    public synchronized List<Class<?>> m28321a(@NonNull Class<?> cls) {
        return this.f13358a.m28300b(cls);
    }

    @NonNull
    /* renamed from: b */
    private synchronized <A> List<ModelLoader<A, ?>> m28316b(@NonNull Class<A> cls) {
        List<ModelLoader<A, ?>> a;
        a = this.f13359b.m28310a(cls);
        if (a == null) {
            a = Collections.unmodifiableList(this.f13358a.m28305a(cls));
            this.f13359b.m28309a(cls, a);
        }
        return a;
    }

    @NonNull
    /* renamed from: b */
    private static <A> Class<A> m28313b(@NonNull A a) {
        return (Class<A>) a.getClass();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ModelLoaderRegistry.java */
    /* renamed from: com.bumptech.glide.load.b.p$a */
    /* loaded from: classes.dex */
    public static class C2099a {

        /* renamed from: a */
        private final Map<Class<?>, C2100a<?>> f13360a = new HashMap();

        C2099a() {
        }

        /* renamed from: a */
        public void m28311a() {
            this.f13360a.clear();
        }

        /* renamed from: a */
        public <Model> void m28309a(Class<Model> cls, List<ModelLoader<Model, ?>> list) {
            if (this.f13360a.put(cls, new C2100a<>(list)) != null) {
                throw new IllegalStateException("Already cached loaders for model: " + cls);
            }
        }

        @Nullable
        /* renamed from: a */
        public <Model> List<ModelLoader<Model, ?>> m28310a(Class<Model> cls) {
            C2100a<?> aVar = this.f13360a.get(cls);
            if (aVar == null) {
                return null;
            }
            return (List<ModelLoader<Model, ?>>) aVar.f13361a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: ModelLoaderRegistry.java */
        /* renamed from: com.bumptech.glide.load.b.p$a$a */
        /* loaded from: classes.dex */
        public static class C2100a<Model> {

            /* renamed from: a */
            final List<ModelLoader<Model, ?>> f13361a;

            public C2100a(List<ModelLoader<Model, ?>> list) {
                this.f13361a = list;
            }
        }
    }
}
