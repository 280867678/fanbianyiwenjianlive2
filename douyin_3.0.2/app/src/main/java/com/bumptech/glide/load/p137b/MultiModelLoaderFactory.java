package com.bumptech.glide.load.p137b;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.p029h.C0414h;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p137b.ModelLoader;
import com.bumptech.glide.util.C1995k;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: com.bumptech.glide.load.b.r */
/* loaded from: classes.dex */
public class MultiModelLoaderFactory {

    /* renamed from: a */
    private static final C1820c f11627a = new C1820c();

    /* renamed from: b */
    private static final ModelLoader<Object, Object> f11628b = new C1818a();

    /* renamed from: c */
    private final List<C1819b<?, ?>> f11629c;

    /* renamed from: d */
    private final C1820c f11630d;

    /* renamed from: e */
    private final Set<C1819b<?, ?>> f11631e;

    /* renamed from: f */
    private final C0414h.AbstractC0415a<List<Throwable>> f11632f;

    public MultiModelLoaderFactory(@NonNull C0414h.AbstractC0415a<List<Throwable>> aVar) {
        this(aVar, f11627a);
    }

    @VisibleForTesting
    MultiModelLoaderFactory(@NonNull C0414h.AbstractC0415a<List<Throwable>> aVar, @NonNull C1820c cVar) {
        this.f11629c = new ArrayList();
        this.f11631e = new HashSet();
        this.f11632f = aVar;
        this.f11630d = cVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized <Model, Data> void m25170a(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull ModelLoaderFactory<? extends Model, ? extends Data> oVar) {
        m25169a(cls, cls2, oVar, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public synchronized <Model, Data> void m25165b(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull ModelLoaderFactory<? extends Model, ? extends Data> oVar) {
        m25169a(cls, cls2, oVar, false);
    }

    /* renamed from: a */
    private <Model, Data> void m25169a(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull ModelLoaderFactory<? extends Model, ? extends Data> oVar, boolean z) {
        C1819b<?, ?> bVar = new C1819b<>(cls, cls2, oVar);
        List<C1819b<?, ?>> list = this.f11629c;
        list.add(z ? list.size() : 0, bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    /* renamed from: c */
    public synchronized <Model, Data> List<ModelLoaderFactory<? extends Model, ? extends Data>> m25164c(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull ModelLoaderFactory<? extends Model, ? extends Data> oVar) {
        List<ModelLoaderFactory<? extends Model, ? extends Data>> a;
        a = m25171a(cls, cls2);
        m25170a(cls, cls2, oVar);
        return a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    /* renamed from: a */
    public synchronized <Model, Data> List<ModelLoaderFactory<? extends Model, ? extends Data>> m25171a(@NonNull Class<Model> cls, @NonNull Class<Data> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<C1819b<?, ?>> it = this.f11629c.iterator();
        while (it.hasNext()) {
            C1819b<?, ?> next = it.next();
            if (next.m25162a(cls, cls2)) {
                it.remove();
                arrayList.add(m25173a(next));
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    /* renamed from: a */
    public synchronized <Model> List<ModelLoader<Model, ?>> m25172a(@NonNull Class<Model> cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (C1819b<?, ?> bVar : this.f11629c) {
                if (!this.f11631e.contains(bVar) && bVar.m25163a(cls)) {
                    this.f11631e.add(bVar);
                    arrayList.add(m25168b(bVar));
                    this.f11631e.remove(bVar);
                }
            }
        } finally {
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    /* renamed from: b */
    public synchronized List<Class<?>> m25167b(@NonNull Class<?> cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (C1819b<?, ?> bVar : this.f11629c) {
            if (!arrayList.contains(bVar.f11633a) && bVar.m25163a(cls)) {
                arrayList.add(bVar.f11633a);
            }
        }
        return arrayList;
    }

    @NonNull
    /* renamed from: b */
    public synchronized <Model, Data> ModelLoader<Model, Data> m25166b(@NonNull Class<Model> cls, @NonNull Class<Data> cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z = false;
            for (C1819b<?, ?> bVar : this.f11629c) {
                if (this.f11631e.contains(bVar)) {
                    z = true;
                } else if (bVar.m25162a(cls, cls2)) {
                    this.f11631e.add(bVar);
                    arrayList.add(m25168b(bVar));
                    this.f11631e.remove(bVar);
                }
            }
            if (arrayList.size() > 1) {
                return this.f11630d.m25161a(arrayList, this.f11632f);
            } else if (arrayList.size() == 1) {
                return (ModelLoader) arrayList.get(0);
            } else if (z) {
                return m25174a();
            } else {
                throw new Registry.NoModelLoaderAvailableException((Class<?>) cls, (Class<?>) cls2);
            }
        } finally {
        }
    }

    @NonNull
    /* renamed from: a */
    private <Model, Data> ModelLoaderFactory<Model, Data> m25173a(@NonNull C1819b<?, ?> bVar) {
        return (ModelLoaderFactory<Model, Data>) bVar.f11634b;
    }

    @NonNull
    /* renamed from: b */
    private <Model, Data> ModelLoader<Model, Data> m25168b(@NonNull C1819b<?, ?> bVar) {
        return (ModelLoader) C1995k.m24189a(bVar.f11634b.mo9387a(this));
    }

    @NonNull
    /* renamed from: a */
    private static <Model, Data> ModelLoader<Model, Data> m25174a() {
        return (ModelLoader<Model, Data>) f11628b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: MultiModelLoaderFactory.java */
    /* renamed from: com.bumptech.glide.load.b.r$b */
    /* loaded from: classes.dex */
    public static class C1819b<Model, Data> {

        /* renamed from: a */
        final Class<Data> f11633a;

        /* renamed from: b */
        final ModelLoaderFactory<? extends Model, ? extends Data> f11634b;

        /* renamed from: c */
        private final Class<Model> f11635c;

        public C1819b(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull ModelLoaderFactory<? extends Model, ? extends Data> oVar) {
            this.f11635c = cls;
            this.f11633a = cls2;
            this.f11634b = oVar;
        }

        /* renamed from: a */
        public boolean m25162a(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
            return m25163a(cls) && this.f11633a.isAssignableFrom(cls2);
        }

        /* renamed from: a */
        public boolean m25163a(@NonNull Class<?> cls) {
            return this.f11635c.isAssignableFrom(cls);
        }
    }

    /* compiled from: MultiModelLoaderFactory.java */
    /* renamed from: com.bumptech.glide.load.b.r$c */
    /* loaded from: classes.dex */
    static class C1820c {
        C1820c() {
        }

        @NonNull
        /* renamed from: a */
        public <Model, Data> MultiModelLoader<Model, Data> m25161a(@NonNull List<ModelLoader<Model, Data>> list, @NonNull C0414h.AbstractC0415a<List<Throwable>> aVar) {
            return new MultiModelLoader<>(list, aVar);
        }
    }

    /* compiled from: MultiModelLoaderFactory.java */
    /* renamed from: com.bumptech.glide.load.b.r$a */
    /* loaded from: classes.dex */
    private static class C1818a implements ModelLoader<Object, Object> {
        @Override // com.bumptech.glide.load.p137b.ModelLoader
        @Nullable
        /* renamed from: a */
        public ModelLoader.C1814a<Object> mo9389a(@NonNull Object obj, int i, int i2, @NonNull Options fVar) {
            return null;
        }

        @Override // com.bumptech.glide.load.p137b.ModelLoader
        /* renamed from: a */
        public boolean mo9390a(@NonNull Object obj) {
            return false;
        }

        C1818a() {
        }
    }
}
