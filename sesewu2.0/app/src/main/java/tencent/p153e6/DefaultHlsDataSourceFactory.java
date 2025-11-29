package tencent.p153e6;

import tencent.p712w6.AbstractC6127k;

/* renamed from: tencent.e6.f */
/* loaded from: classes.dex */
public final class DefaultHlsDataSourceFactory implements HlsDataSourceFactory {

    /* renamed from: a */
    public final AbstractC6127k.AbstractC6128a f8269a;

    public DefaultHlsDataSourceFactory(AbstractC6127k.AbstractC6128a aVar) {
        this.f8269a = aVar;
    }

    @Override // tencent.p153e6.HlsDataSourceFactory
    /* renamed from: a */
    public AbstractC6127k mo8930a(int i) {
        return this.f8269a.createDataSource();
    }
}
