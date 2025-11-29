package tencent.p429n2;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import tencent.p427n0.Pools;

/* renamed from: tencent.n2.p */
/* loaded from: classes.dex */
public class ModelLoaderRegistry {

    /* renamed from: a */
    public final MultiModelLoaderFactory f14225a;

    /* renamed from: b */
    public final C3365a f14226b = new C3365a();

    /* compiled from: ModelLoaderRegistry.java */
    /* renamed from: tencent.n2.p$a */
    /* loaded from: classes.dex */
    public static class C3365a {

        /* renamed from: a */
        public final Map<Class<?>, C3366a<?>> f14227a = new HashMap();

        /* compiled from: ModelLoaderRegistry.java */
        /* renamed from: tencent.n2.p$a$a */
        /* loaded from: classes.dex */
        public static class C3366a<Model> {

            /* renamed from: a */
            public final List<ModelLoader<Model, ?>> f14228a;

            public C3366a(List<ModelLoader<Model, ?>> list) {
                this.f14228a = list;
            }
        }
    }

    public ModelLoaderRegistry(Pools<List<Throwable>> cVar) {
        MultiModelLoaderFactory rVar = new MultiModelLoaderFactory(cVar);
        this.f14225a = rVar;
    }
}
