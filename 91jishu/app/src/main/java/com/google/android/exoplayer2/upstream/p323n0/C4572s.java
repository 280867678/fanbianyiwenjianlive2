package com.google.android.exoplayer2.upstream.p323n0;

import java.util.TreeSet;

/* renamed from: com.google.android.exoplayer2.upstream.n0.s */
/* loaded from: classes.dex */
public final class C4572s implements AbstractC4556g {

    /* renamed from: a */
    private final long f17514a;

    /* renamed from: b */
    private final TreeSet<C4561l> f17515b = new TreeSet<>(C4546b.f17431a);

    /* renamed from: c */
    private long f17516c;

    public C4572s(long j) {
        this.f17514a = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static int m11069g(C4561l c4561l, C4561l c4561l2) {
        long j = c4561l.f17483f;
        long j2 = c4561l2.f17483f;
        return j - j2 == 0 ? c4561l.compareTo(c4561l2) : j < j2 ? -1 : 1;
    }

    /* renamed from: h */
    private void m11068h(AbstractC4547c abstractC4547c, long j) {
        while (this.f17516c + j > this.f17514a && !this.f17515b.isEmpty()) {
            abstractC4547c.mo11057d(this.f17515b.first());
        }
    }

    @Override // com.google.android.exoplayer2.upstream.p323n0.AbstractC4556g
    /* renamed from: a */
    public void mo11075a(AbstractC4547c abstractC4547c, String str, long j, long j2) {
        if (j2 != -1) {
            m11068h(abstractC4547c, j2);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.p323n0.AbstractC4547c.AbstractC4549b
    /* renamed from: b */
    public void mo11074b(AbstractC4547c abstractC4547c, C4561l c4561l) {
        this.f17515b.remove(c4561l);
        this.f17516c -= c4561l.f17480c;
    }

    @Override // com.google.android.exoplayer2.upstream.p323n0.AbstractC4547c.AbstractC4549b
    /* renamed from: c */
    public void mo11073c(AbstractC4547c abstractC4547c, C4561l c4561l, C4561l c4561l2) {
        mo11074b(abstractC4547c, c4561l);
        mo11072d(abstractC4547c, c4561l2);
    }

    @Override // com.google.android.exoplayer2.upstream.p323n0.AbstractC4547c.AbstractC4549b
    /* renamed from: d */
    public void mo11072d(AbstractC4547c abstractC4547c, C4561l c4561l) {
        this.f17515b.add(c4561l);
        this.f17516c += c4561l.f17480c;
        m11068h(abstractC4547c, 0L);
    }

    @Override // com.google.android.exoplayer2.upstream.p323n0.AbstractC4556g
    /* renamed from: e */
    public void mo11071e() {
    }

    @Override // com.google.android.exoplayer2.upstream.p323n0.AbstractC4556g
    /* renamed from: f */
    public boolean mo11070f() {
        return true;
    }
}
