package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.upstream.DataSource;

/* renamed from: com.google.android.exoplayer2.upstream.q */
/* loaded from: classes.dex */
public final class FileDataSourceFactory implements DataSource.AbstractC2486a {

    /* renamed from: a */
    private final TransferListener<? super FileDataSource> f18289a;

    public FileDataSourceFactory() {
        this(null);
    }

    public FileDataSourceFactory(TransferListener<? super FileDataSource> wVar) {
        this.f18289a = wVar;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource.AbstractC2486a
    /* renamed from: a */
    public DataSource mo20430a() {
        return new FileDataSource(this.f18289a);
    }
}
