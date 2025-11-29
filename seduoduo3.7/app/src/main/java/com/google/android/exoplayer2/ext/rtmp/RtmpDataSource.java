package com.google.android.exoplayer2.ext.rtmp;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlayerLibraryInfo;
import com.google.android.exoplayer2.upstream.BaseDataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import net.butterflytv.rtmp_client.RtmpClient;

/* loaded from: classes.dex */
public final class RtmpDataSource extends BaseDataSource {
    @Nullable

    /* renamed from: e */
    public RtmpClient f15000e;
    @Nullable

    /* renamed from: f */
    public Uri f15001f;

    static {
        ExoPlayerLibraryInfo.m30543a("goog.exo.rtmp");
    }

    public RtmpDataSource() {
        super(true);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public long mo12514a(DataSpec dataSpec) throws RtmpClient.RtmpIOException {
        m26017b(dataSpec);
        this.f15000e = new RtmpClient();
        this.f15000e.m3523a(dataSpec.f19106a.toString(), false);
        this.f15001f = dataSpec.f19106a;
        m26016c(dataSpec);
        return -1L;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() {
        if (this.f15001f != null) {
            this.f15001f = null;
            m26015e();
        }
        RtmpClient rtmpClient = this.f15000e;
        if (rtmpClient != null) {
            rtmpClient.m3524a();
            this.f15000e = null;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    @Nullable
    public Uri getUri() {
        return this.f15001f;
    }

    @Override // com.google.android.exoplayer2.upstream.DataReader
    public int read(byte[] bArr, int i, int i2) throws IOException {
        RtmpClient rtmpClient = this.f15000e;
        Util.m25335a(rtmpClient);
        int a = rtmpClient.m3522a(bArr, i, i2);
        if (a == -1) {
            return -1;
        }
        m26018a(a);
        return a;
    }
}
