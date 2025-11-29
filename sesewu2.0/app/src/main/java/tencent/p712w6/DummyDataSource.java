package tencent.p712w6;

import android.net.Uri;
import java.io.IOException;

/* renamed from: tencent.w6.s */
/* loaded from: classes.dex */
public final class DummyDataSource implements AbstractC6127k {

    /* renamed from: a */
    public static final DummyDataSource f23541a = new DummyDataSource();

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: a */
    public long mo226a(DataSpec mVar) {
        throw new IOException("DummyDataSource cannot be opened");
    }

    @Override // tencent.p712w6.DataReader
    /* renamed from: c */
    public int mo225c(byte[] bArr, int i, int i2) {
        throw new UnsupportedOperationException();
    }

    @Override // tencent.p712w6.AbstractC6127k
    public void close() {
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: m */
    public void mo223m(TransferListener d0Var) {
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: n */
    public Uri mo222n() {
        return null;
    }
}
