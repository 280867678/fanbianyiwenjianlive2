package com.google.android.exoplayer2.source;

/* loaded from: classes.dex */
public class CompositeSequenceableLoader implements SequenceableLoader {

    /* renamed from: a */
    public final SequenceableLoader[] f16541a;

    public CompositeSequenceableLoader(SequenceableLoader[] sequenceableLoaderArr) {
        this.f16541a = sequenceableLoaderArr;
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: b */
    public boolean mo27023b(long j) {
        SequenceableLoader[] sequenceableLoaderArr;
        boolean z;
        boolean z2 = false;
        do {
            long c = mo27022c();
            if (c == Long.MIN_VALUE) {
                break;
            }
            z = false;
            for (SequenceableLoader sequenceableLoader : this.f16541a) {
                long c2 = sequenceableLoader.mo27022c();
                boolean z3 = c2 != Long.MIN_VALUE && c2 <= j;
                if (c2 == c || z3) {
                    z |= sequenceableLoader.mo27023b(j);
                }
            }
            z2 |= z;
        } while (z);
        return z2;
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: c */
    public final long mo27022c() {
        long j = Long.MAX_VALUE;
        for (SequenceableLoader sequenceableLoader : this.f16541a) {
            long c = sequenceableLoader.mo27022c();
            if (c != Long.MIN_VALUE) {
                j = Math.min(j, c);
            }
        }
        if (j == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: g */
    public final long mo27017g() {
        long j = Long.MAX_VALUE;
        for (SequenceableLoader sequenceableLoader : this.f16541a) {
            long g = sequenceableLoader.mo27017g();
            if (g != Long.MIN_VALUE) {
                j = Math.min(j, g);
            }
        }
        if (j == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    public boolean isLoading() {
        for (SequenceableLoader sequenceableLoader : this.f16541a) {
            if (sequenceableLoader.isLoading()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    /* renamed from: c */
    public final void mo27021c(long j) {
        for (SequenceableLoader sequenceableLoader : this.f16541a) {
            sequenceableLoader.mo27021c(j);
        }
    }
}
