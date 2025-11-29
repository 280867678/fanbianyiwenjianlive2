package com.bumptech.glide.load.p250c;

import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p243a.DataFetcher;
import com.bumptech.glide.load.p250c.ModelLoader;
import com.bumptech.glide.p240f.ObjectKey;

/* renamed from: com.bumptech.glide.load.c.v */
/* loaded from: classes.dex */
public class UnitModelLoader<Model> implements ModelLoader<Model, Model> {

    /* renamed from: a */
    private static final UnitModelLoader<?> f14182a = new UnitModelLoader<>();

    @Override // com.bumptech.glide.load.p250c.ModelLoader
    /* renamed from: a */
    public boolean mo10694a(Model model) {
        return true;
    }

    /* renamed from: a */
    public static <T> UnitModelLoader<T> m10706a() {
        return (UnitModelLoader<T>) f14182a;
    }

    @Override // com.bumptech.glide.load.p250c.ModelLoader
    /* renamed from: a */
    public ModelLoader.C2845a<Model> mo10693a(Model model, int i, int i2, Options jVar) {
        return new ModelLoader.C2845a<>(new ObjectKey(model), new C2860b(model));
    }

    /* compiled from: UnitModelLoader.java */
    /* renamed from: com.bumptech.glide.load.c.v$b */
    /* loaded from: classes.dex */
    private static class C2860b<Model> implements DataFetcher<Model> {

        /* renamed from: a */
        private final Model f14184a;

        @Override // com.bumptech.glide.load.p243a.DataFetcher
        /* renamed from: b */
        public void mo10702b() {
        }

        @Override // com.bumptech.glide.load.p243a.DataFetcher
        /* renamed from: c */
        public void mo10701c() {
        }

        C2860b(Model model) {
            this.f14184a = model;
        }

        @Override // com.bumptech.glide.load.p243a.DataFetcher
        /* renamed from: a */
        public void mo10703a(Priority gVar, DataFetcher.AbstractC2739a<? super Model> aVar) {
            aVar.mo10726a((DataFetcher.AbstractC2739a<? super Model>) ((Model) this.f14184a));
        }

        @Override // com.bumptech.glide.load.p243a.DataFetcher
        /* renamed from: a */
        public Class<Model> mo10704a() {
            return (Class<Model>) this.f14184a.getClass();
        }

        @Override // com.bumptech.glide.load.p243a.DataFetcher
        /* renamed from: d */
        public DataSource mo10700d() {
            return DataSource.LOCAL;
        }
    }

    /* compiled from: UnitModelLoader.java */
    /* renamed from: com.bumptech.glide.load.c.v$a */
    /* loaded from: classes.dex */
    public static class C2859a<Model> implements ModelLoaderFactory<Model, Model> {

        /* renamed from: a */
        private static final C2859a<?> f14183a = new C2859a<>();

        /* renamed from: a */
        public static <T> C2859a<T> m10705a() {
            return (C2859a<T>) f14183a;
        }

        @Override // com.bumptech.glide.load.p250c.ModelLoaderFactory
        /* renamed from: a */
        public ModelLoader<Model, Model> mo10692a(MultiModelLoaderFactory rVar) {
            return UnitModelLoader.m10706a();
        }
    }
}
