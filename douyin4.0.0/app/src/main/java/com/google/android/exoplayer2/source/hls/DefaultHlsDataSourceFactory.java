package com.google.android.exoplayer2.source.hls;

import com.google.android.exoplayer2.upstream.DataSource;

/* renamed from: com.google.android.exoplayer2.source.hls.c */
/* loaded from: classes.dex */
public final class DefaultHlsDataSourceFactory implements HlsDataSourceFactory {

    /* renamed from: a */
    private final DataSource.AbstractC2848a f18303a;

    public DefaultHlsDataSourceFactory(DataSource.AbstractC2848a aVar) {
        this.f18303a = aVar;
    }

    @Override // com.google.android.exoplayer2.source.hls.HlsDataSourceFactory
    /* renamed from: a */
    public DataSource mo24364a(int i) {
        return this.f18303a.mo23015a();
    }
}
