package com.bumptech.glide.load.p137b;

import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p135a.DataFetcher;
import com.bumptech.glide.load.p137b.ModelLoader;
import com.bumptech.glide.p134d.ObjectKey;

/* renamed from: com.bumptech.glide.load.b.v */
/* loaded from: classes.dex */
public class UnitModelLoader<Model> implements ModelLoader<Model, Model> {

    /* renamed from: a */
    private static final UnitModelLoader<?> f11646a = new UnitModelLoader<>();

    @Override // com.bumptech.glide.load.p137b.ModelLoader
    /* renamed from: a */
    public boolean mo9390a(@NonNull Model model) {
        return true;
    }

    /* renamed from: a */
    public static <T> UnitModelLoader<T> m25152a() {
        return (UnitModelLoader<T>) f11646a;
    }

    @Override // com.bumptech.glide.load.p137b.ModelLoader
    /* renamed from: a */
    public ModelLoader.C1814a<Model> mo9389a(@NonNull Model model, int i, int i2, @NonNull Options fVar) {
        return new ModelLoader.C1814a<>(new ObjectKey(model), new C1829b(model));
    }

    /* compiled from: UnitModelLoader.java */
    /* renamed from: com.bumptech.glide.load.b.v$b */
    /* loaded from: classes.dex */
    private static class C1829b<Model> implements DataFetcher<Model> {

        /* renamed from: a */
        private final Model f11648a;

        @Override // com.bumptech.glide.load.p135a.DataFetcher
        /* renamed from: b */
        public void mo9395b() {
        }

        @Override // com.bumptech.glide.load.p135a.DataFetcher
        /* renamed from: c */
        public void mo9394c() {
        }

        C1829b(Model model) {
            this.f11648a = model;
        }

        @Override // com.bumptech.glide.load.p135a.DataFetcher
        /* renamed from: a */
        public void mo9396a(@NonNull Priority priority, @NonNull DataFetcher.AbstractC1760a<? super Model> aVar) {
            aVar.mo24792a((DataFetcher.AbstractC1760a<? super Model>) ((Model) this.f11648a));
        }

        @Override // com.bumptech.glide.load.p135a.DataFetcher
        @NonNull
        /* renamed from: a */
        public Class<Model> mo9397a() {
            return (Class<Model>) this.f11648a.getClass();
        }

        @Override // com.bumptech.glide.load.p135a.DataFetcher
        @NonNull
        /* renamed from: d */
        public DataSource mo9393d() {
            return DataSource.LOCAL;
        }
    }

    /* compiled from: UnitModelLoader.java */
    /* renamed from: com.bumptech.glide.load.b.v$a */
    /* loaded from: classes.dex */
    public static class C1828a<Model> implements ModelLoaderFactory<Model, Model> {

        /* renamed from: a */
        private static final C1828a<?> f11647a = new C1828a<>();

        @Override // com.bumptech.glide.load.p137b.ModelLoaderFactory
        /* renamed from: a */
        public void mo9388a() {
        }

        /* renamed from: b */
        public static <T> C1828a<T> m25151b() {
            return (C1828a<T>) f11647a;
        }

        @Override // com.bumptech.glide.load.p137b.ModelLoaderFactory
        @NonNull
        /* renamed from: a */
        public ModelLoader<Model, Model> mo9387a(MultiModelLoaderFactory rVar) {
            return UnitModelLoader.m25152a();
        }
    }
}
