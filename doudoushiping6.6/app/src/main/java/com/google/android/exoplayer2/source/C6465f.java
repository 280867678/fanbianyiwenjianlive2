package com.google.android.exoplayer2.source;

/* renamed from: com.google.android.exoplayer2.source.f */
/* loaded from: classes4.dex */
public class C6465f implements AbstractC6589y {

    /* renamed from: a */
    protected final AbstractC6589y[] f20364a;

    public C6465f(AbstractC6589y[] yVarArr) {
        this.f20364a = yVarArr;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6589y
    /* renamed from: d */
    public final long mo48769d() {
        long j = Long.MAX_VALUE;
        for (AbstractC6589y yVar : this.f20364a) {
            long d = yVar.mo48769d();
            if (d != Long.MIN_VALUE) {
                j = Math.min(j, d);
            }
        }
        if (j == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6589y
    /* renamed from: e */
    public final long mo48768e() {
        long j = Long.MAX_VALUE;
        for (AbstractC6589y yVar : this.f20364a) {
            long e = yVar.mo48768e();
            if (e != Long.MIN_VALUE) {
                j = Math.min(j, e);
            }
        }
        if (j == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6589y
    /* renamed from: a */
    public final void mo48771a(long j) {
        for (AbstractC6589y yVar : this.f20364a) {
            yVar.mo48771a(j);
        }
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6589y
    /* renamed from: c */
    public boolean mo48770c(long j) {
        AbstractC6589y[] yVarArr;
        boolean z;
        boolean z2 = false;
        do {
            long e = mo48768e();
            if (e == Long.MIN_VALUE) {
                break;
            }
            z = false;
            for (AbstractC6589y yVar : this.f20364a) {
                long e2 = yVar.mo48768e();
                boolean z3 = e2 != Long.MIN_VALUE && e2 <= j;
                if (e2 == e || z3) {
                    z |= yVar.mo48770c(j);
                }
            }
            z2 |= z;
        } while (z);
        return z2;
    }
}
