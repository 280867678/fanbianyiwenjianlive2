package tencent.p804z5;

import androidx.recyclerview.widget.RecyclerView;

/* renamed from: tencent.z5.r */
/* loaded from: classes.dex */
public class CompositeSequenceableLoader implements SequenceableLoader {

    /* renamed from: a */
    public final SequenceableLoader[] f27208a;

    public CompositeSequenceableLoader(SequenceableLoader[] m0VarArr) {
        this.f27208a = m0VarArr;
    }

    @Override // tencent.p804z5.SequenceableLoader
    /* renamed from: b */
    public boolean mo219b() {
        for (SequenceableLoader m0Var : this.f27208a) {
            if (m0Var.mo219b()) {
                return true;
            }
        }
        return false;
    }

    @Override // tencent.p804z5.SequenceableLoader
    /* renamed from: d */
    public final long mo217d() {
        long j = Long.MAX_VALUE;
        for (SequenceableLoader m0Var : this.f27208a) {
            long d = m0Var.mo217d();
            if (d != Long.MIN_VALUE) {
                j = Math.min(j, d);
            }
        }
        if (j == RecyclerView.FOREVER_NS) {
            return Long.MIN_VALUE;
        }
        return j;
    }

    @Override // tencent.p804z5.SequenceableLoader
    /* renamed from: e */
    public final long mo216e() {
        long j = Long.MAX_VALUE;
        for (SequenceableLoader m0Var : this.f27208a) {
            long e = m0Var.mo216e();
            if (e != Long.MIN_VALUE) {
                j = Math.min(j, e);
            }
        }
        if (j == RecyclerView.FOREVER_NS) {
            return Long.MIN_VALUE;
        }
        return j;
    }

    @Override // tencent.p804z5.SequenceableLoader
    /* renamed from: f */
    public boolean mo215f(long j) {
        SequenceableLoader[] m0VarArr;
        boolean z;
        boolean z2 = false;
        do {
            long d = mo217d();
            if (d == Long.MIN_VALUE) {
                break;
            }
            z = false;
            for (SequenceableLoader m0Var : this.f27208a) {
                long d2 = m0Var.mo217d();
                boolean z3 = d2 != Long.MIN_VALUE && d2 <= j;
                if (d2 == d || z3) {
                    z |= m0Var.mo215f(j);
                }
            }
            z2 |= z;
        } while (z);
        return z2;
    }

    @Override // tencent.p804z5.SequenceableLoader
    /* renamed from: h */
    public final void mo214h(long j) {
        for (SequenceableLoader m0Var : this.f27208a) {
            m0Var.mo214h(j);
        }
    }
}
