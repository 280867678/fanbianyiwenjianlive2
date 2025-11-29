package com.google.android.exoplayer2.ext.rtmp;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.TransferListener;

/* loaded from: classes.dex */
public final class RtmpDataSourceFactory implements DataSource.Factory {
    @Nullable

    /* renamed from: a */
    public final TransferListener f15002a;

    public RtmpDataSourceFactory() {
        this(null);
    }

    public RtmpDataSourceFactory(@Nullable TransferListener transferListener) {
        this.f15002a = transferListener;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource.Factory
    public RtmpDataSource createDataSource() {
        RtmpDataSource rtmpDataSource = new RtmpDataSource();
        TransferListener transferListener = this.f15002a;
        if (transferListener != null) {
            rtmpDataSource.mo25724a(transferListener);
        }
        return rtmpDataSource;
    }
}
