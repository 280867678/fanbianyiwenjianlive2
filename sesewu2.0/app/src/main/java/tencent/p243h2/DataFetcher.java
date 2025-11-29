package tencent.p243h2;

import tencent.p085c2.Priority;
import tencent.p212g2.DataSource;

/* renamed from: tencent.h2.d */
/* loaded from: classes.dex */
public interface DataFetcher<T> {

    /* compiled from: DataFetcher.java */
    /* renamed from: tencent.h2.d$a */
    /* loaded from: classes.dex */
    public interface AbstractC2222a<T> {
        /* renamed from: c */
        void mo6887c(Exception exc);

        /* renamed from: d */
        void mo6886d(T t);
    }

    /* renamed from: a */
    Class<T> mo102a();

    /* renamed from: b */
    void mo101b();

    void cancel();

    /* renamed from: e */
    void mo100e(Priority gVar, AbstractC2222a<? super T> aVar);

    DataSource getDataSource();
}
