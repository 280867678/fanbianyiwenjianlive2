package com.google.android.exoplayer2.source.dash;

import com.google.android.exoplayer2.source.dash.p319l.C4290h;
import p063c.p118i.p119a.p120a.p129i2.C1877e;

/* renamed from: com.google.android.exoplayer2.source.dash.h */
/* loaded from: classes.dex */
public final class C4272h implements AbstractC4270f {

    /* renamed from: a */
    private final C1877e f15998a;

    /* renamed from: b */
    private final long f15999b;

    public C4272h(C1877e c1877e, long j) {
        this.f15998a = c1877e;
        this.f15999b = j;
    }

    @Override // com.google.android.exoplayer2.source.dash.AbstractC4270f
    /* renamed from: a */
    public long mo12033a(long j) {
        return this.f15998a.f8031e[(int) j] - this.f15999b;
    }

    @Override // com.google.android.exoplayer2.source.dash.AbstractC4270f
    /* renamed from: b */
    public long mo12032b(long j, long j2) {
        return this.f15998a.f8030d[(int) j];
    }

    @Override // com.google.android.exoplayer2.source.dash.AbstractC4270f
    /* renamed from: c */
    public long mo12031c(long j, long j2) {
        return 0L;
    }

    @Override // com.google.android.exoplayer2.source.dash.AbstractC4270f
    /* renamed from: d */
    public long mo12030d(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.source.dash.AbstractC4270f
    /* renamed from: e */
    public C4290h mo12029e(long j) {
        C1877e c1877e = this.f15998a;
        int i = (int) j;
        return new C4290h(null, c1877e.f8029c[i], c1877e.f8028b[i]);
    }

    @Override // com.google.android.exoplayer2.source.dash.AbstractC4270f
    /* renamed from: f */
    public long mo12028f(long j, long j2) {
        return this.f15998a.m19525b(j + this.f15999b);
    }

    @Override // com.google.android.exoplayer2.source.dash.AbstractC4270f
    /* renamed from: g */
    public boolean mo12027g() {
        return true;
    }

    @Override // com.google.android.exoplayer2.source.dash.AbstractC4270f
    /* renamed from: h */
    public long mo12026h() {
        return 0L;
    }

    @Override // com.google.android.exoplayer2.source.dash.AbstractC4270f
    /* renamed from: i */
    public int mo12025i(long j) {
        return this.f15998a.f8027a;
    }

    @Override // com.google.android.exoplayer2.source.dash.AbstractC4270f
    /* renamed from: j */
    public int mo12024j(long j, long j2) {
        return this.f15998a.f8027a;
    }
}
