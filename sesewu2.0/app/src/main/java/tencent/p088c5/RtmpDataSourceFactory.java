package tencent.p088c5;

import tencent.p712w6.AbstractC6127k;
import tencent.p712w6.TransferListener;

/* renamed from: tencent.c5.b */
/* loaded from: classes.dex */
public final class RtmpDataSourceFactory implements AbstractC6127k.AbstractC6128a {
    public RtmpDataSourceFactory(TransferListener d0Var) {
    }

    @Override // tencent.p712w6.AbstractC6127k.AbstractC6128a
    public AbstractC6127k createDataSource() {
        return new RtmpDataSource();
    }
}
