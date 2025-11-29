package com.google.android.exoplayer2.p162c.p163a;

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
    private final TransferListener<? super RtmpDataSource> f13661a;

    /* renamed from: b */
    private RtmpClient f13662b;

    /* renamed from: c */
    private Uri f13663c;

    static {
        ExoPlayerLibraryInfo.m22622a("goog.exo.rtmp");
    }

    public RtmpDataSource() {
        this(null);
    }

    public RtmpDataSource(@Nullable TransferListener<? super RtmpDataSource> wVar) {
        this.f13661a = wVar;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public long mo9037a(DataSpec dataSpec) throws RtmpClient.RtmpIOException {
        this.f13662b = new RtmpClient();
        this.f13662b.m1923a(dataSpec.f18002c.toString(), false);
        this.f13663c = dataSpec.f18002c;
        TransferListener<? super RtmpDataSource> wVar = this.f13661a;
        if (wVar == null) {
            return -1L;
        }
        wVar.mo20426a((TransferListener<? super RtmpDataSource>) this, dataSpec);
        return -1L;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public int mo9034a(byte[] bArr, int i, int i2) throws IOException {
        int a = this.f13662b.m1920a(bArr, i, i2);
        if (a == -1) {
            return -1;
        }
        TransferListener<? super RtmpDataSource> wVar = this.f13661a;
        if (wVar != null) {
            wVar.mo20427a((TransferListener<? super RtmpDataSource>) this, a);
        }
        return a;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public void mo9038a() {
        if (this.f13663c != null) {
            this.f13663c = null;
            TransferListener<? super RtmpDataSource> wVar = this.f13661a;
            if (wVar != null) {
                wVar.mo20428a(this);
            }
        }
        RtmpClient rtmpClient = this.f13662b;
        if (rtmpClient != null) {
            rtmpClient.m1919b();
            this.f13662b = null;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: b */
    public Uri mo9033b() {
        return this.f13663c;
    }
}
