package p067e.p170j.p171a.p172a.p196r0;

import android.support.p004v7.widget.RecyclerView;

/* renamed from: e.j.a.a.r0.q */
/* loaded from: classes.dex */
public class CompositeSequenceableLoader implements SequenceableLoader {

    /* renamed from: b */
    public final SequenceableLoader[] f15625b;

    public CompositeSequenceableLoader(SequenceableLoader[] e0VarArr) {
        this.f15625b = e0VarArr;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.SequenceableLoader
    /* renamed from: b */
    public final long mo7023b() {
        long j = Long.MAX_VALUE;
        for (SequenceableLoader e0Var : this.f15625b) {
            long b = e0Var.mo7023b();
            if (b != Long.MIN_VALUE) {
                j = Math.min(j, b);
            }
        }
        if (j == RecyclerView.FOREVER_NS) {
            return Long.MIN_VALUE;
        }
        return j;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.SequenceableLoader
    /* renamed from: c */
    public final void mo7020c(long j) {
        for (SequenceableLoader e0Var : this.f15625b) {
            e0Var.mo7020c(j);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.SequenceableLoader
    /* renamed from: f */
    public final long mo7017f() {
        long j = Long.MAX_VALUE;
        for (SequenceableLoader e0Var : this.f15625b) {
            long f = e0Var.mo7017f();
            if (f != Long.MIN_VALUE) {
                j = Math.min(j, f);
            }
        }
        if (j == RecyclerView.FOREVER_NS) {
            return Long.MIN_VALUE;
        }
        return j;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.SequenceableLoader
    /* renamed from: b */
    public boolean mo7022b(long j) {
        SequenceableLoader[] e0VarArr;
        boolean z;
        boolean z2 = false;
        do {
            long b = mo7023b();
            if (b == Long.MIN_VALUE) {
                break;
            }
            z = false;
            for (SequenceableLoader e0Var : this.f15625b) {
                long b2 = e0Var.mo7023b();
                boolean z3 = b2 != Long.MIN_VALUE && b2 <= j;
                if (b2 == b || z3) {
                    z |= e0Var.mo7022b(j);
                }
            }
            z2 |= z;
        } while (z);
        return z2;
    }
}
