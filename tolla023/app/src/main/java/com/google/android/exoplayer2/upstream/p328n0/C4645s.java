package com.google.android.exoplayer2.upstream.p328n0;

import java.util.TreeSet;

/* renamed from: com.google.android.exoplayer2.upstream.n0.s */
/* loaded from: classes.dex */
public final class C4645s implements AbstractC4629g {

    /* renamed from: a */
    private final long f17687a;

    /* renamed from: b */
    private final TreeSet<C4634l> f17688b = new TreeSet<>(C4619b.f17604a);

    /* renamed from: c */
    private long f17689c;

    public C4645s(long j) {
        this.f17687a = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static int m11979g(C4634l c4634l, C4634l c4634l2) {
        long j = c4634l.f17656f;
        long j2 = c4634l2.f17656f;
        return j - j2 == 0 ? c4634l.compareTo(c4634l2) : j < j2 ? -1 : 1;
    }

    /* renamed from: h */
    private void m11978h(AbstractC4620c abstractC4620c, long j) {
        while (this.f17689c + j > this.f17687a && !this.f17688b.isEmpty()) {
            abstractC4620c.mo11967d(this.f17688b.first());
        }
    }

    @Override // com.google.android.exoplayer2.upstream.p328n0.AbstractC4629g
    /* renamed from: a */
    public void mo11985a(AbstractC4620c abstractC4620c, String str, long j, long j2) {
        if (j2 != -1) {
            m11978h(abstractC4620c, j2);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.p328n0.AbstractC4620c.AbstractC4622b
    /* renamed from: b */
    public void mo11984b(AbstractC4620c abstractC4620c, C4634l c4634l) {
        this.f17688b.remove(c4634l);
        this.f17689c -= c4634l.f17653c;
    }

    @Override // com.google.android.exoplayer2.upstream.p328n0.AbstractC4620c.AbstractC4622b
    /* renamed from: c */
    public void mo11983c(AbstractC4620c abstractC4620c, C4634l c4634l, C4634l c4634l2) {
        mo11984b(abstractC4620c, c4634l);
        mo11982d(abstractC4620c, c4634l2);
    }

    @Override // com.google.android.exoplayer2.upstream.p328n0.AbstractC4620c.AbstractC4622b
    /* renamed from: d */
    public void mo11982d(AbstractC4620c abstractC4620c, C4634l c4634l) {
        this.f17688b.add(c4634l);
        this.f17689c += c4634l.f17653c;
        m11978h(abstractC4620c, 0L);
    }

    @Override // com.google.android.exoplayer2.upstream.p328n0.AbstractC4629g
    /* renamed from: e */
    public void mo11981e() {
    }

    @Override // com.google.android.exoplayer2.upstream.p328n0.AbstractC4629g
    /* renamed from: f */
    public boolean mo11980f() {
        return true;
    }
}
