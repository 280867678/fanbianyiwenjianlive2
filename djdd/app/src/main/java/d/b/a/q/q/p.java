package d.b.a.q.q;

import a.b.a.g0;
import a.b.a.h0;
import a.b.v.l.p;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: ModelLoaderRegistry.java */
/* loaded from: classes.dex */
public class p {

    /* renamed from: a  reason: collision with root package name */
    private final r f6873a;

    /* renamed from: b  reason: collision with root package name */
    private final a f6874b;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ModelLoaderRegistry.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final Map<Class<?>, C0177a<?>> f6875a = new HashMap();

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: ModelLoaderRegistry.java */
        /* renamed from: d.b.a.q.q.p$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0177a<Model> {

            /* renamed from: a  reason: collision with root package name */
            final List<n<Model, ?>> f6876a;

            public C0177a(List<n<Model, ?>> list) {
                this.f6876a = list;
            }
        }

        a() {
        }

        public void a() {
            this.f6875a.clear();
        }

        public <Model> void a(Class<Model> cls, List<n<Model, ?>> list) {
            if (this.f6875a.put(cls, new C0177a<>(list)) != null) {
                throw new IllegalStateException("Already cached loaders for model: " + cls);
            }
        }

        @h0
        public <Model> List<n<Model, ?>> a(Class<Model> cls) {
            C0177a<?> aVar = this.f6875a.get(cls);
            if (aVar == null) {
                return null;
            }
            return (List<n<Model, ?>>) aVar.f6876a;
        }
    }

    public p(@g0 p.a<List<Throwable>> aVar) {
        this(new r(aVar));
    }

    public synchronized <Model, Data> void a(@g0 Class<Model> cls, @g0 Class<Data> cls2, @g0 o<? extends Model, ? extends Data> oVar) {
        this.f6873a.a(cls, cls2, oVar);
        this.f6874b.a();
    }

    public synchronized <Model, Data> void b(@g0 Class<Model> cls, @g0 Class<Data> cls2, @g0 o<? extends Model, ? extends Data> oVar) {
        this.f6873a.b(cls, cls2, oVar);
        this.f6874b.a();
    }

    public synchronized <Model, Data> void c(@g0 Class<Model> cls, @g0 Class<Data> cls2, @g0 o<? extends Model, ? extends Data> oVar) {
        a((List) this.f6873a.c(cls, cls2, oVar));
        this.f6874b.a();
    }

    private p(@g0 r rVar) {
        this.f6874b = new a();
        this.f6873a = rVar;
    }

    private <Model, Data> void a(@g0 List<o<? extends Model, ? extends Data>> list) {
        for (o<? extends Model, ? extends Data> oVar : list) {
            oVar.a();
        }
    }

    public synchronized <Model, Data> void b(@g0 Class<Model> cls, @g0 Class<Data> cls2) {
        a((List) this.f6873a.b(cls, cls2));
        this.f6874b.a();
    }

    @g0
    public synchronized <A> List<n<A, ?>> a(@g0 A a2) {
        ArrayList arrayList;
        List<n<A, ?>> b2 = b((Class) b(a2));
        int size = b2.size();
        arrayList = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            n<A, ?> nVar = b2.get(i2);
            if (nVar.a(a2)) {
                arrayList.add(nVar);
            }
        }
        return arrayList;
    }

    @g0
    private <A> List<n<A, ?>> b(@g0 Class<A> cls) {
        List<n<A, ?>> a2 = this.f6874b.a(cls);
        if (a2 != null) {
            return a2;
        }
        List<n<A, ?>> unmodifiableList = Collections.unmodifiableList(this.f6873a.a(cls));
        this.f6874b.a(cls, unmodifiableList);
        return unmodifiableList;
    }

    @g0
    private static <A> Class<A> b(@g0 A a2) {
        return (Class<A>) a2.getClass();
    }

    public synchronized <Model, Data> n<Model, Data> a(@g0 Class<Model> cls, @g0 Class<Data> cls2) {
        return this.f6873a.a(cls, cls2);
    }

    @g0
    public synchronized List<Class<?>> a(@g0 Class<?> cls) {
        return this.f6873a.b(cls);
    }
}
