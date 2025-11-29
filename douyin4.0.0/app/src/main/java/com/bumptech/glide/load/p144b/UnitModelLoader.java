package com.bumptech.glide.load.p144b;

import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p142a.DataFetcher;
import com.bumptech.glide.load.p144b.ModelLoader;
import com.bumptech.glide.p141d.ObjectKey;

/* renamed from: com.bumptech.glide.load.b.v */
/* loaded from: classes.dex */
public class UnitModelLoader<Model> implements ModelLoader<Model, Model> {

    /* renamed from: a */
    private static final UnitModelLoader<?> f13390a = new UnitModelLoader<>();

    @Override // com.bumptech.glide.load.p144b.ModelLoader
    /* renamed from: a */
    public boolean mo11770a(@NonNull Model model) {
        return true;
    }

    /* renamed from: a */
    public static <T> UnitModelLoader<T> m28285a() {
        return (UnitModelLoader<T>) f13390a;
    }

    @Override // com.bumptech.glide.load.p144b.ModelLoader
    /* renamed from: a */
    public ModelLoader.C2098a<Model> mo11769a(@NonNull Model model, int i, int i2, @NonNull Options fVar) {
        return new ModelLoader.C2098a<>(new ObjectKey(model), new C2113b(model));
    }

    /* compiled from: UnitModelLoader.java */
    /* renamed from: com.bumptech.glide.load.b.v$b */
    /* loaded from: classes.dex */
    private static class C2113b<Model> implements DataFetcher<Model> {

        /* renamed from: a */
        private final Model f13392a;

        @Override // com.bumptech.glide.load.p142a.DataFetcher
        /* renamed from: b */
        public void mo11775b() {
        }

        @Override // com.bumptech.glide.load.p142a.DataFetcher
        /* renamed from: c */
        public void mo11774c() {
        }

        C2113b(Model model) {
            this.f13392a = model;
        }

        @Override // com.bumptech.glide.load.p142a.DataFetcher
        /* renamed from: a */
        public void mo11776a(@NonNull Priority priority, @NonNull DataFetcher.AbstractC2044a<? super Model> aVar) {
            aVar.mo27925a((DataFetcher.AbstractC2044a<? super Model>) ((Model) this.f13392a));
        }

        @Override // com.bumptech.glide.load.p142a.DataFetcher
        @NonNull
        /* renamed from: a */
        public Class<Model> mo11777a() {
            return (Class<Model>) this.f13392a.getClass();
        }

        @Override // com.bumptech.glide.load.p142a.DataFetcher
        @NonNull
        /* renamed from: d */
        public DataSource mo11773d() {
            return DataSource.LOCAL;
        }
    }

    /* compiled from: UnitModelLoader.java */
    /* renamed from: com.bumptech.glide.load.b.v$a */
    /* loaded from: classes.dex */
    public static class C2112a<Model> implements ModelLoaderFactory<Model, Model> {

        /* renamed from: a */
        private static final C2112a<?> f13391a = new C2112a<>();

        @Override // com.bumptech.glide.load.p144b.ModelLoaderFactory
        /* renamed from: a */
        public void mo11768a() {
        }

        /* renamed from: b */
        public static <T> C2112a<T> m28284b() {
            return (C2112a<T>) f13391a;
        }

        @Override // com.bumptech.glide.load.p144b.ModelLoaderFactory
        @NonNull
        /* renamed from: a */
        public ModelLoader<Model, Model> mo11767a(MultiModelLoaderFactory rVar) {
            return UnitModelLoader.m28285a();
        }
    }
}
