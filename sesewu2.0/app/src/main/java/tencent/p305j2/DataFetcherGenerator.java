package tencent.p305j2;

import tencent.p212g2.DataSource;
import tencent.p212g2.Key;
import tencent.p243h2.DataFetcher;

/* renamed from: tencent.j2.g */
/* loaded from: classes.dex */
public interface DataFetcherGenerator {

    /* compiled from: DataFetcherGenerator.java */
    /* renamed from: tencent.j2.g$a */
    /* loaded from: classes.dex */
    public interface AbstractC2538a {
        /* renamed from: a */
        void mo7942a();

        /* renamed from: b */
        void mo7941b(Key mVar, Exception exc, DataFetcher<?> dVar, DataSource aVar);

        /* renamed from: f */
        void mo7940f(Key mVar, Object obj, DataFetcher<?> dVar, DataSource aVar, Key mVar2);
    }

    void cancel();

    /* renamed from: e */
    boolean mo7890e();
}
