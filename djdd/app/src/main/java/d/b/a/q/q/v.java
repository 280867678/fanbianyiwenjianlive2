package d.b.a.q.q;

import a.b.a.g0;
import d.b.a.i;
import d.b.a.q.k;
import d.b.a.q.o.d;
import d.b.a.q.q.n;

/* compiled from: UnitModelLoader.java */
/* loaded from: classes.dex */
public class v<Model> implements n<Model, Model> {

    /* renamed from: a  reason: collision with root package name */
    private static final v<?> f6904a = new v<>();

    /* compiled from: UnitModelLoader.java */
    /* loaded from: classes.dex */
    public static class a<Model> implements o<Model, Model> {

        /* renamed from: a  reason: collision with root package name */
        private static final a<?> f6905a = new a<>();

        public static <T> a<T> b() {
            return (a<T>) f6905a;
        }

        @Override // d.b.a.q.q.o
        @g0
        public n<Model, Model> a(r rVar) {
            return v.a();
        }

        @Override // d.b.a.q.q.o
        public void a() {
        }
    }

    /* compiled from: UnitModelLoader.java */
    /* loaded from: classes.dex */
    private static class b<Model> implements d<Model> {

        /* renamed from: a  reason: collision with root package name */
        private final Model f6906a;

        b(Model model) {
            this.f6906a = model;
        }

        @Override // d.b.a.q.o.d
        public void a(@g0 i iVar, @g0 d.a<? super Model> aVar) {
            aVar.a((d.a<? super Model>) ((Model) this.f6906a));
        }

        @Override // d.b.a.q.o.d
        public void b() {
        }

        @Override // d.b.a.q.o.d
        @g0
        public d.b.a.q.a c() {
            return d.b.a.q.a.LOCAL;
        }

        @Override // d.b.a.q.o.d
        public void cancel() {
        }

        @Override // d.b.a.q.o.d
        @g0
        public Class<Model> a() {
            return (Class<Model>) this.f6906a.getClass();
        }
    }

    public static <T> v<T> a() {
        return (v<T>) f6904a;
    }

    @Override // d.b.a.q.q.n
    public boolean a(@g0 Model model) {
        return true;
    }

    @Override // d.b.a.q.q.n
    public n.a<Model> a(@g0 Model model, int i2, int i3, @g0 k kVar) {
        return new n.a<>(new d.b.a.v.d(model), new b(model));
    }
}
