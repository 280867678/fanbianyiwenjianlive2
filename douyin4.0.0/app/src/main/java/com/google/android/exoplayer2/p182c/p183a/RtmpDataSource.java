package com.google.android.exoplayer2.p182c.p183a;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlayerLibraryInfo;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.TransferListener;
import java.io.IOException;
import net.butterflytv.rtmp_client.RtmpClient;

/* renamed from: com.google.android.exoplayer2.c.a.c */
/* loaded from: classes.dex */
public final class RtmpDataSource implements DataSource {
    @Nullable

    /* renamed from: a */
    private final TransferListener<? super RtmpDataSource> f15687a;

    /* renamed from: b */
    private RtmpClient f15688b;

    /* renamed from: c */
    private Uri f15689c;

    static {
        ExoPlayerLibraryInfo.m25207a("goog.exo.rtmp");
    }

    public RtmpDataSource() {
        this(null);
    }

    public RtmpDataSource(@Nullable TransferListener<? super RtmpDataSource> wVar) {
        this.f15687a = wVar;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public long mo11334a(DataSpec dataSpec) throws RtmpClient.RtmpIOException {
        this.f15688b = new RtmpClient();
        this.f15688b.m1923a(dataSpec.f20028c.toString(), false);
        this.f15689c = dataSpec.f20028c;
        TransferListener<? super RtmpDataSource> wVar = this.f15687a;
        if (wVar == null) {
            return -1L;
        }
        wVar.mo23011a((TransferListener<? super RtmpDataSource>) this, dataSpec);
        return -1L;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public int mo11331a(byte[] bArr, int i, int i2) throws IOException {
        int a = this.f15688b.m1920a(bArr, i, i2);
        if (a == -1) {
            return -1;
        }
        TransferListener<? super RtmpDataSource> wVar = this.f15687a;
        if (wVar != null) {
            wVar.mo23012a((TransferListener<? super RtmpDataSource>) this, a);
        }
        return a;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public void mo11335a() {
        if (this.f15689c != null) {
            this.f15689c = null;
            TransferListener<? super RtmpDataSource> wVar = this.f15687a;
            if (wVar != null) {
                wVar.mo23013a(this);
            }
        }
        RtmpClient rtmpClient = this.f15688b;
        if (rtmpClient != null) {
            rtmpClient.m1919b();
            this.f15688b = null;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: b */
    public Uri mo11330b() {
        return this.f15689c;
    }
}
