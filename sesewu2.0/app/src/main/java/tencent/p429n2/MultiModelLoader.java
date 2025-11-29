package tencent.p429n2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import tencent.p085c2.Priority;
import tencent.p212g2.DataSource;
import tencent.p212g2.Key;
import tencent.p212g2.Options;
import tencent.p243h2.DataFetcher;
import tencent.p305j2.GlideException;
import tencent.p427n0.Pools;
import tencent.p429n2.ModelLoader;
import tencent.p583s1.outline;

/* renamed from: tencent.n2.q */
/* loaded from: classes.dex */
public class MultiModelLoader<Model, Data> implements ModelLoader<Model, Data> {

    /* renamed from: a */
    public final List<ModelLoader<Model, Data>> f14229a;

    /* renamed from: b */
    public final Pools<List<Throwable>> f14230b;

    /* compiled from: MultiModelLoader.java */
    /* renamed from: tencent.n2.q$a */
    /* loaded from: classes.dex */
    public static class C3367a<Data> implements DataFetcher<Data>, DataFetcher.AbstractC2222a<Data> {

        /* renamed from: a */
        public final List<DataFetcher<Data>> f14231a;

        /* renamed from: b */
        public final Pools<List<Throwable>> f14232b;

        /* renamed from: c */
        public int f14233c;

        /* renamed from: d */
        public Priority f14234d;

        /* renamed from: e */
        public DataFetcher.AbstractC2222a<? super Data> f14235e;

        /* renamed from: f */
        public List<Throwable> f14236f;

        /* renamed from: g */
        public boolean f14237g;

        public C3367a(List<DataFetcher<Data>> list, Pools<List<Throwable>> cVar) {
            this.f14232b = cVar;
            if (!list.isEmpty()) {
                this.f14231a = list;
                this.f14233c = 0;
                return;
            }
            throw new IllegalArgumentException("Must not be empty.");
        }

        @Override // tencent.p243h2.DataFetcher
        /* renamed from: a */
        public Class<Data> mo102a() {
            return this.f14231a.get(0).mo102a();
        }

        @Override // tencent.p243h2.DataFetcher
        /* renamed from: b */
        public void mo101b() {
            List<Throwable> list = this.f14236f;
            if (list != null) {
                this.f14232b.mo6911a(list);
            }
            this.f14236f = null;
            for (DataFetcher<Data> dVar : this.f14231a) {
                dVar.mo101b();
            }
        }

        @Override // tencent.p243h2.DataFetcher.AbstractC2222a
        /* renamed from: c */
        public void mo6887c(Exception exc) {
            List<Throwable> list = this.f14236f;
            Objects.requireNonNull(list, "Argument must not be null");
            list.add(exc);
            m6885f();
        }

        @Override // tencent.p243h2.DataFetcher
        public void cancel() {
            this.f14237g = true;
            for (DataFetcher<Data> dVar : this.f14231a) {
                dVar.cancel();
            }
        }

        @Override // tencent.p243h2.DataFetcher.AbstractC2222a
        /* renamed from: d */
        public void mo6886d(Data data) {
            if (data != null) {
                this.f14235e.mo6886d(data);
            } else {
                m6885f();
            }
        }

        @Override // tencent.p243h2.DataFetcher
        /* renamed from: e */
        public void mo100e(Priority gVar, DataFetcher.AbstractC2222a<? super Data> aVar) {
            this.f14234d = gVar;
            this.f14235e = aVar;
            this.f14236f = this.f14232b.mo6910b();
            this.f14231a.get(this.f14233c).mo100e(gVar, this);
            if (this.f14237g) {
                cancel();
            }
        }

        /* renamed from: f */
        public final void m6885f() {
            if (!this.f14237g) {
                if (this.f14233c < this.f14231a.size() - 1) {
                    this.f14233c++;
                    mo100e(this.f14234d, this.f14235e);
                    return;
                }
                Objects.requireNonNull(this.f14236f, "Argument must not be null");
                this.f14235e.mo6887c(new GlideException("Fetch failed", new ArrayList(this.f14236f)));
            }
        }

        @Override // tencent.p243h2.DataFetcher
        public DataSource getDataSource() {
            return this.f14231a.get(0).getDataSource();
        }
    }

    public MultiModelLoader(List<ModelLoader<Model, Data>> list, Pools<List<Throwable>> cVar) {
        this.f14229a = list;
        this.f14230b = cVar;
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: a */
    public ModelLoader.C3364a<Data> mo99a(Model model, int i, int i2, Options oVar) {
        ModelLoader.C3364a<Data> a;
        int size = this.f14229a.size();
        ArrayList arrayList = new ArrayList(size);
        Key mVar = null;
        for (int i3 = 0; i3 < size; i3++) {
            ModelLoader<Model, Data> nVar = this.f14229a.get(i3);
            if (nVar.mo98b(model) && (a = nVar.mo99a(model, i, i2, oVar)) != null) {
                mVar = a.f14222a;
                arrayList.add(a.f14224c);
            }
        }
        if (arrayList.isEmpty() || mVar == null) {
            return null;
        }
        return new ModelLoader.C3364a<>(mVar, new C3367a(arrayList, this.f14230b));
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: b */
    public boolean mo98b(Model model) {
        for (ModelLoader<Model, Data> nVar : this.f14229a) {
            if (nVar.mo98b(model)) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("MultiModelLoader{modelLoaders=");
        T.append(Arrays.toString(this.f14229a.toArray()));
        T.append('}');
        return T.toString();
    }
}
