package com.bumptech.glide.load.p144b;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.p032h.C0534h;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.AbstractC2119c;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.p142a.DataFetcher;
import com.bumptech.glide.load.p144b.ModelLoader;
import com.bumptech.glide.util.C2280k;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.bumptech.glide.load.b.q */
/* loaded from: classes.dex */
class MultiModelLoader<Model, Data> implements ModelLoader<Model, Data> {

    /* renamed from: a */
    private final List<ModelLoader<Model, Data>> f13362a;

    /* renamed from: b */
    private final C0534h.AbstractC0535a<List<Throwable>> f13363b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public MultiModelLoader(@NonNull List<ModelLoader<Model, Data>> list, @NonNull C0534h.AbstractC0535a<List<Throwable>> aVar) {
        this.f13362a = list;
        this.f13363b = aVar;
    }

    @Override // com.bumptech.glide.load.p144b.ModelLoader
    /* renamed from: a */
    public ModelLoader.C2098a<Data> mo11769a(@NonNull Model model, int i, int i2, @NonNull Options fVar) {
        ModelLoader.C2098a<Data> a;
        int size = this.f13362a.size();
        ArrayList arrayList = new ArrayList(size);
        AbstractC2119c cVar = null;
        for (int i3 = 0; i3 < size; i3++) {
            ModelLoader<Model, Data> nVar = this.f13362a.get(i3);
            if (nVar.mo11770a(model) && (a = nVar.mo11769a(model, i, i2, fVar)) != null) {
                cVar = a.f13355a;
                arrayList.add(a.f13357c);
            }
        }
        if (arrayList.isEmpty() || cVar == null) {
            return null;
        }
        return new ModelLoader.C2098a<>(cVar, new C2101a(arrayList, this.f13363b));
    }

    @Override // com.bumptech.glide.load.p144b.ModelLoader
    /* renamed from: a */
    public boolean mo11770a(@NonNull Model model) {
        for (ModelLoader<Model, Data> nVar : this.f13362a) {
            if (nVar.mo11770a(model)) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.f13362a.toArray()) + '}';
    }

    /* compiled from: MultiModelLoader.java */
    /* renamed from: com.bumptech.glide.load.b.q$a */
    /* loaded from: classes.dex */
    static class C2101a<Data> implements DataFetcher<Data>, DataFetcher.AbstractC2044a<Data> {

        /* renamed from: a */
        private final List<DataFetcher<Data>> f13364a;

        /* renamed from: b */
        private final C0534h.AbstractC0535a<List<Throwable>> f13365b;

        /* renamed from: c */
        private int f13366c = 0;

        /* renamed from: d */
        private Priority f13367d;

        /* renamed from: e */
        private DataFetcher.AbstractC2044a<? super Data> f13368e;
        @Nullable

        /* renamed from: f */
        private List<Throwable> f13369f;

        /* renamed from: g */
        private boolean f13370g;

        C2101a(@NonNull List<DataFetcher<Data>> list, @NonNull C0534h.AbstractC0535a<List<Throwable>> aVar) {
            this.f13365b = aVar;
            C2280k.m27319a(list);
            this.f13364a = list;
        }

        @Override // com.bumptech.glide.load.p142a.DataFetcher
        /* renamed from: a */
        public void mo11776a(@NonNull Priority priority, @NonNull DataFetcher.AbstractC2044a<? super Data> aVar) {
            this.f13367d = priority;
            this.f13368e = aVar;
            this.f13369f = this.f13365b.mo27369a();
            this.f13364a.get(this.f13366c).mo11776a(priority, this);
            if (this.f13370g) {
                mo11774c();
            }
        }

        @Override // com.bumptech.glide.load.p142a.DataFetcher
        /* renamed from: b */
        public void mo11775b() {
            List<Throwable> list = this.f13369f;
            if (list != null) {
                this.f13365b.mo27368a(list);
            }
            this.f13369f = null;
            for (DataFetcher<Data> dVar : this.f13364a) {
                dVar.mo11775b();
            }
        }

        @Override // com.bumptech.glide.load.p142a.DataFetcher
        /* renamed from: c */
        public void mo11774c() {
            this.f13370g = true;
            for (DataFetcher<Data> dVar : this.f13364a) {
                dVar.mo11774c();
            }
        }

        @Override // com.bumptech.glide.load.p142a.DataFetcher
        @NonNull
        /* renamed from: a */
        public Class<Data> mo11777a() {
            return this.f13364a.get(0).mo11777a();
        }

        @Override // com.bumptech.glide.load.p142a.DataFetcher
        @NonNull
        /* renamed from: d */
        public DataSource mo11773d() {
            return this.f13364a.get(0).mo11773d();
        }

        @Override // com.bumptech.glide.load.p142a.DataFetcher.AbstractC2044a
        /* renamed from: a */
        public void mo27925a(@Nullable Data data) {
            if (data != null) {
                this.f13368e.mo27925a((DataFetcher.AbstractC2044a<? super Data>) data);
            } else {
                m28308e();
            }
        }

        @Override // com.bumptech.glide.load.p142a.DataFetcher.AbstractC2044a
        /* renamed from: a */
        public void mo27926a(@NonNull Exception exc) {
            ((List) C2280k.m27322a(this.f13369f)).add(exc);
            m28308e();
        }

        /* renamed from: e */
        private void m28308e() {
            if (!this.f13370g) {
                if (this.f13366c < this.f13364a.size() - 1) {
                    this.f13366c++;
                    mo11776a(this.f13367d, this.f13368e);
                    return;
                }
                C2280k.m27322a(this.f13369f);
                this.f13368e.mo27926a((Exception) new GlideException("Fetch failed", new ArrayList(this.f13369f)));
            }
        }
    }
}
