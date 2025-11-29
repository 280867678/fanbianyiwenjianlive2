package tencent.p712w6;

import android.net.Uri;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* renamed from: tencent.w6.c0 */
/* loaded from: classes.dex */
public final class TeeDataSource implements AbstractC6127k {

    /* renamed from: a */
    public final AbstractC6127k f23437a;

    /* renamed from: b */
    public final DataSink f23438b;

    /* renamed from: c */
    public boolean f23439c;

    /* renamed from: d */
    public long f23440d;

    public TeeDataSource(AbstractC6127k kVar, DataSink jVar) {
        this.f23437a = kVar;
        this.f23438b = jVar;
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: a */
    public long mo226a(DataSpec mVar) {
        long a = this.f23437a.mo226a(mVar);
        this.f23440d = a;
        if (a == 0) {
            return 0L;
        }
        if (mVar.f23480g == -1 && a != -1) {
            mVar = mVar.m1880e(0L, a);
        }
        this.f23439c = true;
        this.f23438b.mo1347a(mVar);
        return this.f23440d;
    }

    @Override // tencent.p712w6.DataReader
    /* renamed from: c */
    public int mo225c(byte[] bArr, int i, int i2) {
        if (this.f23440d == 0) {
            return -1;
        }
        int c = this.f23437a.mo225c(bArr, i, i2);
        if (c > 0) {
            this.f23438b.write(bArr, i, c);
            long j = this.f23440d;
            if (j != -1) {
                this.f23440d = j - c;
            }
        }
        return c;
    }

    @Override // tencent.p712w6.AbstractC6127k
    public void close() {
        try {
            this.f23437a.close();
        } finally {
            if (this.f23439c) {
                this.f23439c = false;
                this.f23438b.close();
            }
        }
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: i */
    public Map<String, List<String>> mo224i() {
        return this.f23437a.mo224i();
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: m */
    public void mo223m(TransferListener d0Var) {
        Objects.requireNonNull(d0Var);
        this.f23437a.mo223m(d0Var);
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: n */
    public Uri mo222n() {
        return this.f23437a.mo222n();
    }
}
