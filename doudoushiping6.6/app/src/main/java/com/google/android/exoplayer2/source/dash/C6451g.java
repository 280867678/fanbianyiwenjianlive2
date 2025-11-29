package com.google.android.exoplayer2.source.dash;

import com.google.android.exoplayer2.extractor.C6088a;
import com.google.android.exoplayer2.source.dash.p205a.C6413g;

/* renamed from: com.google.android.exoplayer2.source.dash.g */
/* loaded from: classes4.dex */
public final class C6451g implements AbstractC6449e {

    /* renamed from: b */
    private final C6088a f20302b;

    /* renamed from: c */
    private final long f20303c;

    @Override // com.google.android.exoplayer2.source.dash.AbstractC6449e
    /* renamed from: a */
    public long mo49334a() {
        return 0L;
    }

    @Override // com.google.android.exoplayer2.source.dash.AbstractC6449e
    /* renamed from: b */
    public boolean mo49331b() {
        return true;
    }

    public C6451g(C6088a aVar, long j) {
        this.f20302b = aVar;
        this.f20303c = j;
    }

    @Override // com.google.android.exoplayer2.source.dash.AbstractC6449e
    /* renamed from: c */
    public int mo49328c(long j) {
        return this.f20302b.f17966a;
    }

    @Override // com.google.android.exoplayer2.source.dash.AbstractC6449e
    /* renamed from: a */
    public long mo49333a(long j) {
        return this.f20302b.f17970e[(int) j] - this.f20303c;
    }

    @Override // com.google.android.exoplayer2.source.dash.AbstractC6449e
    /* renamed from: b */
    public long mo49329b(long j, long j2) {
        return this.f20302b.f17969d[(int) j];
    }

    @Override // com.google.android.exoplayer2.source.dash.AbstractC6449e
    /* renamed from: b */
    public C6413g mo49330b(long j) {
        int i = (int) j;
        return new C6413g(null, this.f20302b.f17968c[i], this.f20302b.f17967b[i]);
    }

    @Override // com.google.android.exoplayer2.source.dash.AbstractC6449e
    /* renamed from: a */
    public long mo49332a(long j, long j2) {
        return this.f20302b.m50614a(j + this.f20303c);
    }
}
