package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.upstream.DataSource;

/* renamed from: com.google.android.exoplayer2.upstream.q */
/* loaded from: classes.dex */
public final class FileDataSourceFactory implements DataSource.AbstractC2848a {

    /* renamed from: a */
    private final TransferListener<? super FileDataSource> f20315a;

    public FileDataSourceFactory() {
        this(null);
    }

    public FileDataSourceFactory(TransferListener<? super FileDataSource> wVar) {
        this.f20315a = wVar;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource.AbstractC2848a
    /* renamed from: a */
    public DataSource mo23015a() {
        return new FileDataSource(this.f20315a);
    }
}
