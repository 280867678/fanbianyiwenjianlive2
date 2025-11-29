package tencent.p429n2;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import tencent.p085c2.Registry;
import tencent.p212g2.Options;
import tencent.p427n0.Pools;
import tencent.p429n2.ModelLoader;

/* renamed from: tencent.n2.r */
/* loaded from: classes.dex */
public class MultiModelLoaderFactory {

    /* renamed from: e */
    public static final C3370c f14238e = new C3370c();

    /* renamed from: f */
    public static final ModelLoader<Object, Object> f14239f = new C3368a();

    /* renamed from: b */
    public final C3370c f14241b;

    /* renamed from: d */
    public final Pools<List<Throwable>> f14243d;

    /* renamed from: a */
    public final List<C3369b<?, ?>> f14240a = new ArrayList();

    /* renamed from: c */
    public final Set<C3369b<?, ?>> f14242c = new HashSet();

    /* compiled from: MultiModelLoaderFactory.java */
    /* renamed from: tencent.n2.r$a */
    /* loaded from: classes.dex */
    public static class C3368a implements ModelLoader<Object, Object> {
        @Override // tencent.p429n2.ModelLoader
        /* renamed from: a */
        public ModelLoader.C3364a<Object> mo99a(Object obj, int i, int i2, Options oVar) {
            return null;
        }

        @Override // tencent.p429n2.ModelLoader
        /* renamed from: b */
        public boolean mo98b(Object obj) {
            return false;
        }
    }

    /* compiled from: MultiModelLoaderFactory.java */
    /* renamed from: tencent.n2.r$b */
    /* loaded from: classes.dex */
    public static class C3369b<Model, Data> {

        /* renamed from: a */
        public final Class<Model> f14244a;

        /* renamed from: b */
        public final Class<Data> f14245b;

        /* renamed from: c */
        public final ModelLoaderFactory<? extends Model, ? extends Data> f14246c;

        public C3369b(Class<Model> cls, Class<Data> cls2, ModelLoaderFactory<? extends Model, ? extends Data> oVar) {
            this.f14244a = cls;
            this.f14245b = cls2;
            this.f14246c = oVar;
        }

        /* renamed from: a */
        public boolean m6878a(Class<?> cls, Class<?> cls2) {
            return this.f14244a.isAssignableFrom(cls) && this.f14245b.isAssignableFrom(cls2);
        }
    }

    /* compiled from: MultiModelLoaderFactory.java */
    /* renamed from: tencent.n2.r$c */
    /* loaded from: classes.dex */
    public static class C3370c {
    }

    public MultiModelLoaderFactory(Pools<List<Throwable>> cVar) {
        C3370c cVar2 = f14238e;
        this.f14243d = cVar;
        this.f14241b = cVar2;
    }

    /* renamed from: a */
    public synchronized <Model, Data> void m6884a(Class<Model> cls, Class<Data> cls2, ModelLoaderFactory<? extends Model, ? extends Data> oVar) {
        C3369b<?, ?> bVar = new C3369b<>(cls, cls2, oVar);
        List<C3369b<?, ?>> list = this.f14240a;
        list.add(list.size(), bVar);
    }

    /* renamed from: b */
    public final <Model, Data> ModelLoader<Model, Data> m6883b(C3369b<?, ?> bVar) {
        ModelLoader<Model, Data> nVar = (ModelLoader<Model, Data>) bVar.f14246c.mo97b(this);
        Objects.requireNonNull(nVar, "Argument must not be null");
        return nVar;
    }

    /* renamed from: c */
    public synchronized <Model, Data> ModelLoader<Model, Data> m6882c(Class<Model> cls, Class<Data> cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z = false;
            for (C3369b<?, ?> bVar : this.f14240a) {
                if (this.f14242c.contains(bVar)) {
                    z = true;
                } else if (bVar.m6878a(cls, cls2)) {
                    this.f14242c.add(bVar);
                    arrayList.add(m6883b(bVar));
                    this.f14242c.remove(bVar);
                }
            }
            if (arrayList.size() > 1) {
                C3370c cVar = this.f14241b;
                Pools<List<Throwable>> cVar2 = this.f14243d;
                Objects.requireNonNull(cVar);
                return new MultiModelLoader(arrayList, cVar2);
            } else if (arrayList.size() == 1) {
                return (ModelLoader) arrayList.get(0);
            } else if (z) {
                return (ModelLoader<Model, Data>) f14239f;
            } else {
                throw new Registry.C1233c((Class<?>) cls, (Class<?>) cls2);
            }
        } catch (Throwable th) {
            this.f14242c.clear();
            throw th;
        }
    }

    /* renamed from: d */
    public synchronized <Model> List<ModelLoader<Model, ?>> m6881d(Class<Model> cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (C3369b<?, ?> bVar : this.f14240a) {
                if (!this.f14242c.contains(bVar) && bVar.f14244a.isAssignableFrom(cls)) {
                    this.f14242c.add(bVar);
                    ModelLoader<? extends Object, ? extends Object> b = bVar.f14246c.mo97b(this);
                    Objects.requireNonNull(b, "Argument must not be null");
                    arrayList.add(b);
                    this.f14242c.remove(bVar);
                }
            }
        } catch (Throwable th) {
            this.f14242c.clear();
            throw th;
        }
        return arrayList;
    }

    /* renamed from: e */
    public synchronized List<Class<?>> m6880e(Class<?> cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (C3369b<?, ?> bVar : this.f14240a) {
            if (!arrayList.contains(bVar.f14245b) && bVar.f14244a.isAssignableFrom(cls)) {
                arrayList.add(bVar.f14245b);
            }
        }
        return arrayList;
    }

    /* renamed from: f */
    public synchronized <Model, Data> List<ModelLoaderFactory<? extends Model, ? extends Data>> m6879f(Class<Model> cls, Class<Data> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<C3369b<?, ?>> it = this.f14240a.iterator();
        while (it.hasNext()) {
            C3369b<?, ?> next = it.next();
            if (next.m6878a(cls, cls2)) {
                it.remove();
                arrayList.add(next.f14246c);
            }
        }
        return arrayList;
    }
}
