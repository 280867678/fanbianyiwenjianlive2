package tencent.p712w6;

import java.util.ArrayList;
import java.util.Objects;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.w6.f */
/* loaded from: classes.dex */
public abstract class BaseDataSource implements AbstractC6127k {

    /* renamed from: a */
    public final boolean f23460a;

    /* renamed from: b */
    public final ArrayList<TransferListener> f23461b = new ArrayList<>(1);

    /* renamed from: c */
    public int f23462c;

    /* renamed from: d */
    public DataSpec f23463d;

    public BaseDataSource(boolean z) {
        this.f23460a = z;
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: m */
    public final void mo223m(TransferListener d0Var) {
        Objects.requireNonNull(d0Var);
        if (!this.f23461b.contains(d0Var)) {
            this.f23461b.add(d0Var);
            this.f23462c++;
        }
    }

    /* renamed from: u */
    public final void m1888u(int i) {
        DataSpec mVar = this.f23463d;
        int i2 = C6958m0.f26345a;
        for (int i3 = 0; i3 < this.f23462c; i3++) {
            this.f23461b.get(i3).mo1871f(this, mVar, this.f23460a, i);
        }
    }

    /* renamed from: v */
    public final void m1887v() {
        DataSpec mVar = this.f23463d;
        int i = C6958m0.f26345a;
        for (int i2 = 0; i2 < this.f23462c; i2++) {
            this.f23461b.get(i2).mo1872e(this, mVar, this.f23460a);
        }
        this.f23463d = null;
    }

    /* renamed from: w */
    public final void m1886w(DataSpec mVar) {
        for (int i = 0; i < this.f23462c; i++) {
            this.f23461b.get(i).mo1868i(this, mVar, this.f23460a);
        }
    }

    /* renamed from: x */
    public final void m1885x(DataSpec mVar) {
        this.f23463d = mVar;
        for (int i = 0; i < this.f23462c; i++) {
            this.f23461b.get(i).mo1870g(this, mVar, this.f23460a);
        }
    }
}
