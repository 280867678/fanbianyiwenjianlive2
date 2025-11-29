package com.bumptech.glide.load.p250c;

import android.support.p025v4.p033f.C0357k;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p243a.DataFetcher;
import com.bumptech.glide.load.p245b.GlideException;
import com.bumptech.glide.load.p250c.ModelLoader;
import com.bumptech.glide.p241g.C2725j;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.load.c.q */
/* loaded from: classes.dex */
public class MultiModelLoader<Model, Data> implements ModelLoader<Model, Data> {

    /* renamed from: a */
    private final List<ModelLoader<Model, Data>> f14156a;

    /* renamed from: b */
    private final C0357k.AbstractC0358a<List<Throwable>> f14157b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public MultiModelLoader(List<ModelLoader<Model, Data>> list, C0357k.AbstractC0358a<List<Throwable>> aVar) {
        this.f14156a = list;
        this.f14157b = aVar;
    }

    @Override // com.bumptech.glide.load.p250c.ModelLoader
    /* renamed from: a */
    public ModelLoader.C2845a<Data> mo10693a(Model model, int i, int i2, Options jVar) {
        ModelLoader.C2845a<Data> a;
        int size = this.f14156a.size();
        ArrayList arrayList = new ArrayList(size);
        Key gVar = null;
        for (int i3 = 0; i3 < size; i3++) {
            ModelLoader<Model, Data> nVar = this.f14156a.get(i3);
            if (nVar.mo10694a(model) && (a = nVar.mo10693a(model, i, i2, jVar)) != null) {
                gVar = a.f14149a;
                arrayList.add(a.f14151c);
            }
        }
        if (arrayList.isEmpty() || gVar == null) {
            return null;
        }
        return new ModelLoader.C2845a<>(gVar, new C2848a(arrayList, this.f14157b));
    }

    @Override // com.bumptech.glide.load.p250c.ModelLoader
    /* renamed from: a */
    public boolean mo10694a(Model model) {
        for (ModelLoader<Model, Data> nVar : this.f14156a) {
            if (nVar.mo10694a(model)) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.f14156a.toArray()) + '}';
    }

    /* compiled from: MultiModelLoader.java */
    /* renamed from: com.bumptech.glide.load.c.q$a */
    /* loaded from: classes.dex */
    static class C2848a<Data> implements DataFetcher<Data>, DataFetcher.AbstractC2739a<Data> {

        /* renamed from: a */
        private final List<DataFetcher<Data>> f14158a;

        /* renamed from: b */
        private final C0357k.AbstractC0358a<List<Throwable>> f14159b;

        /* renamed from: c */
        private int f14160c = 0;

        /* renamed from: d */
        private Priority f14161d;

        /* renamed from: e */
        private DataFetcher.AbstractC2739a<? super Data> f14162e;

        /* renamed from: f */
        private List<Throwable> f14163f;

        /* renamed from: g */
        private boolean f14164g;

        C2848a(List<DataFetcher<Data>> list, C0357k.AbstractC0358a<List<Throwable>> aVar) {
            this.f14159b = aVar;
            C2725j.m11211a(list);
            this.f14158a = list;
        }

        @Override // com.bumptech.glide.load.p243a.DataFetcher
        /* renamed from: a */
        public void mo10703a(Priority gVar, DataFetcher.AbstractC2739a<? super Data> aVar) {
            this.f14161d = gVar;
            this.f14162e = aVar;
            this.f14163f = this.f14159b.mo11247a();
            this.f14158a.get(this.f14160c).mo10703a(gVar, this);
            if (this.f14164g) {
                mo10701c();
            }
        }

        @Override // com.bumptech.glide.load.p243a.DataFetcher
        /* renamed from: b */
        public void mo10702b() {
            List<Throwable> list = this.f14163f;
            if (list != null) {
                this.f14159b.mo11246a(list);
            }
            this.f14163f = null;
            for (DataFetcher<Data> dVar : this.f14158a) {
                dVar.mo10702b();
            }
        }

        @Override // com.bumptech.glide.load.p243a.DataFetcher
        /* renamed from: c */
        public void mo10701c() {
            this.f14164g = true;
            for (DataFetcher<Data> dVar : this.f14158a) {
                dVar.mo10701c();
            }
        }

        @Override // com.bumptech.glide.load.p243a.DataFetcher
        /* renamed from: a */
        public Class<Data> mo10704a() {
            return this.f14158a.get(0).mo10704a();
        }

        @Override // com.bumptech.glide.load.p243a.DataFetcher
        /* renamed from: d */
        public DataSource mo10700d() {
            return this.f14158a.get(0).mo10700d();
        }

        @Override // com.bumptech.glide.load.p243a.DataFetcher.AbstractC2739a
        /* renamed from: a */
        public void mo10726a(Data data) {
            if (data != null) {
                this.f14162e.mo10726a((DataFetcher.AbstractC2739a<? super Data>) data);
            } else {
                m10725e();
            }
        }

        @Override // com.bumptech.glide.load.p243a.DataFetcher.AbstractC2739a
        /* renamed from: a */
        public void mo10727a(Exception exc) {
            ((List) C2725j.m11214a(this.f14163f)).add(exc);
            m10725e();
        }

        /* renamed from: e */
        private void m10725e() {
            if (!this.f14164g) {
                if (this.f14160c < this.f14158a.size() - 1) {
                    this.f14160c++;
                    mo10703a(this.f14161d, this.f14162e);
                    return;
                }
                C2725j.m11214a(this.f14163f);
                this.f14162e.mo10727a((Exception) new GlideException("Fetch failed", new ArrayList(this.f14163f)));
            }
        }
    }
}
