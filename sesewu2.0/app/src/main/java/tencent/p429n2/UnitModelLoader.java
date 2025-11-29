package tencent.p429n2;

import tencent.p085c2.Priority;
import tencent.p086c3.ObjectKey;
import tencent.p212g2.DataSource;
import tencent.p212g2.Options;
import tencent.p243h2.DataFetcher;
import tencent.p429n2.ModelLoader;

/* renamed from: tencent.n2.v */
/* loaded from: classes.dex */
public class UnitModelLoader<Model> implements ModelLoader<Model, Model> {

    /* renamed from: a */
    public static final UnitModelLoader<?> f14255a = new UnitModelLoader<>();

    /* compiled from: UnitModelLoader.java */
    /* renamed from: tencent.n2.v$a */
    /* loaded from: classes.dex */
    public static class C3378a<Model> implements ModelLoaderFactory<Model, Model> {

        /* renamed from: a */
        public static final C3378a<?> f14256a = new C3378a<>();

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: b */
        public ModelLoader<Model, Model> mo97b(MultiModelLoaderFactory rVar) {
            return UnitModelLoader.f14255a;
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: c */
        public void mo96c() {
        }
    }

    /* compiled from: UnitModelLoader.java */
    /* renamed from: tencent.n2.v$b */
    /* loaded from: classes.dex */
    public static class C3379b<Model> implements DataFetcher<Model> {

        /* renamed from: a */
        public final Model f14257a;

        public C3379b(Model model) {
            this.f14257a = model;
        }

        @Override // tencent.p243h2.DataFetcher
        /* renamed from: a */
        public Class<Model> mo102a() {
            return (Class<Model>) this.f14257a.getClass();
        }

        @Override // tencent.p243h2.DataFetcher
        /* renamed from: b */
        public void mo101b() {
        }

        @Override // tencent.p243h2.DataFetcher
        public void cancel() {
        }

        @Override // tencent.p243h2.DataFetcher
        /* renamed from: e */
        public void mo100e(Priority gVar, DataFetcher.AbstractC2222a<? super Model> aVar) {
            aVar.mo6886d((Model) this.f14257a);
        }

        @Override // tencent.p243h2.DataFetcher
        public DataSource getDataSource() {
            return DataSource.LOCAL;
        }
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: a */
    public ModelLoader.C3364a<Model> mo99a(Model model, int i, int i2, Options oVar) {
        return new ModelLoader.C3364a<>(new ObjectKey(model), new C3379b(model));
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: b */
    public boolean mo98b(Model model) {
        return true;
    }
}
