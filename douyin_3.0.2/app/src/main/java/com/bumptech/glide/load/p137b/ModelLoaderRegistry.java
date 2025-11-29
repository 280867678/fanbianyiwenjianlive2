package com.bumptech.glide.load.p137b;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.p029h.C0414h;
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
    private final MultiModelLoaderFactory f11614a;

    /* renamed from: b */
    private final C1815a f11615b;

    public ModelLoaderRegistry(@NonNull C0414h.AbstractC0415a<List<Throwable>> aVar) {
        this(new MultiModelLoaderFactory(aVar));
    }

    private ModelLoaderRegistry(@NonNull MultiModelLoaderFactory rVar) {
        this.f11615b = new C1815a();
        this.f11614a = rVar;
    }

    /* renamed from: a */
    public synchronized <Model, Data> void m25186a(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull ModelLoaderFactory<? extends Model, ? extends Data> oVar) {
        this.f11614a.m25170a(cls, cls2, oVar);
        this.f11615b.m25178a();
    }

    /* renamed from: b */
    public synchronized <Model, Data> void m25181b(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull ModelLoaderFactory<? extends Model, ? extends Data> oVar) {
        this.f11614a.m25165b(cls, cls2, oVar);
        this.f11615b.m25178a();
    }

    /* renamed from: a */
    public synchronized <Model, Data> void m25187a(@NonNull Class<Model> cls, @NonNull Class<Data> cls2) {
        m25184a((List) this.f11614a.m25171a(cls, cls2));
        this.f11615b.m25178a();
    }

    /* renamed from: c */
    public synchronized <Model, Data> void m25179c(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull ModelLoaderFactory<? extends Model, ? extends Data> oVar) {
        m25184a((List) this.f11614a.m25164c(cls, cls2, oVar));
        this.f11615b.m25178a();
    }

    /* renamed from: a */
    private <Model, Data> void m25184a(@NonNull List<ModelLoaderFactory<? extends Model, ? extends Data>> list) {
        for (ModelLoaderFactory<? extends Model, ? extends Data> oVar : list) {
            oVar.mo9388a();
        }
    }

    @NonNull
    /* renamed from: a */
    public <A> List<ModelLoader<A, ?>> m25185a(@NonNull A a) {
        List<ModelLoader<A, ?>> b = m25183b((Class) m25180b(a));
        if (!b.isEmpty()) {
            int size = b.size();
            List<ModelLoader<A, ?>> emptyList = Collections.emptyList();
            boolean z = true;
            for (int i = 0; i < size; i++) {
                ModelLoader<A, ?> nVar = b.get(i);
                if (nVar.mo9390a(a)) {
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
    public synchronized <Model, Data> ModelLoader<Model, Data> m25182b(@NonNull Class<Model> cls, @NonNull Class<Data> cls2) {
        return this.f11614a.m25166b(cls, cls2);
    }

    @NonNull
    /* renamed from: a */
    public synchronized List<Class<?>> m25188a(@NonNull Class<?> cls) {
        return this.f11614a.m25167b(cls);
    }

    @NonNull
    /* renamed from: b */
    private synchronized <A> List<ModelLoader<A, ?>> m25183b(@NonNull Class<A> cls) {
        List<ModelLoader<A, ?>> a;
        a = this.f11615b.m25177a(cls);
        if (a == null) {
            a = Collections.unmodifiableList(this.f11614a.m25172a(cls));
            this.f11615b.m25176a(cls, a);
        }
        return a;
    }

    @NonNull
    /* renamed from: b */
    private static <A> Class<A> m25180b(@NonNull A a) {
        return (Class<A>) a.getClass();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ModelLoaderRegistry.java */
    /* renamed from: com.bumptech.glide.load.b.p$a */
    /* loaded from: classes.dex */
    public static class C1815a {

        /* renamed from: a */
        private final Map<Class<?>, C1816a<?>> f11616a = new HashMap();

        C1815a() {
        }

        /* renamed from: a */
        public void m25178a() {
            this.f11616a.clear();
        }

        /* renamed from: a */
        public <Model> void m25176a(Class<Model> cls, List<ModelLoader<Model, ?>> list) {
            if (this.f11616a.put(cls, new C1816a<>(list)) != null) {
                throw new IllegalStateException("Already cached loaders for model: " + cls);
            }
        }

        @Nullable
        /* renamed from: a */
        public <Model> List<ModelLoader<Model, ?>> m25177a(Class<Model> cls) {
            C1816a<?> aVar = this.f11616a.get(cls);
            if (aVar == null) {
                return null;
            }
            return (List<ModelLoader<Model, ?>>) aVar.f11617a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: ModelLoaderRegistry.java */
        /* renamed from: com.bumptech.glide.load.b.p$a$a */
        /* loaded from: classes.dex */
        public static class C1816a<Model> {

            /* renamed from: a */
            final List<ModelLoader<Model, ?>> f11617a;

            public C1816a(List<ModelLoader<Model, ?>> list) {
                this.f11617a = list;
            }
        }
    }
}
