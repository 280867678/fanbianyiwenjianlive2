package com.google.android.exoplayer2.source;

/* renamed from: com.google.android.exoplayer2.source.f */
/* loaded from: classes.dex */
public class CompositeSequenceableLoader implements SequenceableLoader {

    /* renamed from: a */
    protected final SequenceableLoader[] f16215a;

    public CompositeSequenceableLoader(SequenceableLoader[] yVarArr) {
        this.f16215a = yVarArr;
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: d */
    public final long mo21344d() {
        long j = Long.MAX_VALUE;
        for (SequenceableLoader yVar : this.f16215a) {
            long d = yVar.mo21344d();
            if (d != Long.MIN_VALUE) {
                j = Math.min(j, d);
            }
        }
        if (j == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: e */
    public final long mo21343e() {
        long j = Long.MAX_VALUE;
        for (SequenceableLoader yVar : this.f16215a) {
            long e = yVar.mo21343e();
            if (e != Long.MIN_VALUE) {
                j = Math.min(j, e);
            }
        }
        if (j == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: a */
    public final void mo21346a(long j) {
        for (SequenceableLoader yVar : this.f16215a) {
            yVar.mo21346a(j);
        }
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: c */
    public boolean mo21345c(long j) {
        SequenceableLoader[] yVarArr;
        boolean z;
        boolean z2 = false;
        do {
            long e = mo21343e();
            if (e == Long.MIN_VALUE) {
                break;
            }
            z = false;
            for (SequenceableLoader yVar : this.f16215a) {
                long e2 = yVar.mo21343e();
                boolean z3 = e2 != Long.MIN_VALUE && e2 <= j;
                if (e2 == e || z3) {
                    z |= yVar.mo21345c(j);
                }
            }
            z2 |= z;
        } while (z);
        return z2;
    }
}
