package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.upstream.v */
/* loaded from: classes.dex */
public final class TeeDataSource implements DataSource {

    /* renamed from: a */
    private final DataSource f20328a;

    /* renamed from: b */
    private final DataSink f20329b;

    /* renamed from: c */
    private boolean f20330c;

    /* renamed from: d */
    private long f20331d;

    public TeeDataSource(DataSource hVar, DataSink gVar) {
        this.f20328a = (DataSource) Assertions.m22991a(hVar);
        this.f20329b = (DataSink) Assertions.m22991a(gVar);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public long mo11334a(DataSpec dataSpec) throws IOException {
        DataSpec dataSpec2 = dataSpec;
        this.f20331d = this.f20328a.mo11334a(dataSpec2);
        if (this.f20331d == 0) {
            return 0L;
        }
        if (dataSpec2.f20032g == -1 && this.f20331d != -1) {
            dataSpec2 = new DataSpec(dataSpec2.f20028c, dataSpec2.f20030e, dataSpec2.f20031f, this.f20331d, dataSpec2.f20033h, dataSpec2.f20034i);
        }
        this.f20330c = true;
        this.f20329b.mo23065a(dataSpec2);
        return this.f20331d;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public int mo11331a(byte[] bArr, int i, int i2) throws IOException {
        if (this.f20331d == 0) {
            return -1;
        }
        int a = this.f20328a.mo11331a(bArr, i, i2);
        if (a > 0) {
            this.f20329b.mo23064a(bArr, i, a);
            long j = this.f20331d;
            if (j != -1) {
                this.f20331d = j - a;
            }
        }
        return a;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: b */
    public Uri mo11330b() {
        return this.f20328a.mo11330b();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public void mo11335a() throws IOException {
        try {
            this.f20328a.mo11335a();
        } finally {
            if (this.f20330c) {
                this.f20330c = false;
                this.f20329b.mo23066a();
            }
        }
    }
}
