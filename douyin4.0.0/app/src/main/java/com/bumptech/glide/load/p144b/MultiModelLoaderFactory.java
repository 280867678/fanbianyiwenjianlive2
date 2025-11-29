package com.bumptech.glide.load.p144b;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.p032h.C0534h;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p144b.ModelLoader;
import com.bumptech.glide.util.C2280k;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: com.bumptech.glide.load.b.r */
/* loaded from: classes.dex */
public class MultiModelLoaderFactory {

    /* renamed from: a */
    private static final C2104c f13371a = new C2104c();

    /* renamed from: b */
    private static final ModelLoader<Object, Object> f13372b = new C2102a();

    /* renamed from: c */
    private final List<C2103b<?, ?>> f13373c;

    /* renamed from: d */
    private final C2104c f13374d;

    /* renamed from: e */
    private final Set<C2103b<?, ?>> f13375e;

    /* renamed from: f */
    private final C0534h.AbstractC0535a<List<Throwable>> f13376f;

    public MultiModelLoaderFactory(@NonNull C0534h.AbstractC0535a<List<Throwable>> aVar) {
        this(aVar, f13371a);
    }

    @VisibleForTesting
    MultiModelLoaderFactory(@NonNull C0534h.AbstractC0535a<List<Throwable>> aVar, @NonNull C2104c cVar) {
        this.f13373c = new ArrayList();
        this.f13375e = new HashSet();
        this.f13376f = aVar;
        this.f13374d = cVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized <Model, Data> void m28303a(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull ModelLoaderFactory<? extends Model, ? extends Data> oVar) {
        m28302a(cls, cls2, oVar, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public synchronized <Model, Data> void m28298b(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull ModelLoaderFactory<? extends Model, ? extends Data> oVar) {
        m28302a(cls, cls2, oVar, false);
    }

    /* renamed from: a */
    private <Model, Data> void m28302a(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull ModelLoaderFactory<? extends Model, ? extends Data> oVar, boolean z) {
        C2103b<?, ?> bVar = new C2103b<>(cls, cls2, oVar);
        List<C2103b<?, ?>> list = this.f13373c;
        list.add(z ? list.size() : 0, bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    /* renamed from: c */
    public synchronized <Model, Data> List<ModelLoaderFactory<? extends Model, ? extends Data>> m28297c(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull ModelLoaderFactory<? extends Model, ? extends Data> oVar) {
        List<ModelLoaderFactory<? extends Model, ? extends Data>> a;
        a = m28304a(cls, cls2);
        m28303a(cls, cls2, oVar);
        return a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    /* renamed from: a */
    public synchronized <Model, Data> List<ModelLoaderFactory<? extends Model, ? extends Data>> m28304a(@NonNull Class<Model> cls, @NonNull Class<Data> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<C2103b<?, ?>> it = this.f13373c.iterator();
        while (it.hasNext()) {
            C2103b<?, ?> next = it.next();
            if (next.m28295a(cls, cls2)) {
                it.remove();
                arrayList.add(m28306a(next));
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    /* renamed from: a */
    public synchronized <Model> List<ModelLoader<Model, ?>> m28305a(@NonNull Class<Model> cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (C2103b<?, ?> bVar : this.f13373c) {
                if (!this.f13375e.contains(bVar) && bVar.m28296a(cls)) {
                    this.f13375e.add(bVar);
                    arrayList.add(m28301b(bVar));
                    this.f13375e.remove(bVar);
                }
            }
        } finally {
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    /* renamed from: b */
    public synchronized List<Class<?>> m28300b(@NonNull Class<?> cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (C2103b<?, ?> bVar : this.f13373c) {
            if (!arrayList.contains(bVar.f13377a) && bVar.m28296a(cls)) {
                arrayList.add(bVar.f13377a);
            }
        }
        return arrayList;
    }

    @NonNull
    /* renamed from: b */
    public synchronized <Model, Data> ModelLoader<Model, Data> m28299b(@NonNull Class<Model> cls, @NonNull Class<Data> cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z = false;
            for (C2103b<?, ?> bVar : this.f13373c) {
                if (this.f13375e.contains(bVar)) {
                    z = true;
                } else if (bVar.m28295a(cls, cls2)) {
                    this.f13375e.add(bVar);
                    arrayList.add(m28301b(bVar));
                    this.f13375e.remove(bVar);
                }
            }
            if (arrayList.size() > 1) {
                return this.f13374d.m28294a(arrayList, this.f13376f);
            } else if (arrayList.size() == 1) {
                return (ModelLoader) arrayList.get(0);
            } else if (z) {
                return m28307a();
            } else {
                throw new Registry.NoModelLoaderAvailableException((Class<?>) cls, (Class<?>) cls2);
            }
        } finally {
        }
    }

    @NonNull
    /* renamed from: a */
    private <Model, Data> ModelLoaderFactory<Model, Data> m28306a(@NonNull C2103b<?, ?> bVar) {
        return (ModelLoaderFactory<Model, Data>) bVar.f13378b;
    }

    @NonNull
    /* renamed from: b */
    private <Model, Data> ModelLoader<Model, Data> m28301b(@NonNull C2103b<?, ?> bVar) {
        return (ModelLoader) C2280k.m27322a(bVar.f13378b.mo11767a(this));
    }

    @NonNull
    /* renamed from: a */
    private static <Model, Data> ModelLoader<Model, Data> m28307a() {
        return (ModelLoader<Model, Data>) f13372b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: MultiModelLoaderFactory.java */
    /* renamed from: com.bumptech.glide.load.b.r$b */
    /* loaded from: classes.dex */
    public static class C2103b<Model, Data> {

        /* renamed from: a */
        final Class<Data> f13377a;

        /* renamed from: b */
        final ModelLoaderFactory<? extends Model, ? extends Data> f13378b;

        /* renamed from: c */
        private final Class<Model> f13379c;

        public C2103b(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull ModelLoaderFactory<? extends Model, ? extends Data> oVar) {
            this.f13379c = cls;
            this.f13377a = cls2;
            this.f13378b = oVar;
        }

        /* renamed from: a */
        public boolean m28295a(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
            return m28296a(cls) && this.f13377a.isAssignableFrom(cls2);
        }

        /* renamed from: a */
        public boolean m28296a(@NonNull Class<?> cls) {
            return this.f13379c.isAssignableFrom(cls);
        }
    }

    /* compiled from: MultiModelLoaderFactory.java */
    /* renamed from: com.bumptech.glide.load.b.r$c */
    /* loaded from: classes.dex */
    static class C2104c {
        C2104c() {
        }

        @NonNull
        /* renamed from: a */
        public <Model, Data> MultiModelLoader<Model, Data> m28294a(@NonNull List<ModelLoader<Model, Data>> list, @NonNull C0534h.AbstractC0535a<List<Throwable>> aVar) {
            return new MultiModelLoader<>(list, aVar);
        }
    }

    /* compiled from: MultiModelLoaderFactory.java */
    /* renamed from: com.bumptech.glide.load.b.r$a */
    /* loaded from: classes.dex */
    private static class C2102a implements ModelLoader<Object, Object> {
        @Override // com.bumptech.glide.load.p144b.ModelLoader
        @Nullable
        /* renamed from: a */
        public ModelLoader.C2098a<Object> mo11769a(@NonNull Object obj, int i, int i2, @NonNull Options fVar) {
            return null;
        }

        @Override // com.bumptech.glide.load.p144b.ModelLoader
        /* renamed from: a */
        public boolean mo11770a(@NonNull Object obj) {
            return false;
        }

        C2102a() {
        }
    }
}
