package com.google.android.exoplayer2.source.dash;

import com.google.android.exoplayer2.source.dash.p320l.C4268h;
import p063c.p118i.p119a.p120a.p129i2.C1859e;

/* renamed from: com.google.android.exoplayer2.source.dash.h */
/* loaded from: classes.dex */
public final class C4250h implements AbstractC4248f {

    /* renamed from: a */
    private final C1859e f15985a;

    /* renamed from: b */
    private final long f15986b;

    public C4250h(C1859e c1859e, long j) {
        this.f15985a = c1859e;
        this.f15986b = j;
    }

    @Override // com.google.android.exoplayer2.source.dash.AbstractC4248f
    /* renamed from: a */
    public long mo15055a(long j) {
        return this.f15985a.f8025e[(int) j] - this.f15986b;
    }

    @Override // com.google.android.exoplayer2.source.dash.AbstractC4248f
    /* renamed from: b */
    public long mo15056b(long j, long j2) {
        return this.f15985a.f8024d[(int) j];
    }

    @Override // com.google.android.exoplayer2.source.dash.AbstractC4248f
    /* renamed from: c */
    public long mo15057c(long j, long j2) {
        return 0L;
    }

    @Override // com.google.android.exoplayer2.source.dash.AbstractC4248f
    /* renamed from: d */
    public long mo15058d(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.source.dash.AbstractC4248f
    /* renamed from: e */
    public C4268h mo15059e(long j) {
        C1859e c1859e = this.f15985a;
        int i = (int) j;
        return new C4268h(null, c1859e.f8023c[i], c1859e.f8022b[i]);
    }

    @Override // com.google.android.exoplayer2.source.dash.AbstractC4248f
    /* renamed from: f */
    public long mo15060f(long j, long j2) {
        return this.f15985a.mo7634b(j + this.f15986b);
    }

    @Override // com.google.android.exoplayer2.source.dash.AbstractC4248f
    /* renamed from: g */
    public boolean mo15061g() {
        return true;
    }

    @Override // com.google.android.exoplayer2.source.dash.AbstractC4248f
    /* renamed from: h */
    public long mo15062h() {
        return 0L;
    }

    @Override // com.google.android.exoplayer2.source.dash.AbstractC4248f
    /* renamed from: i */
    public int mo15063i(long j) {
        return this.f15985a.f8021a;
    }

    @Override // com.google.android.exoplayer2.source.dash.AbstractC4248f
    /* renamed from: j */
    public int mo15064j(long j, long j2) {
        return this.f15985a.f8021a;
    }
}
