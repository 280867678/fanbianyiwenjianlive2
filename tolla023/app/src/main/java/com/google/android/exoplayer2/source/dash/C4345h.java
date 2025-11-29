package com.google.android.exoplayer2.source.dash;

import com.google.android.exoplayer2.source.dash.p324l.C4363h;
import p063c.p120j.p121a.p122a.p131i2.C1901e;

/* renamed from: com.google.android.exoplayer2.source.dash.h */
/* loaded from: classes.dex */
public final class C4345h implements AbstractC4343f {

    /* renamed from: a */
    private final C1901e f16171a;

    /* renamed from: b */
    private final long f16172b;

    public C4345h(C1901e c1901e, long j) {
        this.f16171a = c1901e;
        this.f16172b = j;
    }

    @Override // com.google.android.exoplayer2.source.dash.AbstractC4343f
    /* renamed from: a */
    public long mo12943a(long j) {
        return this.f16171a.f8059e[(int) j] - this.f16172b;
    }

    @Override // com.google.android.exoplayer2.source.dash.AbstractC4343f
    /* renamed from: b */
    public long mo12942b(long j, long j2) {
        return this.f16171a.f8058d[(int) j];
    }

    @Override // com.google.android.exoplayer2.source.dash.AbstractC4343f
    /* renamed from: c */
    public long mo12941c(long j, long j2) {
        return 0L;
    }

    @Override // com.google.android.exoplayer2.source.dash.AbstractC4343f
    /* renamed from: d */
    public long mo12940d(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.source.dash.AbstractC4343f
    /* renamed from: e */
    public C4363h mo12939e(long j) {
        C1901e c1901e = this.f16171a;
        int i = (int) j;
        return new C4363h(null, c1901e.f8057c[i], c1901e.f8056b[i]);
    }

    @Override // com.google.android.exoplayer2.source.dash.AbstractC4343f
    /* renamed from: f */
    public long mo12938f(long j, long j2) {
        return this.f16171a.m20532b(j + this.f16172b);
    }

    @Override // com.google.android.exoplayer2.source.dash.AbstractC4343f
    /* renamed from: g */
    public boolean mo12937g() {
        return true;
    }

    @Override // com.google.android.exoplayer2.source.dash.AbstractC4343f
    /* renamed from: h */
    public long mo12936h() {
        return 0L;
    }

    @Override // com.google.android.exoplayer2.source.dash.AbstractC4343f
    /* renamed from: i */
    public int mo12935i(long j) {
        return this.f16171a.f8055a;
    }

    @Override // com.google.android.exoplayer2.source.dash.AbstractC4343f
    /* renamed from: j */
    public int mo12934j(long j, long j2) {
        return this.f16171a.f8055a;
    }
}
