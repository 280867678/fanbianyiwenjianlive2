package com.bumptech.glide.load.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.Pools;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.util.Preconditions;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public class MultiModelLoaderFactory {

    /* renamed from: a */
    public static final Factory f11874a = new Factory();

    /* renamed from: b */
    public static final ModelLoader<Object, Object> f11875b = new EmptyModelLoader();

    /* renamed from: c */
    public final List<Entry<?, ?>> f11876c;

    /* renamed from: d */
    public final Factory f11877d;

    /* renamed from: e */
    public final Set<Entry<?, ?>> f11878e;

    /* renamed from: f */
    public final Pools.Pool<List<Throwable>> f11879f;

    /* loaded from: classes.dex */
    private static class EmptyModelLoader implements ModelLoader<Object, Object> {
        @Override // com.bumptech.glide.load.model.ModelLoader
        @Nullable
        /* renamed from: a */
        public ModelLoader.LoadData<Object> mo14525a(@NonNull Object obj, int i, int i2, @NonNull Options options) {
            return null;
        }

        @Override // com.bumptech.glide.load.model.ModelLoader
        /* renamed from: a */
        public boolean mo14526a(@NonNull Object obj) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class Entry<Model, Data> {

        /* renamed from: a */
        public final Class<Model> f11880a;

        /* renamed from: b */
        public final Class<Data> f11881b;

        /* renamed from: c */
        public final ModelLoaderFactory<? extends Model, ? extends Data> f11882c;

        public Entry(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull ModelLoaderFactory<? extends Model, ? extends Data> modelLoaderFactory) {
            this.f11880a = cls;
            this.f11881b = cls2;
            this.f11882c = modelLoaderFactory;
        }

        /* renamed from: a */
        public boolean m32621a(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
            return m32622a(cls) && this.f11881b.isAssignableFrom(cls2);
        }

        /* renamed from: a */
        public boolean m32622a(@NonNull Class<?> cls) {
            return this.f11880a.isAssignableFrom(cls);
        }
    }

    /* loaded from: classes.dex */
    static class Factory {
        @NonNull
        /* renamed from: a */
        public <Model, Data> MultiModelLoader<Model, Data> m32620a(@NonNull List<ModelLoader<Model, Data>> list, @NonNull Pools.Pool<List<Throwable>> pool) {
            return new MultiModelLoader<>(list, pool);
        }
    }

    public MultiModelLoaderFactory(@NonNull Pools.Pool<List<Throwable>> pool) {
        this(pool, f11874a);
    }

    /* renamed from: a */
    public synchronized <Model, Data> void m32629a(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull ModelLoaderFactory<? extends Model, ? extends Data> modelLoaderFactory) {
        m32628a(cls, cls2, modelLoaderFactory, true);
    }

    /* renamed from: b */
    public synchronized <Model, Data> void m32624b(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull ModelLoaderFactory<? extends Model, ? extends Data> modelLoaderFactory) {
        m32628a(cls, cls2, modelLoaderFactory, false);
    }

    @NonNull
    /* renamed from: c */
    public synchronized <Model, Data> List<ModelLoaderFactory<? extends Model, ? extends Data>> m32623c(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull ModelLoaderFactory<? extends Model, ? extends Data> modelLoaderFactory) {
        List<ModelLoaderFactory<? extends Model, ? extends Data>> b;
        b = m32625b(cls, cls2);
        m32629a(cls, cls2, modelLoaderFactory);
        return b;
    }

    @VisibleForTesting
    public MultiModelLoaderFactory(@NonNull Pools.Pool<List<Throwable>> pool, @NonNull Factory factory) {
        this.f11876c = new ArrayList();
        this.f11878e = new HashSet();
        this.f11879f = pool;
        this.f11877d = factory;
    }

    /* renamed from: a */
    public final <Model, Data> void m32628a(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull ModelLoaderFactory<? extends Model, ? extends Data> modelLoaderFactory, boolean z) {
        Entry<?, ?> entry = new Entry<>(cls, cls2, modelLoaderFactory);
        List<Entry<?, ?>> list = this.f11876c;
        list.add(z ? list.size() : 0, entry);
    }

    @NonNull
    /* renamed from: b */
    public synchronized <Model, Data> List<ModelLoaderFactory<? extends Model, ? extends Data>> m32625b(@NonNull Class<Model> cls, @NonNull Class<Data> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<Entry<?, ?>> it = this.f11876c.iterator();
        while (it.hasNext()) {
            Entry<?, ?> next = it.next();
            if (next.m32621a(cls, cls2)) {
                it.remove();
                arrayList.add(m32627b(next));
            }
        }
        return arrayList;
    }

    @NonNull
    /* renamed from: a */
    public synchronized <Model> List<ModelLoader<Model, ?>> m32631a(@NonNull Class<Model> cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (Entry<?, ?> entry : this.f11876c) {
                if (!this.f11878e.contains(entry) && entry.m32622a(cls)) {
                    this.f11878e.add(entry);
                    arrayList.add(m32632a(entry));
                    this.f11878e.remove(entry);
                }
            }
        } finally {
        }
        return arrayList;
    }

    @NonNull
    /* renamed from: b */
    public synchronized List<Class<?>> m32626b(@NonNull Class<?> cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (Entry<?, ?> entry : this.f11876c) {
            if (!arrayList.contains(entry.f11881b) && entry.m32622a(cls)) {
                arrayList.add(entry.f11881b);
            }
        }
        return arrayList;
    }

    @NonNull
    /* renamed from: a */
    public synchronized <Model, Data> ModelLoader<Model, Data> m32630a(@NonNull Class<Model> cls, @NonNull Class<Data> cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z = false;
            for (Entry<?, ?> entry : this.f11876c) {
                if (this.f11878e.contains(entry)) {
                    z = true;
                } else if (entry.m32621a(cls, cls2)) {
                    this.f11878e.add(entry);
                    arrayList.add(m32632a(entry));
                    this.f11878e.remove(entry);
                }
            }
            if (arrayList.size() > 1) {
                return this.f11877d.m32620a(arrayList, this.f11879f);
            } else if (arrayList.size() == 1) {
                return (ModelLoader) arrayList.get(0);
            } else if (z) {
                return m32633a();
            } else {
                throw new Registry.NoModelLoaderAvailableException((Class<?>) cls, (Class<?>) cls2);
            }
        } finally {
        }
    }

    @NonNull
    /* renamed from: b */
    public final <Model, Data> ModelLoaderFactory<Model, Data> m32627b(@NonNull Entry<?, ?> entry) {
        return (ModelLoaderFactory<Model, Data>) entry.f11882c;
    }

    @NonNull
    /* renamed from: a */
    public final <Model, Data> ModelLoader<Model, Data> m32632a(@NonNull Entry<?, ?> entry) {
        ModelLoader<? extends Object, ? extends Object> a = entry.f11882c.mo14521a(this);
        Preconditions.m32081a(a);
        return (ModelLoader<Model, Data>) a;
    }

    @NonNull
    /* renamed from: a */
    public static <Model, Data> ModelLoader<Model, Data> m32633a() {
        return (ModelLoader<Model, Data>) f11875b;
    }
}
