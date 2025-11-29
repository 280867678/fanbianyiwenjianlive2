package tencent.p712w6;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* renamed from: tencent.w6.b0 */
/* loaded from: classes.dex */
public final class StatsDataSource implements AbstractC6127k {

    /* renamed from: a */
    public final AbstractC6127k f23431a;

    /* renamed from: b */
    public long f23432b;

    /* renamed from: c */
    public Uri f23433c = Uri.EMPTY;

    /* renamed from: d */
    public Map<String, List<String>> f23434d = Collections.emptyMap();

    public StatsDataSource(AbstractC6127k kVar) {
        Objects.requireNonNull(kVar);
        this.f23431a = kVar;
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: a */
    public long mo226a(DataSpec mVar) {
        this.f23433c = mVar.f23474a;
        this.f23434d = Collections.emptyMap();
        long a = this.f23431a.mo226a(mVar);
        Uri n = mo222n();
        Objects.requireNonNull(n);
        this.f23433c = n;
        this.f23434d = mo224i();
        return a;
    }

    @Override // tencent.p712w6.DataReader
    /* renamed from: c */
    public int mo225c(byte[] bArr, int i, int i2) {
        int c = this.f23431a.mo225c(bArr, i, i2);
        if (c != -1) {
            this.f23432b += c;
        }
        return c;
    }

    @Override // tencent.p712w6.AbstractC6127k
    public void close() {
        this.f23431a.close();
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: i */
    public Map<String, List<String>> mo224i() {
        return this.f23431a.mo224i();
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: m */
    public void mo223m(TransferListener d0Var) {
        Objects.requireNonNull(d0Var);
        this.f23431a.mo223m(d0Var);
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: n */
    public Uri mo222n() {
        return this.f23431a.mo222n();
    }
}
