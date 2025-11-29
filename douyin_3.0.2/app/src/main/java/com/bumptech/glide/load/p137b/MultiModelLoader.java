package com.bumptech.glide.load.p137b;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.p029h.C0414h;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.p135a.DataFetcher;
import com.bumptech.glide.load.p137b.ModelLoader;
import com.bumptech.glide.util.C1995k;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.bumptech.glide.load.b.q */
/* loaded from: classes.dex */
class MultiModelLoader<Model, Data> implements ModelLoader<Model, Data> {

    /* renamed from: a */
    private final List<ModelLoader<Model, Data>> f11618a;

    /* renamed from: b */
    private final C0414h.AbstractC0415a<List<Throwable>> f11619b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public MultiModelLoader(@NonNull List<ModelLoader<Model, Data>> list, @NonNull C0414h.AbstractC0415a<List<Throwable>> aVar) {
        this.f11618a = list;
        this.f11619b = aVar;
    }

    @Override // com.bumptech.glide.load.p137b.ModelLoader
    /* renamed from: a */
    public ModelLoader.C1814a<Data> mo9389a(@NonNull Model model, int i, int i2, @NonNull Options fVar) {
        ModelLoader.C1814a<Data> a;
        int size = this.f11618a.size();
        ArrayList arrayList = new ArrayList(size);
        Key cVar = null;
        for (int i3 = 0; i3 < size; i3++) {
            ModelLoader<Model, Data> nVar = this.f11618a.get(i3);
            if (nVar.mo9390a(model) && (a = nVar.mo9389a(model, i, i2, fVar)) != null) {
                cVar = a.f11611a;
                arrayList.add(a.f11613c);
            }
        }
        if (arrayList.isEmpty() || cVar == null) {
            return null;
        }
        return new ModelLoader.C1814a<>(cVar, new C1817a(arrayList, this.f11619b));
    }

    @Override // com.bumptech.glide.load.p137b.ModelLoader
    /* renamed from: a */
    public boolean mo9390a(@NonNull Model model) {
        for (ModelLoader<Model, Data> nVar : this.f11618a) {
            if (nVar.mo9390a(model)) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.f11618a.toArray()) + '}';
    }

    /* compiled from: MultiModelLoader.java */
    /* renamed from: com.bumptech.glide.load.b.q$a */
    /* loaded from: classes.dex */
    static class C1817a<Data> implements DataFetcher<Data>, DataFetcher.AbstractC1760a<Data> {

        /* renamed from: a */
        private final List<DataFetcher<Data>> f11620a;

        /* renamed from: b */
        private final C0414h.AbstractC0415a<List<Throwable>> f11621b;

        /* renamed from: c */
        private int f11622c = 0;

        /* renamed from: d */
        private Priority f11623d;

        /* renamed from: e */
        private DataFetcher.AbstractC1760a<? super Data> f11624e;
        @Nullable

        /* renamed from: f */
        private List<Throwable> f11625f;

        /* renamed from: g */
        private boolean f11626g;

        C1817a(@NonNull List<DataFetcher<Data>> list, @NonNull C0414h.AbstractC0415a<List<Throwable>> aVar) {
            this.f11621b = aVar;
            C1995k.m24186a(list);
            this.f11620a = list;
        }

        @Override // com.bumptech.glide.load.p135a.DataFetcher
        /* renamed from: a */
        public void mo9396a(@NonNull Priority priority, @NonNull DataFetcher.AbstractC1760a<? super Data> aVar) {
            this.f11623d = priority;
            this.f11624e = aVar;
            this.f11625f = this.f11621b.mo24236a();
            this.f11620a.get(this.f11622c).mo9396a(priority, this);
            if (this.f11626g) {
                mo9394c();
            }
        }

        @Override // com.bumptech.glide.load.p135a.DataFetcher
        /* renamed from: b */
        public void mo9395b() {
            List<Throwable> list = this.f11625f;
            if (list != null) {
                this.f11621b.mo24235a(list);
            }
            this.f11625f = null;
            for (DataFetcher<Data> dVar : this.f11620a) {
                dVar.mo9395b();
            }
        }

        @Override // com.bumptech.glide.load.p135a.DataFetcher
        /* renamed from: c */
        public void mo9394c() {
            this.f11626g = true;
            for (DataFetcher<Data> dVar : this.f11620a) {
                dVar.mo9394c();
            }
        }

        @Override // com.bumptech.glide.load.p135a.DataFetcher
        @NonNull
        /* renamed from: a */
        public Class<Data> mo9397a() {
            return this.f11620a.get(0).mo9397a();
        }

        @Override // com.bumptech.glide.load.p135a.DataFetcher
        @NonNull
        /* renamed from: d */
        public DataSource mo9393d() {
            return this.f11620a.get(0).mo9393d();
        }

        @Override // com.bumptech.glide.load.p135a.DataFetcher.AbstractC1760a
        /* renamed from: a */
        public void mo24792a(@Nullable Data data) {
            if (data != null) {
                this.f11624e.mo24792a((DataFetcher.AbstractC1760a<? super Data>) data);
            } else {
                m25175e();
            }
        }

        @Override // com.bumptech.glide.load.p135a.DataFetcher.AbstractC1760a
        /* renamed from: a */
        public void mo24793a(@NonNull Exception exc) {
            ((List) C1995k.m24189a(this.f11625f)).add(exc);
            m25175e();
        }

        /* renamed from: e */
        private void m25175e() {
            if (!this.f11626g) {
                if (this.f11622c < this.f11620a.size() - 1) {
                    this.f11622c++;
                    mo9396a(this.f11623d, this.f11624e);
                    return;
                }
                C1995k.m24189a(this.f11625f);
                this.f11624e.mo24793a((Exception) new GlideException("Fetch failed", new ArrayList(this.f11625f)));
            }
        }
    }
}
