package com.google.android.exoplayer2.source.hls;

import com.google.android.exoplayer2.upstream.DataSource;

/* loaded from: classes.dex */
public final class DefaultHlsDataSourceFactory implements HlsDataSourceFactory {

    /* renamed from: a */
    public final DataSource.Factory f17252a;

    public DefaultHlsDataSourceFactory(DataSource.Factory factory) {
        this.f17252a = factory;
    }

    @Override // com.google.android.exoplayer2.source.hls.HlsDataSourceFactory
    /* renamed from: a */
    public DataSource mo27582a(int i) {
        return this.f17252a.createDataSource();
    }
}
