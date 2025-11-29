package com.google.android.exoplayer2.source.hls;

import com.google.android.exoplayer2.upstream.AbstractC4649o;

/* renamed from: com.google.android.exoplayer2.source.hls.f */
/* loaded from: classes.dex */
public final class C4384f implements AbstractC4394j {

    /* renamed from: a */
    private final AbstractC4649o.AbstractC4650a f16352a;

    public C4384f(AbstractC4649o.AbstractC4650a abstractC4650a) {
        this.f16352a = abstractC4650a;
    }

    @Override // com.google.android.exoplayer2.source.hls.AbstractC4394j
    /* renamed from: a */
    public AbstractC4649o mo12886a(int i) {
        return this.f16352a.mo27661createDataSource();
    }
}
