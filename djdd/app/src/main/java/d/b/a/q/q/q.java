package d.b.a.q.q;

import a.b.a.g0;
import a.b.a.h0;
import a.b.v.l.p;
import d.b.a.i;
import d.b.a.q.h;
import d.b.a.q.k;
import d.b.a.q.o.d;
import d.b.a.q.q.n;
import d.b.a.w.j;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: MultiModelLoader.java */
/* loaded from: classes.dex */
class q<Model, Data> implements n<Model, Data> {

    /* renamed from: a  reason: collision with root package name */
    private final List<n<Model, Data>> f6877a;

    /* renamed from: b  reason: collision with root package name */
    private final p.a<List<Throwable>> f6878b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public q(@g0 List<n<Model, Data>> list, @g0 p.a<List<Throwable>> aVar) {
        this.f6877a = list;
        this.f6878b = aVar;
    }

    @Override // d.b.a.q.q.n
    public n.a<Data> a(@g0 Model model, int i2, int i3, @g0 k kVar) {
        n.a<Data> a2;
        int size = this.f6877a.size();
        ArrayList arrayList = new ArrayList(size);
        h hVar = null;
        for (int i4 = 0; i4 < size; i4++) {
            n<Model, Data> nVar = this.f6877a.get(i4);
            if (nVar.a(model) && (a2 = nVar.a(model, i2, i3, kVar)) != null) {
                hVar = a2.f6870a;
                arrayList.add(a2.f6872c);
            }
        }
        if (arrayList.isEmpty() || hVar == null) {
            return null;
        }
        return new n.a<>(hVar, new a(arrayList, this.f6878b));
    }

    public String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.f6877a.toArray()) + '}';
    }

    /* compiled from: MultiModelLoader.java */
    /* loaded from: classes.dex */
    static class a<Data> implements d<Data>, d.a<Data> {

        /* renamed from: a  reason: collision with root package name */
        private final List<d<Data>> f6879a;

        /* renamed from: b  reason: collision with root package name */
        private final p.a<List<Throwable>> f6880b;

        /* renamed from: c  reason: collision with root package name */
        private int f6881c = 0;

        /* renamed from: d  reason: collision with root package name */
        private i f6882d;

        /* renamed from: e  reason: collision with root package name */
        private d.a<? super Data> f6883e;
        @h0

        /* renamed from: f  reason: collision with root package name */
        private List<Throwable> f6884f;

        a(@g0 List<d<Data>> list, @g0 p.a<List<Throwable>> aVar) {
            this.f6880b = aVar;
            j.a(list);
            this.f6879a = list;
        }

        private void d() {
            if (this.f6881c < this.f6879a.size() - 1) {
                this.f6881c++;
                a(this.f6882d, this.f6883e);
                return;
            }
            j.a(this.f6884f);
            this.f6883e.a((Exception) new d.b.a.q.p.p("Fetch failed", new ArrayList(this.f6884f)));
        }

        @Override // d.b.a.q.o.d
        public void a(@g0 i iVar, @g0 d.a<? super Data> aVar) {
            this.f6882d = iVar;
            this.f6883e = aVar;
            this.f6884f = this.f6880b.a();
            this.f6879a.get(this.f6881c).a(iVar, this);
        }

        @Override // d.b.a.q.o.d
        public void b() {
            List<Throwable> list = this.f6884f;
            if (list != null) {
                this.f6880b.a(list);
            }
            this.f6884f = null;
            for (d<Data> dVar : this.f6879a) {
                dVar.b();
            }
        }

        @Override // d.b.a.q.o.d
        @g0
        public d.b.a.q.a c() {
            return this.f6879a.get(0).c();
        }

        @Override // d.b.a.q.o.d
        public void cancel() {
            for (d<Data> dVar : this.f6879a) {
                dVar.cancel();
            }
        }

        @Override // d.b.a.q.o.d
        @g0
        public Class<Data> a() {
            return this.f6879a.get(0).a();
        }

        @Override // d.b.a.q.o.d.a
        public void a(@h0 Data data) {
            if (data != null) {
                this.f6883e.a((d.a<? super Data>) data);
            } else {
                d();
            }
        }

        @Override // d.b.a.q.o.d.a
        public void a(@g0 Exception exc) {
            ((List) j.a(this.f6884f)).add(exc);
            d();
        }
    }

    @Override // d.b.a.q.q.n
    public boolean a(@g0 Model model) {
        for (n<Model, Data> nVar : this.f6877a) {
            if (nVar.a(model)) {
                return true;
            }
        }
        return false;
    }
}
