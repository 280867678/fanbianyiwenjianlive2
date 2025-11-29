package com.google.android.exoplayer2.upstream.cache;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.DataSink;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.cache.CacheDataSource;

@Deprecated
/* loaded from: classes.dex */
public final class CacheDataSourceFactory implements DataSource.Factory {

    /* renamed from: a */
    public final Cache f19337a;

    /* renamed from: b */
    public final DataSource.Factory f19338b;

    /* renamed from: c */
    public final DataSource.Factory f19339c;

    /* renamed from: d */
    public final int f19340d;
    @Nullable

    /* renamed from: e */
    public final DataSink.Factory f19341e;
    @Nullable

    /* renamed from: f */
    public final CacheDataSource.EventListener f19342f;
    @Nullable

    /* renamed from: g */
    public final CacheKeyFactory f19343g;

    @Override // com.google.android.exoplayer2.upstream.DataSource.Factory
    public CacheDataSource createDataSource() {
        Cache cache = this.f19337a;
        DataSource createDataSource = this.f19338b.createDataSource();
        DataSource createDataSource2 = this.f19339c.createDataSource();
        DataSink.Factory factory = this.f19341e;
        return new CacheDataSource(cache, createDataSource, createDataSource2, factory == null ? null : factory.mo25897a(), this.f19340d, this.f19342f, this.f19343g);
    }
}
