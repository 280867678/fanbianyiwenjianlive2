package com.google.android.exoplayer2.upstream.p324n0;

import java.util.TreeSet;

/* renamed from: com.google.android.exoplayer2.upstream.n0.s */
/* loaded from: classes.dex */
public final class C4550s implements AbstractC4534g {

    /* renamed from: a */
    private final long f17501a;

    /* renamed from: b */
    private final TreeSet<C4539l> f17502b = new TreeSet<>(C4524b.f17418a);

    /* renamed from: c */
    private long f17503c;

    public C4550s(long j) {
        this.f17501a = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static int m19690g(C4539l c4539l, C4539l c4539l2) {
        long j = c4539l.f17470f;
        long j2 = c4539l2.f17470f;
        return j - j2 == 0 ? c4539l.compareTo(c4539l2) : j < j2 ? -1 : 1;
    }

    /* renamed from: h */
    private void m19691h(AbstractC4525c abstractC4525c, long j) {
        while (this.f17503c + j > this.f17501a && !this.f17502b.isEmpty()) {
            abstractC4525c.mo15774d(this.f17502b.first());
        }
    }

    @Override // com.google.android.exoplayer2.upstream.p324n0.AbstractC4534g
    /* renamed from: a */
    public void mo15791a(AbstractC4525c abstractC4525c, String str, long j, long j2) {
        if (j2 != -1) {
            m19691h(abstractC4525c, j2);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.p324n0.AbstractC4525c.AbstractC4527b
    /* renamed from: b */
    public void mo15784b(AbstractC4525c abstractC4525c, C4539l c4539l) {
        this.f17502b.remove(c4539l);
        this.f17503c -= c4539l.f17467c;
    }

    @Override // com.google.android.exoplayer2.upstream.p324n0.AbstractC4525c.AbstractC4527b
    /* renamed from: c */
    public void mo15785c(AbstractC4525c abstractC4525c, C4539l c4539l, C4539l c4539l2) {
        mo15784b(abstractC4525c, c4539l);
        mo15786d(abstractC4525c, c4539l2);
    }

    @Override // com.google.android.exoplayer2.upstream.p324n0.AbstractC4525c.AbstractC4527b
    /* renamed from: d */
    public void mo15786d(AbstractC4525c abstractC4525c, C4539l c4539l) {
        this.f17502b.add(c4539l);
        this.f17503c += c4539l.f17467c;
        m19691h(abstractC4525c, 0L);
    }

    @Override // com.google.android.exoplayer2.upstream.p324n0.AbstractC4534g
    /* renamed from: e */
    public void mo15792e() {
    }

    @Override // com.google.android.exoplayer2.upstream.p324n0.AbstractC4534g
    /* renamed from: f */
    public boolean mo15793f() {
        return true;
    }
}
