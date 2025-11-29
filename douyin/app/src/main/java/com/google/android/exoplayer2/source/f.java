package com.google.android.exoplayer2.source;

/* compiled from: CompositeSequenceableLoader.java */
/* loaded from: classes.dex */
public class f implements y {
    protected final y[] o0;

    public f(y[] yVarArr) {
        this.o0 = yVarArr;
    }

    @Override // com.google.android.exoplayer2.source.y
    public final long b() {
        long j = Long.MAX_VALUE;
        for (y yVar : this.o0) {
            long b2 = yVar.b();
            if (b2 != Long.MIN_VALUE) {
                j = Math.min(j, b2);
            }
        }
        if (j == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.y
    public final void c(long j) {
        for (y yVar : this.o0) {
            yVar.c(j);
        }
    }

    @Override // com.google.android.exoplayer2.source.y
    public final long f() {
        long j = Long.MAX_VALUE;
        for (y yVar : this.o0) {
            long f = yVar.f();
            if (f != Long.MIN_VALUE) {
                j = Math.min(j, f);
            }
        }
        if (j == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.y
    public boolean b(long j) {
        y[] yVarArr;
        boolean z;
        boolean z2 = false;
        do {
            long b2 = b();
            if (b2 == Long.MIN_VALUE) {
                break;
            }
            z = false;
            for (y yVar : this.o0) {
                long b3 = yVar.b();
                boolean z3 = b3 != Long.MIN_VALUE && b3 <= j;
                if (b3 == b2 || z3) {
                    z |= yVar.b(j);
                }
            }
            z2 |= z;
        } while (z);
        return z2;
    }
}
