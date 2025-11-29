package com.google.android.exoplayer2.source.hls;

import com.google.android.exoplayer2.upstream.DataSource;

/* renamed from: com.google.android.exoplayer2.source.hls.c */
/* loaded from: classes.dex */
public final class DefaultHlsDataSourceFactory implements HlsDataSourceFactory {

    /* renamed from: a */
    private final DataSource.AbstractC2486a f16277a;

    public DefaultHlsDataSourceFactory(DataSource.AbstractC2486a aVar) {
        this.f16277a = aVar;
    }

    @Override // com.google.android.exoplayer2.source.hls.HlsDataSourceFactory
    /* renamed from: a */
    public DataSource mo21779a(int i) {
        return this.f16277a.mo20430a();
    }
}
