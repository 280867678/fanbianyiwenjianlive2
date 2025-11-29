package com.bumptech.glide.load.p250c;

import android.support.p025v4.p033f.C0357k;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p250c.ModelLoader;
import com.bumptech.glide.p241g.C2725j;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* renamed from: com.bumptech.glide.load.c.r */
/* loaded from: classes.dex */
public class MultiModelLoaderFactory {

    /* renamed from: a */
    private static final C2851c f14165a = new C2851c();

    /* renamed from: b */
    private static final ModelLoader<Object, Object> f14166b = new C2849a();

    /* renamed from: c */
    private final List<C2850b<?, ?>> f14167c;

    /* renamed from: d */
    private final C2851c f14168d;

    /* renamed from: e */
    private final Set<C2850b<?, ?>> f14169e;

    /* renamed from: f */
    private final C0357k.AbstractC0358a<List<Throwable>> f14170f;

    public MultiModelLoaderFactory(C0357k.AbstractC0358a<List<Throwable>> aVar) {
        this(aVar, f14165a);
    }

    MultiModelLoaderFactory(C0357k.AbstractC0358a<List<Throwable>> aVar, C2851c cVar) {
        this.f14167c = new ArrayList();
        this.f14169e = new HashSet();
        this.f14170f = aVar;
        this.f14168d = cVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized <Model, Data> void m10720a(Class<Model> cls, Class<Data> cls2, ModelLoaderFactory<? extends Model, ? extends Data> oVar) {
        m10719a(cls, cls2, oVar, true);
    }

    /* renamed from: a */
    private <Model, Data> void m10719a(Class<Model> cls, Class<Data> cls2, ModelLoaderFactory<? extends Model, ? extends Data> oVar, boolean z) {
        C2850b<?, ?> bVar = new C2850b<>(cls, cls2, oVar);
        List<C2850b<?, ?>> list = this.f14167c;
        list.add(z ? list.size() : 0, bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized <Model> List<ModelLoader<Model, ?>> m10722a(Class<Model> cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (C2850b<?, ?> bVar : this.f14167c) {
                if (!this.f14169e.contains(bVar) && bVar.m10717a(cls)) {
                    this.f14169e.add(bVar);
                    arrayList.add(m10723a(bVar));
                    this.f14169e.remove(bVar);
                }
            }
        } finally {
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public synchronized List<Class<?>> m10718b(Class<?> cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (C2850b<?, ?> bVar : this.f14167c) {
            if (!arrayList.contains(bVar.f14171a) && bVar.m10717a(cls)) {
                arrayList.add(bVar.f14171a);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public synchronized <Model, Data> ModelLoader<Model, Data> m10721a(Class<Model> cls, Class<Data> cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z = false;
            for (C2850b<?, ?> bVar : this.f14167c) {
                if (this.f14169e.contains(bVar)) {
                    z = true;
                } else if (bVar.m10716a(cls, cls2)) {
                    this.f14169e.add(bVar);
                    arrayList.add(m10723a(bVar));
                    this.f14169e.remove(bVar);
                }
            }
            if (arrayList.size() > 1) {
                return this.f14168d.m10715a(arrayList, this.f14170f);
            } else if (arrayList.size() == 1) {
                return (ModelLoader) arrayList.get(0);
            } else if (z) {
                return m10724a();
            } else {
                throw new Registry.C2730c(cls, cls2);
            }
        } finally {
        }
    }

    /* renamed from: a */
    private <Model, Data> ModelLoader<Model, Data> m10723a(C2850b<?, ?> bVar) {
        return (ModelLoader) C2725j.m11214a(bVar.f14172b.mo10692a(this));
    }

    /* renamed from: a */
    private static <Model, Data> ModelLoader<Model, Data> m10724a() {
        return (ModelLoader<Model, Data>) f14166b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: MultiModelLoaderFactory.java */
    /* renamed from: com.bumptech.glide.load.c.r$b */
    /* loaded from: classes.dex */
    public static class C2850b<Model, Data> {

        /* renamed from: a */
        final Class<Data> f14171a;

        /* renamed from: b */
        final ModelLoaderFactory<? extends Model, ? extends Data> f14172b;

        /* renamed from: c */
        private final Class<Model> f14173c;

        public C2850b(Class<Model> cls, Class<Data> cls2, ModelLoaderFactory<? extends Model, ? extends Data> oVar) {
            this.f14173c = cls;
            this.f14171a = cls2;
            this.f14172b = oVar;
        }

        /* renamed from: a */
        public boolean m10716a(Class<?> cls, Class<?> cls2) {
            return m10717a(cls) && this.f14171a.isAssignableFrom(cls2);
        }

        /* renamed from: a */
        public boolean m10717a(Class<?> cls) {
            return this.f14173c.isAssignableFrom(cls);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MultiModelLoaderFactory.java */
    /* renamed from: com.bumptech.glide.load.c.r$c */
    /* loaded from: classes.dex */
    public static class C2851c {
        C2851c() {
        }

        /* renamed from: a */
        public <Model, Data> MultiModelLoader<Model, Data> m10715a(List<ModelLoader<Model, Data>> list, C0357k.AbstractC0358a<List<Throwable>> aVar) {
            return new MultiModelLoader<>(list, aVar);
        }
    }

    /* compiled from: MultiModelLoaderFactory.java */
    /* renamed from: com.bumptech.glide.load.c.r$a */
    /* loaded from: classes.dex */
    private static class C2849a implements ModelLoader<Object, Object> {
        @Override // com.bumptech.glide.load.p250c.ModelLoader
        /* renamed from: a */
        public ModelLoader.C2845a<Object> mo10693a(Object obj, int i, int i2, Options jVar) {
            return null;
        }

        @Override // com.bumptech.glide.load.p250c.ModelLoader
        /* renamed from: a */
        public boolean mo10694a(Object obj) {
            return false;
        }

        C2849a() {
        }
    }
}
