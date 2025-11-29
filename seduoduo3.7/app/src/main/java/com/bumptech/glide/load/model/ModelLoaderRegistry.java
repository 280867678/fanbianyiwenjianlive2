package com.bumptech.glide.load.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Pools;
import com.bumptech.glide.Registry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class ModelLoaderRegistry {

    /* renamed from: a */
    public final MultiModelLoaderFactory f11861a;

    /* renamed from: b */
    public final ModelLoaderCache f11862b;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class ModelLoaderCache {

        /* renamed from: a */
        public final Map<Class<?>, Entry<?>> f11863a = new HashMap();

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: classes.dex */
        public static class Entry<Model> {

            /* renamed from: a */
            public final List<ModelLoader<Model, ?>> f11864a;

            public Entry(List<ModelLoader<Model, ?>> list) {
                this.f11864a = list;
            }
        }

        /* renamed from: a */
        public void m32639a() {
            this.f11863a.clear();
        }

        /* renamed from: a */
        public <Model> void m32637a(Class<Model> cls, List<ModelLoader<Model, ?>> list) {
            if (this.f11863a.put(cls, new Entry<>(list)) != null) {
                throw new IllegalStateException("Already cached loaders for model: " + cls);
            }
        }

        @Nullable
        /* renamed from: a */
        public <Model> List<ModelLoader<Model, ?>> m32638a(Class<Model> cls) {
            Entry<?> entry = this.f11863a.get(cls);
            if (entry == null) {
                return null;
            }
            return (List<ModelLoader<Model, ?>>) entry.f11864a;
        }
    }

    public ModelLoaderRegistry(@NonNull Pools.Pool<List<Throwable>> pool) {
        this(new MultiModelLoaderFactory(pool));
    }

    /* renamed from: a */
    public synchronized <Model, Data> void m32646a(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull ModelLoaderFactory<? extends Model, ? extends Data> modelLoaderFactory) {
        this.f11861a.m32629a(cls, cls2, modelLoaderFactory);
        this.f11862b.m32639a();
    }

    /* renamed from: b */
    public synchronized <Model, Data> void m32642b(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull ModelLoaderFactory<? extends Model, ? extends Data> modelLoaderFactory) {
        this.f11861a.m32624b(cls, cls2, modelLoaderFactory);
        this.f11862b.m32639a();
    }

    /* renamed from: c */
    public synchronized <Model, Data> void m32640c(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull ModelLoaderFactory<? extends Model, ? extends Data> modelLoaderFactory) {
        m32644a((List) this.f11861a.m32623c(cls, cls2, modelLoaderFactory));
        this.f11862b.m32639a();
    }

    public ModelLoaderRegistry(@NonNull MultiModelLoaderFactory multiModelLoaderFactory) {
        this.f11862b = new ModelLoaderCache();
        this.f11861a = multiModelLoaderFactory;
    }

    /* renamed from: a */
    public final <Model, Data> void m32644a(@NonNull List<ModelLoaderFactory<? extends Model, ? extends Data>> list) {
        for (ModelLoaderFactory<? extends Model, ? extends Data> modelLoaderFactory : list) {
            modelLoaderFactory.mo14522a();
        }
    }

    @NonNull
    /* renamed from: b */
    public <A> List<ModelLoader<A, ?>> m32641b(@NonNull A a) {
        List<ModelLoader<A, ?>> b = m32643b((Class) m32645a(a));
        if (!b.isEmpty()) {
            int size = b.size();
            List<ModelLoader<A, ?>> emptyList = Collections.emptyList();
            boolean z = true;
            for (int i = 0; i < size; i++) {
                ModelLoader<A, ?> modelLoader = b.get(i);
                if (modelLoader.mo14526a(a)) {
                    if (z) {
                        emptyList = new ArrayList<>(size - i);
                        z = false;
                    }
                    emptyList.add(modelLoader);
                }
            }
            if (!emptyList.isEmpty()) {
                return emptyList;
            }
            throw new Registry.NoModelLoaderAvailableException(a, b);
        }
        throw new Registry.NoModelLoaderAvailableException(a);
    }

    @NonNull
    /* renamed from: a */
    public synchronized List<Class<?>> m32647a(@NonNull Class<?> cls) {
        return this.f11861a.m32626b(cls);
    }

    @NonNull
    /* renamed from: a */
    public static <A> Class<A> m32645a(@NonNull A a) {
        return (Class<A>) a.getClass();
    }

    @NonNull
    /* renamed from: b */
    public final synchronized <A> List<ModelLoader<A, ?>> m32643b(@NonNull Class<A> cls) {
        List<ModelLoader<A, ?>> a;
        a = this.f11862b.m32638a(cls);
        if (a == null) {
            a = Collections.unmodifiableList(this.f11861a.m32631a(cls));
            this.f11862b.m32637a(cls, a);
        }
        return a;
    }
}
