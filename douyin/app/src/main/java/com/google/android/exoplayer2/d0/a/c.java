package com.google.android.exoplayer2.d0.a;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.k;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.h;
import com.google.android.exoplayer2.upstream.w;
import java.io.IOException;
import net.butterflytv.rtmp_client.RtmpClient;

/* compiled from: RtmpDataSource.java */
/* loaded from: classes.dex */
public final class c implements h {
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final w<? super c> f4551b;

    /* renamed from: c  reason: collision with root package name */
    private RtmpClient f4552c;

    /* renamed from: d  reason: collision with root package name */
    private Uri f4553d;

    static {
        k.a("goog.exo.rtmp");
    }

    public c() {
        this(null);
    }

    @Override // com.google.android.exoplayer2.upstream.h
    public long a(DataSpec dataSpec) throws RtmpClient.RtmpIOException {
        this.f4552c = new RtmpClient();
        this.f4552c.a(dataSpec.f5500a.toString(), false);
        this.f4553d = dataSpec.f5500a;
        w<? super c> wVar = this.f4551b;
        if (wVar == null) {
            return -1L;
        }
        wVar.a((w<? super c>) this, dataSpec);
        return -1L;
    }

    @Override // com.google.android.exoplayer2.upstream.h
    public Uri c() {
        return this.f4553d;
    }

    @Override // com.google.android.exoplayer2.upstream.h
    public void close() {
        if (this.f4553d != null) {
            this.f4553d = null;
            w<? super c> wVar = this.f4551b;
            if (wVar != null) {
                wVar.a(this);
            }
        }
        RtmpClient rtmpClient = this.f4552c;
        if (rtmpClient != null) {
            rtmpClient.a();
            this.f4552c = null;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.h
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int a2 = this.f4552c.a(bArr, i, i2);
        if (a2 == -1) {
            return -1;
        }
        w<? super c> wVar = this.f4551b;
        if (wVar != null) {
            wVar.a((w<? super c>) this, a2);
        }
        return a2;
    }

    public c(@Nullable w<? super c> wVar) {
        this.f4551b = wVar;
    }
}
