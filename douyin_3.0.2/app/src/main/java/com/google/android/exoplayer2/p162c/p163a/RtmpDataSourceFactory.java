package com.google.android.exoplayer2.p162c.p163a;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.TransferListener;

/* renamed from: com.google.android.exoplayer2.c.a.d */
/* loaded from: classes.dex */
public final class RtmpDataSourceFactory implements DataSource.AbstractC2486a {
    @Nullable

    /* renamed from: a */
    private final TransferListener<? super RtmpDataSource> f13664a;

    public RtmpDataSourceFactory() {
        this(null);
    }

    public RtmpDataSourceFactory(@Nullable TransferListener<? super RtmpDataSource> wVar) {
        this.f13664a = wVar;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource.AbstractC2486a
    /* renamed from: a */
    public DataSource mo20430a() {
        return new RtmpDataSource(this.f13664a);
    }
}
