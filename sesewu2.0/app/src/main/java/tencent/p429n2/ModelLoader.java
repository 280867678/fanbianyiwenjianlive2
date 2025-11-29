package tencent.p429n2;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import tencent.p212g2.Key;
import tencent.p212g2.Options;
import tencent.p243h2.DataFetcher;

/* renamed from: tencent.n2.n */
/* loaded from: classes.dex */
public interface ModelLoader<Model, Data> {

    /* compiled from: ModelLoader.java */
    /* renamed from: tencent.n2.n$a */
    /* loaded from: classes.dex */
    public static class C3364a<Data> {

        /* renamed from: a */
        public final Key f14222a;

        /* renamed from: b */
        public final List<Key> f14223b;

        /* renamed from: c */
        public final DataFetcher<Data> f14224c;

        public C3364a(Key mVar, DataFetcher<Data> dVar) {
            List<Key> emptyList = Collections.emptyList();
            Objects.requireNonNull(mVar, "Argument must not be null");
            this.f14222a = mVar;
            Objects.requireNonNull(emptyList, "Argument must not be null");
            this.f14223b = emptyList;
            Objects.requireNonNull(dVar, "Argument must not be null");
            this.f14224c = dVar;
        }
    }

    /* renamed from: a */
    C3364a<Data> mo99a(Model model, int i, int i2, Options oVar);

    /* renamed from: b */
    boolean mo98b(Model model);
}
