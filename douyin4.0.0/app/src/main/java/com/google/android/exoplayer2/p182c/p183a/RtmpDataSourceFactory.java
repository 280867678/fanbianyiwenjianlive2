package com.google.android.exoplayer2.p182c.p183a;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.TransferListener;

/* renamed from: com.google.android.exoplayer2.c.a.d */
/* loaded from: classes.dex */
public final class RtmpDataSourceFactory implements DataSource.AbstractC2848a {
    @Nullable

    /* renamed from: a */
    private final TransferListener<? super RtmpDataSource> f15690a;

    public RtmpDataSourceFactory() {
        this(null);
    }

    public RtmpDataSourceFactory(@Nullable TransferListener<? super RtmpDataSource> wVar) {
        this.f15690a = wVar;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource.AbstractC2848a
    /* renamed from: a */
    public DataSource mo23015a() {
        return new RtmpDataSource(this.f15690a);
    }
}
