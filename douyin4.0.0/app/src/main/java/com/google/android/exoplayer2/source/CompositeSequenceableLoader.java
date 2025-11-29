package com.google.android.exoplayer2.source;

/* renamed from: com.google.android.exoplayer2.source.f */
/* loaded from: classes.dex */
public class CompositeSequenceableLoader implements SequenceableLoader {

    /* renamed from: a */
    protected final SequenceableLoader[] f18241a;

    public CompositeSequenceableLoader(SequenceableLoader[] yVarArr) {
        this.f18241a = yVarArr;
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: d */
    public final long mo23929d() {
        long j = Long.MAX_VALUE;
        for (SequenceableLoader yVar : this.f18241a) {
            long d = yVar.mo23929d();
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
    public final long mo23928e() {
        long j = Long.MAX_VALUE;
        for (SequenceableLoader yVar : this.f18241a) {
            long e = yVar.mo23928e();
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
    public final void mo23931a(long j) {
        for (SequenceableLoader yVar : this.f18241a) {
            yVar.mo23931a(j);
        }
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: c */
    public boolean mo23930c(long j) {
        SequenceableLoader[] yVarArr;
        boolean z;
        boolean z2 = false;
        do {
            long e = mo23928e();
            if (e == Long.MIN_VALUE) {
                break;
            }
            z = false;
            for (SequenceableLoader yVar : this.f18241a) {
                long e2 = yVar.mo23928e();
                boolean z3 = e2 != Long.MIN_VALUE && e2 <= j;
                if (e2 == e || z3) {
                    z |= yVar.mo23930c(j);
                }
            }
            z2 |= z;
        } while (z);
        return z2;
    }
}
