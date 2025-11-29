package d.b.a.q.q;

import a.b.a.g0;
import a.b.a.h0;
import a.b.a.w0;
import a.b.v.l.p;
import d.b.a.j;
import d.b.a.q.k;
import d.b.a.q.q.n;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: MultiModelLoaderFactory.java */
/* loaded from: classes.dex */
public class r {

    /* renamed from: e  reason: collision with root package name */
    private static final c f6885e = new c();

    /* renamed from: f  reason: collision with root package name */
    private static final n<Object, Object> f6886f = new a();

    /* renamed from: a  reason: collision with root package name */
    private final List<b<?, ?>> f6887a;

    /* renamed from: b  reason: collision with root package name */
    private final c f6888b;

    /* renamed from: c  reason: collision with root package name */
    private final Set<b<?, ?>> f6889c;

    /* renamed from: d  reason: collision with root package name */
    private final p.a<List<Throwable>> f6890d;

    /* compiled from: MultiModelLoaderFactory.java */
    /* loaded from: classes.dex */
    private static class a implements n<Object, Object> {
        a() {
        }

        @Override // d.b.a.q.q.n
        @h0
        public n.a<Object> a(@g0 Object obj, int i2, int i3, @g0 k kVar) {
            return null;
        }

        @Override // d.b.a.q.q.n
        public boolean a(@g0 Object obj) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: MultiModelLoaderFactory.java */
    /* loaded from: classes.dex */
    public static class b<Model, Data> {

        /* renamed from: a  reason: collision with root package name */
        private final Class<Model> f6891a;

        /* renamed from: b  reason: collision with root package name */
        final Class<Data> f6892b;

        /* renamed from: c  reason: collision with root package name */
        final o<? extends Model, ? extends Data> f6893c;

        public b(@g0 Class<Model> cls, @g0 Class<Data> cls2, @g0 o<? extends Model, ? extends Data> oVar) {
            this.f6891a = cls;
            this.f6892b = cls2;
            this.f6893c = oVar;
        }

        public boolean a(@g0 Class<?> cls, @g0 Class<?> cls2) {
            return a(cls) && this.f6892b.isAssignableFrom(cls2);
        }

        public boolean a(@g0 Class<?> cls) {
            return this.f6891a.isAssignableFrom(cls);
        }
    }

    /* compiled from: MultiModelLoaderFactory.java */
    /* loaded from: classes.dex */
    static class c {
        c() {
        }

        @g0
        public <Model, Data> q<Model, Data> a(@g0 List<n<Model, Data>> list, @g0 p.a<List<Throwable>> aVar) {
            return new q<>(list, aVar);
        }
    }

    public r(@g0 p.a<List<Throwable>> aVar) {
        this(aVar, f6885e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized <Model, Data> void a(@g0 Class<Model> cls, @g0 Class<Data> cls2, @g0 o<? extends Model, ? extends Data> oVar) {
        a(cls, cls2, oVar, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized <Model, Data> void b(@g0 Class<Model> cls, @g0 Class<Data> cls2, @g0 o<? extends Model, ? extends Data> oVar) {
        a(cls, cls2, oVar, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @g0
    public synchronized <Model, Data> List<o<? extends Model, ? extends Data>> c(@g0 Class<Model> cls, @g0 Class<Data> cls2, @g0 o<? extends Model, ? extends Data> oVar) {
        List<o<? extends Model, ? extends Data>> b2;
        b2 = b(cls, cls2);
        a(cls, cls2, oVar);
        return b2;
    }

    @w0
    r(@g0 p.a<List<Throwable>> aVar, @g0 c cVar) {
        this.f6887a = new ArrayList();
        this.f6889c = new HashSet();
        this.f6890d = aVar;
        this.f6888b = cVar;
    }

    private <Model, Data> void a(@g0 Class<Model> cls, @g0 Class<Data> cls2, @g0 o<? extends Model, ? extends Data> oVar, boolean z) {
        b<?, ?> bVar = new b<>(cls, cls2, oVar);
        List<b<?, ?>> list = this.f6887a;
        list.add(z ? list.size() : 0, bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @g0
    public synchronized <Model, Data> List<o<? extends Model, ? extends Data>> b(@g0 Class<Model> cls, @g0 Class<Data> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<b<?, ?>> it = this.f6887a.iterator();
        while (it.hasNext()) {
            b<?, ?> next = it.next();
            if (next.a(cls, cls2)) {
                it.remove();
                arrayList.add(b(next));
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @g0
    public synchronized <Model> List<n<Model, ?>> a(@g0 Class<Model> cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (b<?, ?> bVar : this.f6887a) {
                if (!this.f6889c.contains(bVar) && bVar.a(cls)) {
                    this.f6889c.add(bVar);
                    arrayList.add(a(bVar));
                    this.f6889c.remove(bVar);
                }
            }
        } catch (Throwable th) {
            this.f6889c.clear();
            throw th;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @g0
    public synchronized List<Class<?>> b(@g0 Class<?> cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (b<?, ?> bVar : this.f6887a) {
            if (!arrayList.contains(bVar.f6892b) && bVar.a(cls)) {
                arrayList.add(bVar.f6892b);
            }
        }
        return arrayList;
    }

    @g0
    private <Model, Data> o<Model, Data> b(@g0 b<?, ?> bVar) {
        return (o<Model, Data>) bVar.f6893c;
    }

    @g0
    public synchronized <Model, Data> n<Model, Data> a(@g0 Class<Model> cls, @g0 Class<Data> cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z = false;
            for (b<?, ?> bVar : this.f6887a) {
                if (this.f6889c.contains(bVar)) {
                    z = true;
                } else if (bVar.a(cls, cls2)) {
                    this.f6889c.add(bVar);
                    arrayList.add(a(bVar));
                    this.f6889c.remove(bVar);
                }
            }
            if (arrayList.size() > 1) {
                return this.f6888b.a(arrayList, this.f6890d);
            } else if (arrayList.size() == 1) {
                return (n) arrayList.get(0);
            } else if (z) {
                return a();
            } else {
                throw new j.c(cls, cls2);
            }
        } catch (Throwable th) {
            this.f6889c.clear();
            throw th;
        }
    }

    @g0
    private <Model, Data> n<Model, Data> a(@g0 b<?, ?> bVar) {
        return (n) d.b.a.w.j.a(bVar.f6893c.a(this));
    }

    @g0
    private static <Model, Data> n<Model, Data> a() {
        return (n<Model, Data>) f6886f;
    }
}
